# Registro de uso de IA

Las entradas 1 a 9 son de Jorge López Val (capa de datos y distribución). La parte de Fabricio Cáceres (interfaz) va al final.

- **Herramienta utilizada:** Claude (Anthropic).

---

## 1. Ruta de la base de datos en la carpeta del usuario

**Qué necesitaba:**
En RetroVault la base de datos (`retrovault.db`) se creaba junto al proyecto. Una aplicación instalada en *Archivos de programa* no puede escribir ahí, así que fallaría al guardar. El enunciado exige que la base de datos esté en `<home>/.tourneymanager/tourneymanager.db` y que su ruta se pueda cambiar con `setRutaBD` para las pruebas automáticas.

**Qué pregunté:**
Cómo construir la ruta en la carpeta del usuario y cómo crear la carpeta si no existe. Después pedí que me revisara mi `DatabaseManager`: tenía la ruta como constante `final` y no existía `setRutaBD`.

**Qué usé (tal como está en `DatabaseManager.java`):**

```java
private static String rutaBD = System.getProperty("user.home")
        + File.separator + ".tourneymanager"
        + File.separator + "tourneymanager.db";

public static void setRutaBD(String ruta) {
    rutaBD = ruta;
}
```

Al principio de `inicializar()`:

```java
File carpeta = new File(rutaBD).getAbsoluteFile().getParentFile();
carpeta.mkdirs();
```

