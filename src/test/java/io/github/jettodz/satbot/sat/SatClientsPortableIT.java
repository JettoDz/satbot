package io.github.jettodz.satbot.sat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.jettodz.satbot.sat.ws.autenticacion.Autenticacion;
import io.github.jettodz.satbot.sat.ws.solicitud.SolicitaDescargaService;
import io.github.jettodz.satbot.sat.ws.verificacion.VerificaSolicitudDescargaService;
import java.io.File;
import java.net.JarURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * Verifica la portabilidad de los clientes SOAP del SAT desde un JAR copiado fuera del proyecto.
 * La prueba pasa si los WSDL de autenticación, solicitud y verificación se cargan desde ese JAR
 * y se crean sus puertos. Falla si faltan los WSDL, se cargan desde otra ubicación, no se pueden
 * crear los puertos o el proceso excede el tiempo límite. No verifica una descarga autenticada real.
 *
 * @since 0.0.2
 */
class SatClientsPortableIT {
    @Test
    void loadsClientsFromJarOutsideCheckout(@TempDir Path directory) throws Exception {
        Path originalJar = Path.of(System.getProperty("satbot.test.jar")).toAbsolutePath().normalize();
        Path classes = Path.of(System.getProperty("satbot.test.classes")).toAbsolutePath().normalize();
        Path copiedJar = Files.copy(originalJar, directory.resolve("satbot.jar"));
        String testClasspath = System.getProperty("surefire.test.class.path");
        assertTrue(testClasspath != null && !testClasspath.isBlank());

        List<String> classpath = new ArrayList<>(Arrays.stream(testClasspath.split(java.util.regex.Pattern.quote(File.pathSeparator)))
                .filter(entry -> {
                    Path path = Path.of(entry).toAbsolutePath().normalize();
                    return !path.equals(classes) && !path.equals(originalJar);
                })
                .collect(Collectors.toList()));
        classpath.add(copiedJar.toString());

        String java = Path.of(System.getProperty("java.home"), "bin", "java").toString();
        Process process = new ProcessBuilder(java, "-cp", String.join(File.pathSeparator, classpath),
                Probe.class.getName(), copiedJar.toString())
                .directory(directory.toFile())
                .redirectErrorStream(true)
                .redirectOutput(directory.resolve("probe.log").toFile())
                .start();
        try {
            assertTrue(process.waitFor(60, TimeUnit.SECONDS), "Client probe timed out");
            String output = Files.readString(directory.resolve("probe.log"), StandardCharsets.UTF_8);
            assertEquals(0, process.exitValue(), output);
        } finally {
            if (process.isAlive()) {
                process.destroyForcibly();
            }
        }
    }

    static class Probe {
        public static void main(String[] args) throws Exception {
            Path expectedJar = Path.of(args[0]).toRealPath();
            assertPackaged(Autenticacion.WSDL_LOCATION, expectedJar);
            assertPackaged(SolicitaDescargaService.WSDL_LOCATION, expectedJar);
            assertPackaged(VerificaSolicitudDescargaService.WSDL_LOCATION, expectedJar);
            new Autenticacion().getBasicHttpBindingIAutenticacion();
            new SolicitaDescargaService().getBasicHttpBindingISolicitaDescargaService();
            new VerificaSolicitudDescargaService().getBasicHttpBindingIVerificaSolicitudDescargaService();
        }

        private static void assertPackaged(URL wsdl, Path expectedJar) throws Exception {
            if (wsdl == null || !"jar".equals(wsdl.getProtocol())
                    || !Path.of(((JarURLConnection) wsdl.openConnection()).getJarFileURL().toURI())
                            .toRealPath().equals(expectedJar)) {
                throw new AssertionError("WSDL was not loaded from the relocated JAR: " + wsdl);
            }
        }
    }
}
