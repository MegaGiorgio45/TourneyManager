# Registro de uso de IA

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

## 4. Redacción de este archivo

El texto de este `IA.md` lo redactó Claude.