**Justificación:**
- `System.getProperty("user.home")` devuelve la carpeta del usuario que ejecuta la aplicación (`C:\Users\<usuario>` en Windows). No se escribe la ruta a mano porque cambia en cada equipo.
- `File.separator` es el separador de carpetas del sistema (`\` en Windows, `/` en Linux y macOS), así que la ruta funciona en cualquiera de ellos.
- `rutaBD` no es `final` porque `setRutaBD` tiene que poder cambiarla: las pruebas trabajan con una base de datos temporal y no deben tocar la real.
- La carpeta se obtiene a partir de `rutaBD`, y no de una constante, para que con la ruta de las pruebas se cree la carpeta correcta. `getAbsoluteFile()` evita que `getParentFile()` devuelva `null` cuando la ruta es solo un nombre de archivo. `mkdirs()` crea la carpeta y las que falten por encima.
- Es la misma solución que propone la diapositiva 8 del tema RA7 («La base de datos, en la carpeta del usuario»).

**Comprobación:**
Al ejecutar la aplicación el 26/11, `dir $HOME\.tourneymanager` mostró `tourneymanager.db` (53 KB, con las tablas y los datos de prueba). Con `setRutaBD` apuntando a otro archivo, la base de datos se crea en esa ruta y la real no cambia.

---

## 2. Nombres de los datos de prueba

**Qué necesitaba:**
El anexo exige unos datos de prueba mínimos. Los nombres concretos (jugadores, nicks…) son de relleno y no aportan nada al trabajo.

**Qué pregunté:**
No conservo esa conversación, así que no puedo copiar la pregunta literal. Fue, aproximadamente, una petición de nombres y nicks inventados para los jugadores de 8 equipos de eSports, con edades entre 14 y 60 años y sin nicks repetidos.

**Qué usé:**
Los nombres y nicks de los 32 jugadores del `INSERT INTO jugador` de `cargarDatosPrueba()` en `DatabaseManager.java` [y, si también salieron de la IA, los nombres de los equipos y torneos].

**Justificación:**
La estructura de los datos la decidí yo para cumplir el anexo:
- 8 equipos con entre 3 y 6 jugadores cada uno, edades dentro del rango 14–60 y nicks sin repetir;
- 6 torneos con las fechas calculadas respecto al día de hoy (`date('now', …)`): 3 pasados, 1 en los próximos 7 días y 2 futuros;
- 15 inscripciones con posición en los torneos pasados, sin posiciones repetidas, y 8 sin jugar.

La IA solo puso los nombres. El profesor lo autorizó el 26/11/2026 con la condición de declararlo aquí.

**Comprobación:**
Con la base de datos vacía se cargan 5 juegos, 4 roles, 8 equipos, 32 jugadores, 6 torneos y 23 inscripciones, y ninguna incumple las reglas.

---

## 3. Uso de Claude como guía en la capa de datos

**Qué necesitaba:**
Entender cómo construir la capa de datos (`DatabaseManager` y los DAO), porque los apuntes solo la mencionan y el ejemplo de RetroVault tenía una sola tabla.

**Qué pregunté:**
Explicaciones de conceptos y revisiones de mi código, método a método.

**Qué usé:**
Explicaciones y correcciones. El código de los DAO lo escribí yo, tomando como base RetroVault y el ejercicio de DAO de Programación del curso pasado. Las excepciones son las entradas 1 y 4.

**Justificación:**
Lo que aprendí y apliqué:
- `PRAGMA foreign_keys = ON` se ejecuta en cada conexión, porque SQLite lo desactiva por defecto y solo dura lo que dura la conexión. Sin él, no funcionan ni el `CASCADE` ni el `RESTRICT`.
- `Statement.RETURN_GENERATED_KEYS` y `getGeneratedKeys()` sirven para que `insertar` devuelva el id nuevo.
- `posicion` es `Integer` porque puede ser NULL. Al leerla, `rs.wasNull()` distingue un NULL de un 0, y al guardarla se usa `setNull`.
- Al editar una inscripción, la comprobación de posición repetida tiene que excluir la propia fila.
- Las revisiones me señalaron errores de copiar un DAO a otro sin adaptar las tablas y columnas, y los corregí.

**Comprobación:**
Una prueba con una base de datos temporal (`setRutaBD`) dio los resultados esperados: el jugador n.º 8 y la posición repetida devuelven −1; borrar un juego o un rol en uso devuelve `false`; al borrar un equipo se borran en cascada sus jugadores e inscripciones; `premioTotal()` devuelve 2050.0; y `ranking()` coincide con el cálculo hecho a mano.

---

## 4. Método `eliminar` de `RolDAO`

**Qué necesitaba:**
Comparar dos formas de escribir `eliminar` en un catálogo: con un método auxiliar (como en `JuegoDAO`) o con las dos consultas en el mismo método.

**Qué pregunté:**
Cómo quedaría `eliminar` con las dos consultas juntas.

**Qué usé:**
La versión con una sola conexión y dos `PreparedStatement`, adaptada a la tabla `rol` y a `jugador.rol_id`.

**Justificación:**
Primero cuenta los jugadores que usan ese rol; si hay alguno, devuelve `false` sin borrar. Si no, ejecuta el `DELETE`. Las dos consultas comparten la misma conexión y cualquier error devuelve `false`.

**Comprobación:**
`eliminar(1)` (rol «Capitán», en uso por varios jugadores) devuelve `false`, y el rol sigue en la base de datos.

---

# Distribución (RA7)

## 5. JAR con todas las dependencias (objetivo `-post-jar` de `build.xml`)

**Qué necesitaba:**
Un único `TourneyManager-1.0.jar` que arranque solo, sin la carpeta `lib/` al lado. El JAR normal de NetBeans (`dist/TourneyManager.jar`) necesita los jars de `lib/` para funcionar.

**Qué pregunté:**
Dónde poner el objetivo de la diapositiva «Un solo .jar con todo dentro» del tema RA7 y cómo comprobar que el JAR funciona solo.

**Qué usé (al final de `build.xml`, antes de `</project>`):**

```xml
<target name="-post-jar">
    <jar destfile="${dist.dir}/${application.title}-1.0.jar" duplicate="preserve">
        <zipfileset src="${dist.jar}" excludes="META-INF/*"/>
        <zipgroupfileset dir="${dist.dir}/lib" includes="*.jar" erroronmissingdir="false"/>
        <manifest>
            <attribute name="Main-Class" value="${main.class}"/>
        </manifest>
    </jar>
</target>
```

**Justificación:**
- `-post-jar`: NetBeans lo ejecuta automáticamente después de crear el JAR normal en cada *Clean and Build*.
- `destfile`: crea `dist/TourneyManager-1.0.jar` (`application.title` vale `TourneyManager` en `project.properties`).
- `zipfileset src="${dist.jar}"`: copia dentro las clases del JAR normal, sin su `META-INF`, para no arrastrar su manifiesto.
- `zipgroupfileset dir="${dist.dir}/lib"`: mete dentro el contenido de `flatlaf-3.7.2.jar` y `sqlite-jdbc`, que es lo que evita el `ClassNotFoundException`.
- `duplicate="preserve"`: si dos librerías traen un archivo con el mismo nombre, se queda con el primero en lugar de fallar.
- `manifest` / `Main-Class`: indica la clase que arranca (`es.izquierdofp.tourneymanager.Main`), para que funcione con doble clic o `java -jar`.

**Comprobación:**
*Clean and Build* muestra `Building jar: ...\dist\TourneyManager-1.0.jar` (12,6 MB). Copiado solo a una carpeta vacía (`$HOME\prueba`), `java -jar TourneyManager-1.0.jar` abre la aplicación con los datos, y en esa carpeta no se crea ningún `.db`: la base de datos está en `$HOME\.tourneymanager`.

---

## 6. Imagen de aplicación con jpackage

**Qué necesitaba:**
Generar la carpeta con el lanzador `.exe`, el JAR y un Java propio, que es la base del instalador y la estructura que se explica en el README.

**Qué pregunté:**
El comando de jpackage para crear la app-image con nuestros datos.

**Qué usé (PowerShell, desde la raíz del proyecto):**

```powershell
mkdir paquete
copy dist\TourneyManager-1.0.jar paquete\
& "C:\Program Files\Java\jdk-21.0.11\bin\jpackage.exe" --type app-image `
  --name TourneyManager --app-version 1.0.0 `
  --vendor "Jorge Lopez y Fabricio Caceres" `
  --input paquete --main-jar TourneyManager-1.0.jar `
  --main-class es.izquierdofp.tourneymanager.Main `
  --icon recursos\icono.ico --dest salida
```

**Justificación:**
- Se usa la ruta completa de `jpackage.exe` del JDK 21 porque en el equipo también está el JDK 26, y si no la imagen llevaría dentro un Java 26.
- `--type app-image`: crea la carpeta de la aplicación sin instalador (el instalador se hace después con Inno Setup).
- `--input paquete`: carpeta que contiene **solo** el JAR con dependencias; si se pusiera `dist/` entera se copiarían también el JAR normal y `lib/`.
- `--main-jar` y `--main-class`: el JAR y la clase que arranca la aplicación.
- `--name`, `--app-version`, `--vendor`: nombre, versión 1.0.0 y autor que aparecen en el `.exe` y en Windows.
- `--icon recursos\icono.ico`: icono propio del lanzador (en Windows tiene que ser `.ico`).
- `--dest salida`: carpeta donde se genera (`salida\TourneyManager\`). `paquete/` y `salida/` están en el `.gitignore`.
- El `` ` `` al final de cada línea continúa el comando en PowerShell.

**Comprobación:**
Se crea `salida\TourneyManager\` con `TourneyManager.exe` (con el icono del trofeo), `app\` y `runtime\`. Al ejecutar `TourneyManager.exe` se abre la aplicación sin usar el Java instalado.

---

## 7. Instalador de Windows con Inno Setup (`instalador.iss`)

**Qué necesitaba:**
Un instalador que incluya el JRE, cree la entrada del menú Inicio y se pueda desinstalar desde *Configuración → Aplicaciones*. No usé `jpackage --type exe` porque necesita WiX 3 y .NET Framework 3.5, que requieren permisos de administrador que no tengo en el equipo del aula (vía «Alternativa sin WiX» del tema RA7).

**Qué pregunté:**
El script de Inno Setup adaptado a nuestro proyecto, partiendo del de la diapositiva del tema RA7.

**Qué usé:** el archivo `instalador.iss` de la raíz del repositorio, compilado con Inno Setup 6.7.4 (*Build → Compile*).

**Justificación** (respecto al de la diapositiva, que ya explica la mayoría de líneas):
- `[Setup]`: nombre, versión 1.0.0, autor, carpeta por defecto en *Archivos de programa* (`{autopf}`), grupo del menú Inicio, nombre del instalador (`TourneyManager-1.0.0-setup`) e icono del instalador (`SetupIconFile`).
- `UninstallDisplayIcon` (añadido): hace que en *Configuración → Aplicaciones* aparezca el icono del trofeo.
- `ArchitecturesAllowed` / `ArchitecturesInstallIn64BitMode`: instala como programa de 64 bits, porque el Java que lleva dentro es de 64 bits.
- `PrivilegesRequiredOverridesAllowed=dialog` (añadido): el instalador pregunta si instalar para todos los usuarios (en `C:\Program Files`, con administrador) o solo para el usuario actual (en `AppData\Local\Programs`, sin administrador). Lo necesitaba para poder instalarlo y probarlo en el aula.
- `[Languages]`: asistente en español.
- `[Tasks]`: casilla opcional para el acceso directo en el escritorio.
- `[Files]`: copia toda la carpeta `salida\TourneyManager` (el `.exe`, `app\` y `runtime\`). `recursesubdirs` incluye las subcarpetas y `createallsubdirs` (añadido) crea también las vacías del `runtime`; si faltara `app\` o `runtime\`, el programa instalado no arrancaría.
- `[Icons]`: entradas del menú Inicio (la aplicación y «Desinstalar TourneyManager») y el acceso directo del escritorio si se marca la tarea.
- `[Run]`: ofrece abrir la aplicación al terminar la instalación.

**Comprobación:**
La compilación genera `instalador\TourneyManager-1.0.0-setup.exe` (46,8 MB). Al instalarlo: el asistente muestra el modo de instalación, la carpeta de destino, la carpeta del menú Inicio y el acceso directo; al terminar se abre la aplicación; aparece en el menú Inicio con su icono; y en *Configuración → Aplicaciones* sale «TourneyManager versión 1.0.0», de Jorge Lopez y Fabricio Caceres, con el icono y 165 MB. Las capturas están en `capturas/`. El instalador está en la Release v1.0.

---

## 8. Icono de la aplicación

**Qué necesitaba:**
Un icono propio para el lanzador, el instalador, el menú Inicio y *Configuración → Aplicaciones* (`.ico` para Windows).

**Qué pregunté:**
Que generara un icono sencillo para la aplicación.

**Qué usé:**
`recursos/icono.png` y `recursos/icono.ico` (un trofeo dorado con las letras «TM» sobre fondo azul oscuro), generados por Claude. El `.ico` incluye varios tamaños (de 16×16 a 256×256) para que se vea bien en todos los sitios de Windows.

**Justificación:**
jpackage (`--icon`) e Inno Setup (`SetupIconFile`) necesitan un `.ico` en Windows. El `.png` se guarda para usarlo en otros sistemas o en el README.

**Comprobación:**
El icono se ve en `TourneyManager.exe`, en el asistente de instalación, en el menú Inicio y en *Configuración → Aplicaciones*.

---

## 9. Descripción de la Release v1.0

**Qué necesitaba:**
Un texto breve para la Release de GitHub.

**Qué pregunté:**
Que me escribiera una descripción muy corta.

**Qué usé:**
La descripción de la Release v1.0: qué es la aplicación, que el JAR necesita Java 21 y que el instalador es para Windows 10/11 de 64 bits y no necesita Java.

**Justificación:**
Es solo informativa. Comprobé que lo que dice es cierto: el JAR funciona con Java 21 y el instalador lleva su propio Java.

---

# Parte de Fabricio Cáceres

En esta parte explico para qué usé la IA en mi parte del proyecto (interfaz gráfica). Uso Claude como ayuda, no como sustituto. El código lo he escrito y lo he probado yo.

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

## Conclusión de Fabricio

La IA me sirvió para resolver dudas y errores, y para encontrar el camino en B4. Todo lo que ha entrado en el proyecto lo he revisado y probado yo antes de subirlo.

---

## 10. Redacción de este archivo

El texto de las entradas 1 a 9 lo redactó Claude. La parte de Fabricio estaba antes en un archivo aparte (`IaFrabricio.md`); Claude la unió a este archivo y quitó lo que no correspondía a su trabajo (la distribución y los apartados del README, que hizo Jorge).
