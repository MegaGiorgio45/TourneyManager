# TourneyManager

Gestor de torneos de eSports. Trabajo Nº2 de Desarrollo de Interfaces (2º DAM, IzquierdoFP).

## 1. Temática y autores

Hemos hecho TourneyManager, un gestor de torneos de eSports.

La idea surge del **Aragón eSports Club**, una asociación de Zaragoza que durante la temporada apunta equipos amateur a torneos de distintos juegos. Hasta ahora lo llevaban todo en una hoja de cálculo compartida y les daba bastantes problemas: inscripciones que se perdían, equipos apuntados a torneos que ya estaban completos, no tener claro qué jugadores había en cada equipo... y al acabar la temporada el ranking lo sacaban a mano.

La aplicación está pensada para las dos personas de la junta que organizan la temporada, que la usarían desde el ordenador del local. Con ella pueden:

- Dar de alta los equipos con sus jugadores y el rol de cada uno.
- Crear torneos, inscribir equipos (máximo 16 por torneo) y apuntar en qué posición ha quedado cada uno.
- Ver la clasificación de cada torneo y el ranking de toda la temporada.
- Saber rápidamente qué torneos ya se han jugado, cuáles están a punto y cuáles quedan lejos, porque cada uno sale de un color.

**Autores:**

| Nombre | GitHub |
|---|---|
| Jorge López Val | [@MegaGiorgio45](https://github.com/MegaGiorgio45) |
| Fabricio Cáceres | [@fabriciocaceres422](https://github.com/fabriciocaceres422) |

## 2. Capturas de la aplicación

### Ventana principal

Así se ve la ventana al abrirla, con el tema claro y con el oscuro.

![Tema claro](capturas/10-ventana-tema-claro.png)
![Tema oscuro](capturas/11-ventana-tema-oscuro.png)

### Pestañas de torneos e inscripciones

En Torneos se ven los colores según la fecha, y en Inscripciones el podio en oro, plata y bronce.

![Torneos](capturas/12-pestana-torneos.png)
![Inscripciones](capturas/13-pestana-inscripciones.png)

### Diálogos

Los formularios para crear y editar equipos, torneos, jugadores e inscripciones, y el de juegos y roles.

![Equipo](capturas/14-dialogo-equipo.png)
![Torneo](capturas/15-dialogo-torneo.png)
![Jugador](capturas/16-dialogo-jugador.png)
![Inscripción](capturas/17-dialogo-inscripcion.png)
![Juegos y roles](capturas/18-dialogo-catalogos.png)

### Clasificación y ranking

La clasificación de un torneo concreto y el ranking con los puntos de toda la temporada.

![Clasificación de un torneo](capturas/19-clasificacion.png)
![Ranking global](capturas/20-ranking-global.png)

## 3. Requisitos del sistema

| | Instalador | JAR |
|---|---|---|
| Sistema operativo | Windows 10 u 11 (64 bits) | Cualquiera con Java 21 (nosotros solo lo hemos probado en Windows) |
| Java | No hace falta, el instalador ya lleva el suyo | Java 21 |
| Espacio en disco | Unos 170 MB | Unos 15 MB |
| Permisos | Administrador solo si se instala para todos los usuarios | Ninguno |

## 4. Instalación

Los dos archivos se descargan de la **[Release v1.0](https://github.com/MegaGiorgio45/TourneyManager/releases/tag/v1.0)**:

- `TourneyManager-1.0.0-setup.exe`, el instalador para Windows.
- `TourneyManager-1.0.jar`, el JAR con todas las librerías incluidas.

### 4.1 Instalador de Windows

1. Descarga `TourneyManager-1.0.0-setup.exe` de la Release y ejecútalo.

2. Lo más probable es que salte **SmartScreen**, porque el instalador no está firmado. Dale a **Más información** y después a **Ejecutar de todas formas**.

   ![Aviso de SmartScreen](capturas/01-smartscreen.png)

   ![Ejecutar de todas formas](capturas/01b-smartscreen-ejecutar.png)

3. Elige si lo instalas para todos los usuarios del equipo (pide permisos de administrador) o solo para ti.

   ![Modo de instalación](capturas/02-modo-instalacion.png)

4. Elige la carpeta donde se instala. Puedes dejar la que viene o cambiarla con **Examinar**.

   ![Carpeta de destino](capturas/03-carpeta-destino.png)

5. Después pregunta el nombre de la carpeta del menú Inicio. Por defecto pone `TourneyManager`.

   ![Carpeta del menú Inicio](capturas/04-carpeta-menu-inicio.png)

6. Si quieres acceso directo en el escritorio, marca la casilla.

   ![Tareas adicionales](capturas/05-tareas-adicionales.png)

7. Sale un resumen con todo lo elegido. Pulsa **Instalar**.

   ![Listo para instalar](capturas/06-listo-para-instalar.png)

8. Al terminar, si dejas marcada **Abrir TourneyManager**, la aplicación se abre al darle a **Finalizar**. La primera vez crea la base de datos y la rellena con datos de prueba.

   ![Aplicación abierta tras instalar](capturas/07-app-abierta.png)

9. Para comprobar que se ha instalado bien, en el menú Inicio tiene que aparecer la aplicación y también **Desinstalar TourneyManager**:

   ![Menú Inicio](capturas/09-menu-inicio.png)

   Y en **Configuración → Aplicaciones → Aplicaciones instaladas** aparece con la versión 1.0.0 y nosotros como editor:

   ![Configuración → Aplicaciones](capturas/08-configuracion-aplicaciones.png)

### 4.2 JAR

1. Primero mira qué versión de Java tienes. En una consola:

   ```
   java -version
   ```

   Tiene que poner `21` en la primera línea. Si no, se puede descargar de [Adoptium](https://adoptium.net/) o de la web de Oracle.

   Si tienes varias versiones de Java, puede que `java -version` muestre otra aunque el 21 esté instalado (en los ordenadores del aula sale la 26). En ese caso usa la ruta completa del Java 21 en vez de `java`, tanto para comprobar la versión como para abrir el JAR:

   ```
   "<carpeta del JDK 21>\bin\java.exe" -jar TourneyManager-1.0.jar
   ```

2. Descarga `TourneyManager-1.0.jar` de la Release y déjalo en la carpeta que quieras. No necesita nada más al lado porque FlatLaf y sqlite-jdbc ya van metidas dentro.

3. Para abrirlo:
   - Doble clic, si en tu equipo los `.jar` se abren con Java.
   - O desde una consola en la carpeta del JAR:

     ```
     java -jar TourneyManager-1.0.jar
     ```

   ![Arranque con java -jar](capturas/jar-arranque.png)

El JAR y la versión instalada usan la misma base de datos (está explicado en el apartado 6), así que da igual con cuál lo abras, los datos son los mismos.

## 5. Uso rápido

La ventana principal tiene tres pestañas: **Equipos**, **Torneos** e **Inscripciones**. Abajo hay una barra donde se ve cuántos equipos y jugadores hay, el total de premios, la hora y qué ha pasado con la última acción.

**Buscar.** En cada pestaña hay un campo de búsqueda que va filtrando la tabla según escribes. Da igual mayúsculas o minúsculas.

**Crear, editar y eliminar.** Funciona sobre la pestaña en la que estés, y se puede hacer de varias formas:

| Acción | Botón | Menú | Atajo |
|---|---|---|---|
| Nuevo | Nuevo / Nueva inscripción | Edición → Nuevo | `Ctrl+N` |
| Editar | Editar | Edición → Editar | `Ctrl+E` |
| Eliminar | Eliminar | Edición → Eliminar | `Supr` |

También vale con clic derecho sobre una fila. Antes de borrar siempre pide confirmación. Ojo: si borras un equipo se borran también sus jugadores e inscripciones, y si borras un torneo, sus inscripciones.

**Jugadores.** En Equipos, al seleccionar un equipo aparecen sus jugadores debajo, y con **Añadir**, **Editar** y **Quitar** se gestiona la plantilla. Como mucho puede haber 7 jugadores por equipo.

**Inscripciones.** Con **Nueva inscripción** se apunta un equipo a un torneo. La posición se puede dejar vacía hasta que se juegue el torneo. Si el torneo ya tiene 16 equipos, o si esa posición ya la tiene otro equipo, la aplicación avisa.

**Colores.** En Torneos, los que ya se han jugado salen en gris, los de los próximos 7 días en naranja y el resto en verde. En Inscripciones, los tres primeros puestos salen en oro, plata y bronce.

**Juegos y roles.** Desde **Edición → Juegos y roles...** se pueden añadir, cambiar de nombre o borrar. Si alguno está en uso no deja borrarlo. Los cambios aparecen directamente en los desplegables de los formularios.

**Clasificación y ranking.** Está en **Ver → Clasificación y ranking**, o en el botón **Clasificación** de la pestaña Inscripciones. Hay dos pestañas:
- **Clasificación del torneo**: eliges el torneo y salen los equipos ordenados por posición, con el podio en colores.
- **Ranking global**: los puntos de toda la temporada. El primero se lleva 10, el segundo 6, el tercero 4 y los demás 1.

**Exportar a CSV.** Con **Archivo → Exportar a CSV...** (`Ctrl+S`) se guarda la tabla de la pestaña activa en un `.csv` para abrirlo con Excel o LibreOffice. Si no pones la extensión, la añade sola.

**Tema.** En **Ver** se puede cambiar entre tema claro y oscuro sin reiniciar.

**Salir.** **Archivo → Salir** (`Ctrl+Q`) o cerrando la ventana.

## 6. Configuración y administración

### Base de datos

Los datos van en un archivo SQLite dentro de la carpeta del usuario:

```
C:\Users\<usuario>\.tourneymanager\tourneymanager.db
```

En macOS y Linux (usando el JAR) está en `~/.tourneymanager/tourneymanager.db`.

No la hemos puesto en la carpeta de instalación porque en *Archivos de programa* un usuario normal no tiene permisos de escritura. La consecuencia es que cada usuario de Windows tiene sus propios datos.

Para llegar a la carpeta rápido, escribe `%USERPROFILE%\.tourneymanager` en la barra del Explorador. Como empieza por punto a veces no se ve navegando, pero con la ruta se abre sin problema.

### Primer arranque

Si no existe la base de datos, la aplicación la crea al arrancar con datos de prueba: 5 juegos, 4 roles, 8 equipos (32 jugadores), 6 torneos y 23 inscripciones. Las fechas de los torneos se calculan a partir del día en que se crea, para que siempre haya torneos pasados, próximos y futuros y se vean los tres colores.

### Configuración

- El tema se cambia en el menú Ver. Al abrir la aplicación siempre sale en claro.
- Los juegos y roles se editan en Edición → Juegos y roles...

No hay ningún archivo de configuración y la ruta de la base de datos no se puede cambiar.

### Copia de seguridad

Cierra TourneyManager y copia `tourneymanager.db` donde quieras, por ejemplo a un pendrive como `tourneymanager-2026-12-09.db`.

Con PowerShell:

```powershell
Copy-Item "$HOME\.tourneymanager\tourneymanager.db" "D:\copias\tourneymanager-$(Get-Date -Format yyyy-MM-dd).db"
```

Es importante cerrar antes la aplicación, si no el archivo se puede copiar a medias.

### Restaurar

1. Cierra TourneyManager.
2. Copia tu copia de seguridad en `C:\Users\<usuario>\.tourneymanager\` con el nombre `tourneymanager.db` (sustituyendo el que ya hay).
3. Abre la aplicación.

### Empezar de cero

Con la aplicación cerrada, borra `tourneymanager.db` (o mejor renómbralo, por si acaso). La próxima vez que la abras se crea otra vez con los datos de prueba.

### Desinstalar

Antes de nada, cierra TourneyManager. Si la aplicación está abierta, el desinstalador no puede borrar el `.exe` ni las DLL de Java y se quedan en la carpeta.

Se puede desde **Configuración → Aplicaciones → Aplicaciones instaladas → TourneyManager → Desinstalar** o desde **Menú Inicio → TourneyManager → Desinstalar TourneyManager**.

![Desinstalar desde Configuración](capturas/desinstalar.png)

El desinstalador borra la carpeta de instalación (el lanzador, `app\` y `runtime\`), pero **la base de datos se queda**. Después de desinstalar, `tourneymanager.db` sigue en `C:\Users\<usuario>\.tourneymanager\`:

![La base de datos sigue después de desinstalar](capturas/bd-tras-desinstalar.png)

Esto pasa porque el desinstalador solo quita lo que copió el instalador, y la base de datos la crea la propia aplicación al arrancar por primera vez. Viene bien si luego se reinstala, porque los datos siguen ahí. Si quieres borrarlo todo, elimina también a mano la carpeta `C:\Users\<usuario>\.tourneymanager`.

## 7. Métodos de empaquetado

| Método | Qué es | Ventajas | Inconvenientes | Cuándo usarlo |
|---|---|---|---|---|
| **JAR normal** | El `.jar` que saca NetBeans con Clean and Build. Solo lleva nuestras clases; las librerías van aparte en `lib/`. | Ocupa muy poco y no hay que configurar nada. | Hace falta Java. Si copias el `.jar` sin `lib/`, da `ClassNotFoundException` y no arranca. | Mientras desarrollas, o para alguien que ya tiene Java y no le importa copiar la carpeta entera. |
| **JAR con dependencias** (*fat JAR*) | Un solo `.jar` con nuestras clases y las de FlatLaf y sqlite-jdbc. Lo generamos con el objetivo `-post-jar` del `build.xml`. | Un único archivo que va en Windows, Linux y macOS, con doble clic o `java -jar`. | Sigue necesitando Java 21. No crea accesos directos ni tiene desinstalador. | Para gente con Java instalado (otros programadores, los profesores) o si hay que usarlo en varios sistemas. |
| **Imagen de aplicación** (`jpackage --type app-image`) | Una carpeta con un `.exe` lanzador, nuestro JAR y un Java propio. | No necesita Java instalado. Se puede meter en un `.zip` y usar sin instalar. | Ocupa bastante (unos 165 MB). No sale en el menú Inicio ni en Configuración. Solo funciona en el sistema donde se generó. | Como versión portable (en un pendrive, por ejemplo) o como paso previo para el instalador. |
| **Instalador nativo** (jpackage `--type exe`/`msi`, o app-image + Inno Setup) | Un `.exe` o `.msi` con asistente que copia la imagen de aplicación al equipo. Nosotros lo hicimos con Inno Setup. | Es lo que espera cualquier usuario: asistente en español, menú Inicio, acceso directo, desinstalador y sin necesidad de Java. | Es lo que más ocupa (unos 47 MB el instalador y 165 MB ya instalado). Hay que hacer uno para cada sistema operativo. Sin firma, Windows muestra el aviso de SmartScreen. | Para dárselo a usuarios finales, como la junta del club, que no tienen por qué saber qué es Java. |

## 8. Estructura del paquete de instalación

Lo que copia el instalador es la imagen de aplicación que genera `jpackage --type app-image`. Este es el árbol (sacado con `tree /F /A` y recortado):

```
TourneyManager
|   TourneyManager.exe
|
+---app
|       .jpackage.xml
|       TourneyManager-1.0.jar
|       TourneyManager.cfg
|
\---runtime
    |   release
    |
    +---bin
    |   |   java.dll
    |   |   jli.dll
    |   |   ...
    |   \---server
    |           jvm.dll
    +---conf
    |   ...
    +---legal
    |   ...
    \---lib
        |   modules
        |   ...
```

- **`TourneyManager.exe`** es el lanzador que genera jpackage, con nuestro icono. En realidad no contiene la aplicación: lo que hace es leer `app\TourneyManager.cfg`, arrancar la máquina virtual que hay en `runtime\` y decirle qué JAR y qué clase ejecutar.
- **`app\`** es la aplicación:
  - `TourneyManager-1.0.jar`, el mismo JAR con dependencias de la Release.
  - `TourneyManager.cfg`, la configuración del lanzador, con el classpath y la clase principal (`es.izquierdofp.tourneymanager.Main`).
- **`runtime\`** es el Java que va incluido. Lo crea jpackage con jlink a partir de nuestro JDK 21, y por eso no hace falta tener Java instalado. Tiene la estructura normal de un JRE: `bin\` (la JVM y sus DLL), `conf\`, `legal\` (licencias), `lib\` (los módulos, en el archivo `modules`) y `release` con la versión. No lo recortamos con `--add-modules`, así que lleva más módulos de los que usamos, y por eso la instalación ocupa unos 165 MB.

El instalador de Inno Setup copia toda esta carpeta en:

- `C:\Program Files\TourneyManager\` si se instala para todos los usuarios.
- `C:\Users\<usuario>\AppData\Local\Programs\TourneyManager\` si se instala solo para el usuario actual.

Además crea los accesos del menú Inicio (y el del escritorio si se marcó) y registra la aplicación en Configuración → Aplicaciones. La base de datos no va en el paquete, la crea la aplicación en la carpeta del usuario la primera vez que se abre (apartado 6).
