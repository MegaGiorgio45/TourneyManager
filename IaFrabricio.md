# Uso de la IA - Fabricio

En este documento explico para qué usé la IA en mi parte del proyecto (interfaz gráfica y distribución). Uso Claude como ayuda, no como sustituto. El código lo he escrito y lo he probado yo.

## B2 · Ventana principal

Aquí usé la IA como consultora. Le pregunté cosas concretas, no le pedí que hiciera la ventana entera.

Para qué la usé:

- Buscar botones y componentes concretos de Swing (por ejemplo, qué componente usar para cada cosa en la ventana y en sus pestañas).
- Entender mejor cómo debe funcionar cada pantalla: la ordenación y búsqueda en tiempo real, la barra de estado, los menús con atajos, el menú contextual y el maestro-detalle de Equipos y Jugadores.
- Resolver errores que me salían al compilar o al ejecutar. Le pasaba el mensaje de error y el trozo de código, y me explicaba la causa.

Lo que hice yo: diseñar la ventana, escribir `VentanaPrincipal`, los `AbstractTableModel` y el cambio de tema claro y oscuro, y probar que todo funcionaba.

## B3 · Diálogos

Aquí solo le pedí asesoría. Le consulté dudas sobre cómo plantear los diálogos (equipo con logo y vista previa, torneo, inscripción, catálogos, validaciones, clasificación y ranking global). El código lo escribí yo.

## B4 · Personalización

Aquí sí me apoyé más en la IA, pero primero investigué por mi cuenta (documentación de Java y ejemplos). Después le pregunté cómo hacer lo que pedía la actividad:

- Renderer de colores para las tablas, incluidos los colores de las fechas de torneos y el oro, plata y bronce del ranking.
- Cómo usar `Timer` en Swing.
- Cómo usar `SwingWorker` para que la ventana no se quede congelada en tareas largas.

Me explicó cómo funciona cada uno y yo lo adapté al proyecto.

## B5 · Distribución

También investigué primero y luego usé la IA para entender los pasos que pedía la actividad:

- Configurar `-post-jar` en el `build.xml`.
- Generar el JAR con dependencias.
- Crear el instalador con `jpackage`.
- Preparar la release v1.0.

Después hice yo las pruebas: generar el JAR, ejecutarlo y comprobar que el instalador funcionaba.

## README

Los apartados 3, 4, 7 y 8 los redacté yo (requisitos, instalación con capturas, métodos de empaquetado y estructura del paquete).

## Conclusión

La IA me sirvió para resolver dudas y errores, y para encontrar el camino en B4 y B5. Todo lo que ha entrado en el proyecto lo he revisado y probado yo antes de subirlo.