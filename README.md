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

