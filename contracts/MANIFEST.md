# Contratos SOAP oficiales del SAT

Los contratos de autenticacion, solicitud y verificacion se obtuvieron directamente de los servicios oficiales
del SAT y se copiaron a este directorio para que la generacion Maven no dependa de red. Las referencias remotas
de los WSDL se sustituyeron por rutas locales y todos los archivos tienen un resumen SHA-256 fijado abajo.
Maven empaqueta los WSDL y XSD en `contracts/` dentro del JAR; los clientes generados los buscan en
el classpath y no dependen de la ruta del repositorio. `mvn verify` comprueba la carga desde un JAR
copiado fuera del directorio del proyecto.

| Archivo | Origen | SHA-256 |
|---|---|---|
| `autenticacion.wsdl` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/Autenticacion/Autenticacion.svc?wsdl` | `A6E1642CCFAA8092735E8D346003D2B84A3BE7D19DE77E231D234A1C5A385297` |
| `autenticacion-wsdl0.wsdl` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/Autenticacion/Autenticacion.svc?wsdl=wsdl0` | `A290528C603792E2A775430086898AAAF8082A631B36513ABEF1814229EF99FB` |
| `autenticacion-xsd0.xsd` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/Autenticacion/Autenticacion.svc?xsd=xsd0` | `528AC7B2B4C71E97ECD591BBB7C326F3DC7A3456EC29CDE3A98B2F8DE2EE8CC7` |
| `autenticacion-xsd1.xsd` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/Autenticacion/Autenticacion.svc?xsd=xsd1` | `CFF6937E7A1ED4A816EE6CB8525D75C041FF3244D8CA6100F031D20F689A521A` |
| `solicitud.wsdl` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/SolicitaDescargaService.svc?wsdl` | `1233C5AAEC2E7AB7C84117F2BDD2FA9DAD5546B95D1A89278B97114994423561` |
| `solicitud-xsd0.xsd` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/SolicitaDescargaService.svc?xsd=xsd0` | `4AC200D2A311EC97A2A771CCE9A957F34F34ED68A9E952B75B72027D1FF837A3` |
| `solicitud-xsd1.xsd` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/SolicitaDescargaService.svc?xsd=xsd1` | `073F18316D737776B4A415E90AE93AC7098032B1ECE2AC375536100DF6707F62` |
| `verificacion.wsdl` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/VerificaSolicitudDescargaService.svc?wsdl` | `41C30D175AC6A447923216AF0091041EF184C72511003ED9B37B3177740299D1` |
| `verificacion-xsd0.xsd` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/VerificaSolicitudDescargaService.svc?xsd=xsd0` | `77C0E9B96E665E1A44B9A91D7DD869F60713F5AB651FC09F354CA8C1D606E5DD` |
| `verificacion-xsd1.xsd` | `https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/VerificaSolicitudDescargaService.svc?xsd=xsd1` | `073F18316D737776B4A415E90AE93AC7098032B1ECE2AC375536100DF6707F62` |
| `paquetes-manual.pdf` | SAT package-download manual, v1.5 | `8E9DE4220D90F91DED80A84D891F9088EC64262E722891B1EF50190C5CCC81F1` |

## Descarga de paquetes

El endpoint oficial observado para paquetes CFDI es
`https://cfdidescargamasiva.clouda.sat.gob.mx/DescargaMasivaService.svc`.
La [lista de URL productivas, version 1.5](https://ampocdevbuk01a.s3.us-east-1.amazonaws.com/0_UR_Ls_WS_Descarga_Masiva_V1_5_VF_33e2cca681.pdf)
confirma esta URL para CFDI y distingue la URL de retenciones. La copia consultada tiene SHA-256
`9BCC731344CC31DBC2CD2E0AC83A0DE660793680F3894AEE5E7641C44342A8CC`; no incluye una URL WSDL.
Una consulta GET a ese endpoint y a sus variantes `?wsdl`, `?singleWsdl` y `?wsdl=wsdl0`
respondio HTTP 400 en la validacion de este resultado. Por ello no se debe afirmar que el
WSDL CFDI esta disponible ni que existe una descarga autentica end-to-end.

El manual PDF incluido describe la operacion. El usuario confirmo que es del SAT; el archivo se
obtuvo de una [copia de terceros](https://ampocdevbuk01a.s3.us-east-1.amazonaws.com/3_WS_Descarga_de_Solicitudes_Exitosas_V1_5_VF_74f66e46ec.pdf)
y no se verifico independientemente con una fuente oficial.
El manual no reemplaza el WSDL de CFDI. El documento describe:

- Accion SOAP 1.1: `http://DescargaMasivaTerceros.sat.gob.mx/IDescargaMasivaTercerosService/Descargar`
- Cabecera HTTP: `Authorization: WRAP access_token="Token"`
- Peticion firmada: `peticionDescarga` con `IdPaquete` y `RfcSolicitante`
- Respuesta: `respuesta` con `CodEstatus` y `Mensaje`; cuerpo `RespuestaDescargaMasivaTercerosSalida/Paquete`

La URL exacta de CFDI no se genero a partir de metadatos inferidos ni de un espejo no oficial.
