# Análisis de riesgos, escenarios no automatizados y mejoras propuestas propuestas

**Proyecto:** Automatización de pruebas – SauceDemo  
**Herramientas:** Serenity BDD, Screenplay, Selenium WebDriver, Cucumber, Java y Maven.

## 1. Riesgos identificados

Durante el desarrollo de la automatización se identificaron los siguientes riesgos:

| Riesgo | Descripción | Impacto |
|---|---|---|
| Dependencia del entorno | Las pruebas requieren conexión a internet y disponibilidad de SauceDemo. | Alto |
| Cambios en la interfaz | Modificaciones en los elementos HTML pueden ocasionar fallos en los localizadores. | Medio |
| Datos de prueba | El uso de usuarios o datos que ya fueron modificados durante una ejecución puede afectar los resultados. | Medio |
| Tiempos de respuesta | La lentitud de la aplicación puede ocasionar fallos por tiempos de espera insuficientes. | Medio |
| Descarga de archivos | La configuración del navegador y la ruta de descarga pueden afectar la validación de documentos PDF. | Medio |
| Ejecución paralela | El uso compartido de datos o archivos entre escenarios puede generar interferencias. | Medio |

## 2. Escenarios no automatizados

Aunque se automatizaron los principales flujos de login, carrito de compras y checkout, existen escenarios adicionales que podrían ampliar la cobertura de las pruebas.

| Módulo | Escenario pendiente |
|---|---|
| Login | Validar usuarios bloqueados. |
| Login | Validar usuario y contraseña incorrectos. |
| Login | Validar campos de inicio de sesión vacíos. |
| Productos | Validar la eliminación de productos desde el catálogo. |
| Carrito | Validar el comportamiento del carrito vacío. |
| Carrito | Validar la eliminación de productos desde el carrito. |
| Checkout | Validar la cancelación de una compra. |
| Checkout | Validar diferentes combinaciones de datos inválidos. |
| Checkout | Validar el comportamiento ante cantidades o productos no disponibles. |
| Sesión | Validar el comportamiento de la aplicación después de cerrar sesión e intentar acceder nuevamente a páginas protegidas. |

## 3. Mejoras propuestas si se dispusiera de más tiempo

Se proponen las siguientes mejoras para fortalecer el proyecto:

**3.1. Ampliar la cobertura de pruebas**
- Automatizar los escenarios pendientes de login, productos, carrito y checkout.
- Incorporar más escenarios positivos y negativos.
- Validar diferentes perfiles de usuario disponibles en SauceDemo.

**3.2. Fortalecer la gestión de datos**
- Ampliar los archivos CSV con diferentes combinaciones de datos.
- Implementar una estrategia para aislar los datos utilizados en cada ejecución.
- Evitar información sensible directamente en el código.

**3.3. Mejorar la estabilidad de la automatización**
- Implementar esperas explícitas para elementos dinámicos.
- Centralizar los localizadores en los PageObjects.
- Mejorar el manejo de excepciones y mensajes de error.
- Garantizar que las pruebas puedan ejecutarse independientemente.

**3.4. Integración continua**
- Configurar la ejecución automática mediante Azure DevOps o GitHub Actions.
- Ejecutar pruebas de humo en cada integración de cambios.
- Ejecutar pruebas de regresión en los procesos de validación.
- Publicar los reportes Serenity como artefactos de cada ejecución.

**3.5. Reportes y evidencias**
- Fortalecer la generación de reportes Serenity.
- Conservar capturas de pantalla de escenarios fallidos.
- Incorporar métricas de pruebas aprobadas, fallidas y porcentaje de ejecución.

## 4. Conclusión

El proyecto permitió implementar una estructura de automatización utilizando Serenity BDD y el patrón Screenplay, facilitando la separación de responsabilidades entre las tareas, preguntas, localizadores y definiciones de pasos.

Se logró cubrir procesos importantes de la aplicación SauceDemo, incluyendo el inicio de sesión, la gestión del carrito de compras y las validaciones del checkout.

Sin embargo, existen oportunidades para ampliar la cobertura funcional, mejorar la estabilidad de las pruebas y fortalecer la integración continua.

Las mejoras propuestas permitirían contar con una automatización más robusta, mantenible y preparada para integrarse en un proceso de calidad de software dentro de un entorno de desarrollo continuo.