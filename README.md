# satbot

Básicamente, mete el input que normalmente harías en un navegador para descargar los CFDIs recibidos en un mes. 

Requiere el certificado y llave privada (e-firma) y la contraseña de la e-firma. Como bien puedes imaginar, esto hay que manejarlo con sumo cuidado.

El método de empleo que pretendo es ~~mediante REST dentro de una misma computadora, que realmente solo ejecutará una parte de otro proceso más largo y complejo~~ como libreria, de manera que se podrá inyectar el ``TalkerService`` para Firefox o Chrome según se necesite y controlar mediante las propiedades en ``Props``/``satbot.properties`` la ubicación donde caerán las facturas para su siguiente empleo. Aún me debato sobre lo que debería responder la llamada a los métodos ``TalkerService#oneByOne`` y ``TalkerService#zip`` para siguientes operaciones. Podría ser el UUID de la operaicón, o la ruta final, o un boolean indicando si se descargó o no algo, o incluso la cantidad de facturas existentes... Hay opciones. 

Se pretende lanzar la primera version de la libreria como 0.1.0. En dicha version, la API recibira los bytes de los archivos y la contraseña encriptada sobre los metodos de TalkerService.

---

> **Aviso de rumbo y desarrollo | 2026-12-28**

El proyecto conserva una implementación histórica basada en Selenium. Su rumbo propuesto es evolucionar hacia una herramienta de autoservicio para organizar las finanzas personales a partir de CFDI, conservando los XML originales como fuente de referencia. La primera opción bajo evaluación es la recuperación local mediante el servicio SOAP oficial del SAT; los proveedores externos son alternativas opcionales sujetas a revisión de costos, privacidad y manejo de la e.firma. Este rumbo todavía no significa que esas funciones estén implementadas ni que el flujo SOAP se haya validado de extremo a extremo. El proyecto no ofrece asesoría fiscal ni sustituye la revisión profesional.

El SAT usa servicios separados para solicitar, verificar y descargar paquetes. El WSDL de descarga CFDI respondió HTTP 400; esto no demuestra que el servicio SOAP esté fuera de funcionamiento. Una alternativa sin WSDL está propuesta para revisión humana en [TODO.md](./TODO.md); la descarga autenticada aún no se ha validado.

El desarrollo puede apoyarse en agentes de IA, sujeto a las reglas de [AGENTS.md](./AGENTS.md) y al alcance pendiente de revisión humana descrito en [PRD.md](./PRD.md) y [TODO.md](./TODO.md). Cada tarea autorizada debe trabajarse en su propia rama y proponerse mediante un pull request. Las implementaciones existentes del proyecto son de solo preservación: se pueden agregar métodos nuevos a sus archivos sin cambiar las declaraciones o implementaciones preexistentes; si eso no encaja, se debe crear un servicio nuevo. Para pruebas y asistencia automatizada se deben usar datos sintéticos o saneados; no se deben exponer credenciales de e.firma ni CFDI personales reales.
