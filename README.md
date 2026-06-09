# 📸 CameraGalery

![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![SQLite](https://img.shields.io/badge/SQLite-07405E?style=for-the-badge&logo=sqlite&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=for-the-badge&logo=gradle&logoColor=white)
![XML](https://img.shields.io/badge/XML-5C32B7?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-En%20desarrollo-5C32B7?style=for-the-badge)

**CameraGalery** es una aplicación móvil desarrollada en **Java para Android**, orientada a la captura, almacenamiento, visualización, edición y eliminación de fotografías tomadas desde la cámara del dispositivo.

El proyecto implementa una galería personalizada donde cada fotografía se guarda con su ruta, título y fecha de creación dentro de una base de datos local **SQLite**. La aplicación utiliza `FileProvider` para manejar de forma segura la URI del archivo generado por la cámara y `RecyclerView` para mostrar las fotos almacenadas.

<p align="center">
  <img src="https://raw.githubusercontent.com/SalazarPaulo/CameraGalery/main/Img_project/perfil.jpg" width="300px" alt="Pantalla de presentación CameraGalery"/>
</p>

---

## 📌 Tabla de contenido

- [Descripción](#-descripción)
- [Características principales](#-características-principales)
- [Tecnologías utilizadas](#-tecnologías-utilizadas)
- [Capturas del proyecto](#-capturas-del-proyecto)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Arquitectura interna](#-arquitectura-interna)
- [Flujo general de la aplicación](#-flujo-general-de-la-aplicación)
- [Funcionamiento de la cámara](#-funcionamiento-de-la-cámara)
- [Persistencia con SQLite](#-persistencia-con-sqlite)
- [Galería con RecyclerView](#-galería-con-recyclerview)
- [Edición y eliminación de fotos](#-edición-y-eliminación-de-fotos)
- [Permisos y FileProvider](#-permisos-y-fileprovider)
- [Diseño de interfaz](#-diseño-de-interfaz)
- [Animaciones](#-animaciones)
- [Descripción técnica por archivo](#-descripción-técnica-por-archivo)
- [Cómo ejecutar el proyecto](#-cómo-ejecutar-el-proyecto)
- [Configuración técnica](#-configuración-técnica)
- [Conceptos aplicados](#-conceptos-aplicados)
- [Mejoras futuras](#-mejoras-futuras)
- [Posibles mejoras técnicas](#-posibles-mejoras-técnicas)
- [Autor](#-autor)
- [Licencia](#-licencia)
- [Estado del proyecto](#-estado-del-proyecto)

---

## 📖 Descripción

Este proyecto consiste en una aplicación Android que permite al usuario tomar fotografías con la cámara del dispositivo y almacenarlas dentro de una galería propia.

La aplicación no solo muestra la foto tomada en pantalla, sino que también registra información asociada a cada imagen en una base de datos SQLite. Cada registro contiene:

- ID de la foto.
- Ruta física donde se guardó la imagen.
- Fecha de creación.
- Título de la imagen.

Además, el usuario puede abrir la galería, seleccionar una foto, visualizar sus detalles, modificar el título y eliminar el registro de la base de datos.

---

## ✨ Características principales

- Aplicación Android desarrollada en **Java**.
- Captura de fotografías usando la cámara del dispositivo.
- Uso de `MediaStore.ACTION_IMAGE_CAPTURE`.
- Creación de archivos `.jpg` temporales para guardar fotos.
- Manejo seguro de rutas mediante `FileProvider`.
- Almacenamiento local de información usando **SQLite**.
- Base de datos llamada `Galeria`.
- Tabla principal llamada `Fotos`.
- Registro de ruta, título y fecha de creación.
- Listado de fotos mediante `RecyclerView`.
- Adaptador personalizado para mostrar cada foto.
- Visualización de imagen, ID, título y fecha.
- Pantalla de detalle para cada fotografía.
- Edición del título de una foto.
- Eliminación de fotos desde la base de datos.
- Pantalla de presentación inicial.
- Animación visual en la pantalla de presentación.
- Fondos con gradientes animados.
- Interfaz construida con XML.
- Proyecto gestionado con Gradle.

---

## 🛠️ Tecnologías utilizadas

- **Java**
- **Android SDK**
- **Android Studio**
- **Gradle**
- **SQLite**
- **SQLiteOpenHelper**
- **RecyclerView**
- **FileProvider**
- **MediaStore**
- **XML Layouts**
- **ConstraintLayout**
- **CardView**
- **AppCompat**
- **Material Components**

---

## 🖼️ Capturas del proyecto

Las siguientes capturas pertenecen a la carpeta `Img_project` del repositorio.

### Pantalla de presentación

<p align="center">
  <img src="https://raw.githubusercontent.com/SalazarPaulo/CameraGalery/main/Img_project/perfil.jpg" width="300px" alt="Pantalla de presentación"/>
</p>

La pantalla de presentación muestra el nombre del proyecto, los integrantes, el grupo y un botón para iniciar la aplicación. También incluye una imagen animada mediante `ObjectAnimator`.

---

### Pantalla de edición y detalle de foto

<p align="center">
  <img src="https://raw.githubusercontent.com/SalazarPaulo/CameraGalery/main/Img_project/edicion.jpg" width="300px" alt="Pantalla de edición de foto"/>
</p>

La pantalla de detalle permite visualizar una fotografía guardada, ver su número, título y fecha, además de regresar a la galería, eliminar la foto o guardar un nuevo título.

---

### Vista compacta

| Presentación | Edición de foto |
|-------------|-----------------|
| <img src="https://raw.githubusercontent.com/SalazarPaulo/CameraGalery/main/Img_project/perfil.jpg" width="250px" alt="Pantalla de presentación"/> | <img src="https://raw.githubusercontent.com/SalazarPaulo/CameraGalery/main/Img_project/edicion.jpg" width="250px" alt="Pantalla de edición"/> |

---

## 📁 Estructura del proyecto

```text
CameraGalery/
│
├── README.md
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── gradle.properties
│
├── Img_project/
│   ├── perfil.jpg
│   ├── edicion.jpg
│   └── semestral_hp4.pdf
│
└── app/
    ├── build.gradle
    ├── proguard-rules.pro
    │
    └── src/
        ├── androidTest/
        ├── test/
        │
        └── main/
            ├── AndroidManifest.xml
            │
            ├── java/
            │   └── com/example/semestral/
            │       ├── DbFotos.java
            │       ├── DbHelper.java
            │       ├── FotoActivity.java
            │       ├── Fotos.java
            │       ├── GaleriaActivity.java
            │       ├── ListaFotosAdapter.java
            │       ├── MainActivity.java
            │       └── Presentacion.java
            │
            └── res/
                ├── anim/
                │   ├── animacion_flotar.xml
                │   ├── animacion_lista.xml
                │   └── layout_animacion_lista.xml
                │
                ├── drawable/
                │   ├── gradiente1.xml
                │   ├── gradiente2.xml
                │   ├── gradiente_lista.xml
                │   ├── ic_launcher_background.xml
                │   ├── utp.png
                │   ├── utp1.png
                │   └── yoda.png
                │
                ├── layout/
                │   ├── activity_foto.xml
                │   ├── activity_galeria.xml
                │   ├── activity_main.xml
                │   ├── activity_presentacion.xml
                │   └── lista_item_foto.xml
                │
                ├── values/
                │   ├── colors.xml
                │   ├── strings.xml
                │   └── themes.xml
                │
                └── xml/
                    └── file_paths.xml
```

---

## 🧩 Arquitectura interna

El proyecto sigue una arquitectura sencilla basada en actividades Android, una capa de persistencia local y una capa de presentación mediante layouts XML.

```text
Activities
   │
   ▼
Layouts XML
   │
   ▼
Lógica Java
   │
   ▼
SQLiteOpenHelper
   │
   ▼
SQLite Database
```

La aplicación se puede dividir en cuatro áreas principales:

### 1. Presentación

La pantalla inicial está controlada por `Presentacion.java` y diseñada en `activity_presentacion.xml`.

Su función es mostrar una introducción del proyecto y permitir el acceso a la pantalla principal.

---

### 2. Captura de fotos

La captura se administra desde `MainActivity.java`.

Esta actividad abre la cámara, crea el archivo de imagen, recibe el resultado de la captura y registra la foto en la base de datos.

---

### 3. Galería

La galería está controlada por `GaleriaActivity.java`.

Utiliza un `RecyclerView` y el adaptador `ListaFotosAdapter` para mostrar las fotos registradas en SQLite.

---

### 4. Detalle, edición y eliminación

La pantalla de detalle está controlada por `FotoActivity.java`.

Permite mostrar la foto seleccionada, editar su título y eliminar el registro de la base de datos.

---

## 🔄 Flujo general de la aplicación

El flujo principal de la app es el siguiente:

```text
Presentacion
   │
   ▼
MainActivity
   │
   ├── Tomar foto
   │       ├── Crear archivo .jpg
   │       ├── Obtener URI con FileProvider
   │       ├── Abrir cámara
   │       ├── Guardar foto físicamente
   │       └── Registrar ruta y título en SQLite
   │
   └── Ver galería
           ├── Consultar tabla Fotos
           ├── Mostrar registros en RecyclerView
           └── Abrir detalle de foto
                   ├── Ver imagen
                   ├── Editar título
                   ├── Eliminar foto
                   └── Regresar a galería
```

---

## 📷 Funcionamiento de la cámara

La captura de fotos se realiza desde `MainActivity.java`.

Primero se crea un `Intent` con la acción de captura de imagen:

```java
Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
```

Luego se verifica si existe una aplicación capaz de manejar esa acción:

```java
if (intent.resolveActivity(getPackageManager()) != null) {
    // Crear archivo y abrir cámara
}
```

Después se crea un archivo temporal donde se guardará la imagen:

```java
File imagen = File.createTempFile(nombreImagen, ".jpg", directorio);
```

La ruta absoluta del archivo se almacena para ser registrada posteriormente:

```java
rutaImagen = imagen.getAbsolutePath();
tituloImagen = imagen.getName();
```

Finalmente se genera una URI segura usando `FileProvider`:

```java
Uri fotoUri = FileProvider.getUriForFile(
    this,
    "com.example.semestral_galeria.fileprovider",
    imagenArchivo
);
```

Esa URI se envía a la cámara mediante:

```java
intent.putExtra(MediaStore.EXTRA_OUTPUT, fotoUri);
startActivityForResult(intent, 1);
```

Cuando la cámara termina, `onActivityResult()` recibe el resultado y guarda la información en SQLite:

```java
long id = dbFotos.insertarFoto(rutaImagen.toString(), tituloImagen.toString());
```

Luego carga la imagen en pantalla:

```java
Bitmap imageBitmap = BitmapFactory.decodeFile(rutaImagen);
imageView.setImageBitmap(imageBitmap);
```

---

## 🗄️ Persistencia con SQLite

La aplicación utiliza SQLite para almacenar la información de las fotos.

La base de datos se llama:

```text
Galeria
```

La tabla principal se llama:

```text
Fotos
```

La tabla se crea en `DbHelper.java`:

```java
db.execSQL(String.format(
    "CREATE TABLE %s(" +
            "ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "RutaImagen TEXT NOT NULL, " +
            "FechaCreacion DATETIME DEFAULT CURRENT_TIMESTAMP, " +
            "TituloImagen TEXT NOT NULL)",
    TABLE_FOTOS
));
```

### Campos de la tabla `Fotos`

| Campo | Tipo | Descripción |
|------|------|-------------|
| `ID` | INTEGER | Identificador único autoincremental. |
| `RutaImagen` | TEXT | Ruta local donde se guardó la fotografía. |
| `FechaCreacion` | DATETIME | Fecha y hora de creación del registro. |
| `TituloImagen` | TEXT | Nombre o título de la fotografía. |

---

## 🧱 Operaciones de base de datos

Las operaciones CRUD principales se encuentran en `DbFotos.java`.

### Insertar foto

```java
public long insertarFoto(String rutaImagen, String tituloImagen)
```

Guarda en la base de datos la ruta y el título de la imagen.

---

### Mostrar fotos

```java
public ArrayList<Fotos> mostrarFotos()
```

Consulta todos los registros de la tabla `Fotos` y los retorna en una lista de objetos `Fotos`.

---

### Actualizar título

```java
public boolean actualizarFoto(int id, String nuevoTitulo)
```

Actualiza el título de una foto específica según su ID.

---

### Eliminar foto

```java
public boolean eliminarFoto(int id)
```

Elimina un registro de la tabla `Fotos` según su ID.

---

## 🖼️ Galería con RecyclerView

La galería se muestra en `GaleriaActivity.java`.

Primero se obtiene la referencia al `RecyclerView`:

```java
listaFotos = findViewById(R.id.listaFotos);
```

Luego se configura con un `LinearLayoutManager`:

```java
listaFotos.setLayoutManager(new LinearLayoutManager(this));
```

Después se crea el adaptador personalizado:

```java
ListaFotosAdapter adapter = new ListaFotosAdapter(this, dbFotos.mostrarFotos());
```

Y finalmente se asigna al `RecyclerView`:

```java
listaFotos.setAdapter(adapter);
```

---

## 🧾 Adaptador de fotos

El adaptador personalizado se encuentra en `ListaFotosAdapter.java`.

Su función es convertir cada objeto `Fotos` en un elemento visual dentro del `RecyclerView`.

Cada item muestra:

- ID de la foto.
- Miniatura de la imagen.
- Título.
- Fecha de creación.

En `onBindViewHolder()` se carga la imagen desde su ruta:

```java
Bitmap fotoBitmap = BitmapFactory.decodeFile(listaFotos.get(position).getRutaImagen());
holder.imageViewFoto.setImageBitmap(fotoBitmap);
```

También se envían datos a `FotoActivity` cuando el usuario toca una foto:

```java
intent.putExtra("ID", id);
intent.putExtra("Foto", listaFotos.get(position).getRutaImagen());
intent.putExtra("Titulo", listaFotos.get(position).getTituloImagen());
intent.putExtra("Fecha", listaFotos.get(position).getFechaCreacion());
```

---

## 📝 Edición y eliminación de fotos

La edición y eliminación se realiza desde `FotoActivity.java`.

La actividad recibe los datos enviados desde la galería:

```java
fotoBitmap = BitmapFactory.decodeFile(getIntent().getStringExtra("Foto"));
idDb = Integer.parseInt(getIntent().getStringExtra("ID"));
titulo = getIntent().getStringExtra("Titulo");
fecha = getIntent().getStringExtra("Fecha");
```

Luego muestra esos datos en pantalla:

```java
idFoto2.setText(id);
tituloFoto2.setText(titulo);
fechaFoto2.setText(fecha);
imageViewFoto2.setImageBitmap(fotoBitmap);
```

Para actualizar el título:

```java
dbFotos.actualizarFoto(idDb, nuevoTitulo);
```

Para eliminar la foto:

```java
dbFotos.eliminarFoto(idDb);
```

---

## 🔐 Permisos y FileProvider

El manifiesto declara el uso de cámara:

```xml
<uses-feature
    android:name="android.hardware.camera"
    android:required="true" />
```

También declara permiso de escritura externa:

```xml
<uses-permission
    android:name="android.permission.WRITE_EXTERNAL_STORAGE" />
```

La app utiliza `FileProvider` para compartir la ubicación del archivo temporal con la cámara:

```xml
<provider
    android:name="androidx.core.content.FileProvider"
    android:authorities="com.example.semestral_galeria.fileprovider"
    android:exported="false"
    android:grantUriPermissions="true">
    <meta-data
        android:name="android.support.FILE_PROVIDER_PATHS"
        android:resource="@xml/file_paths" />
</provider>
```

El archivo `file_paths.xml` define el acceso al directorio externo de la app:

```xml
<paths xmlns:android="http://schemas.android.com/apk/res/android">
    <external-files-path
        name="mis_fotos"
        path="." />
</paths>
```

---

## 🎨 Diseño de interfaz

La interfaz está construida usando archivos XML dentro de `res/layout`.

| Layout | Función |
|-------|---------|
| `activity_presentacion.xml` | Pantalla inicial del proyecto. |
| `activity_main.xml` | Pantalla principal con botones para cámara y galería. |
| `activity_galeria.xml` | Pantalla que contiene el `RecyclerView` de fotos. |
| `lista_item_foto.xml` | Diseño de cada item dentro de la galería. |
| `activity_foto.xml` | Pantalla de detalle, edición y eliminación de una foto. |

También se utilizan fondos y gradientes en:

| Recurso | Función |
|--------|---------|
| `gradiente1.xml` | Fondo visual animado o degradado. |
| `gradiente2.xml` | Fondo visual alternativo. |
| `gradiente_lista.xml` | Fondo para la sección de listado. |

---

## 🎞️ Animaciones

El proyecto utiliza animaciones XML y animaciones programáticas.

### Animación de presentación

En `Presentacion.java`, la imagen principal se anima con `ObjectAnimator`:

```java
ObjectAnimator moverX = ObjectAnimator.ofFloat(imagenYoda, "translationX", 0f, 10f, -10f, 0f);
ObjectAnimator moverY = ObjectAnimator.ofFloat(imagenYoda, "translationY", 0f, -10f, 10f, 0f);
```

Ambas animaciones se combinan con `AnimatorSet`:

```java
AnimatorSet animacion = new AnimatorSet();
animacion.playTogether(moverX, moverY);
animacion.start();
```

### Animación de fondo

En `MainActivity.java`, el fondo se anima usando `AnimationDrawable`:

```java
AnimationDrawable animationDrawable = (AnimationDrawable) constraintLayout.getBackground();
animationDrawable.setEnterFadeDuration(2000);
animationDrawable.setExitFadeDuration(4000);
animationDrawable.start();
```

---

## 📦 Descripción técnica por archivo

| Archivo | Función dentro del proyecto |
|--------|------------------------------|
| `Presentacion.java` | Pantalla inicial. Muestra la presentación del proyecto y una animación sobre la imagen principal. |
| `MainActivity.java` | Pantalla principal. Permite abrir la cámara, tomar una foto, guardar la ruta en SQLite y abrir la galería. |
| `GaleriaActivity.java` | Muestra las fotos registradas usando un `RecyclerView`. |
| `ListaFotosAdapter.java` | Adaptador personalizado que conecta la lista de objetos `Fotos` con los items visuales del `RecyclerView`. |
| `FotoActivity.java` | Pantalla de detalle de una foto. Permite ver, actualizar título, eliminar y regresar a la galería. |
| `DbHelper.java` | Crea y administra la base de datos SQLite `Galeria`. |
| `DbFotos.java` | Contiene las operaciones para insertar, consultar, actualizar y eliminar fotos. |
| `Fotos.java` | Modelo de datos que representa una foto guardada. |
| `AndroidManifest.xml` | Declara actividades, permisos, cámara y configuración de `FileProvider`. |
| `file_paths.xml` | Define las rutas que `FileProvider` puede compartir con otras apps. |
| `activity_main.xml` | Interfaz principal con botones de cámara y galería. |
| `activity_galeria.xml` | Interfaz para la lista de fotos. |
| `lista_item_foto.xml` | Diseño visual de cada elemento de la galería. |
| `activity_foto.xml` | Interfaz de detalle, edición y eliminación de foto. |
| `activity_presentacion.xml` | Interfaz de presentación inicial. |

---

## ▶️ Cómo ejecutar el proyecto

### Opción 1: Ejecutar desde Android Studio

1. Clona el repositorio:

```bash
git clone https://github.com/SalazarPaulo/CameraGalery.git
```

2. Abre **Android Studio**.

3. Selecciona la carpeta del proyecto:

```text
CameraGalery/
```

4. Espera a que Gradle sincronice las dependencias.

5. Conecta un dispositivo Android físico o inicia un emulador.

6. Ejecuta la aplicación desde el botón **Run**.

---

### Opción 2: Ejecutar desde terminal con Gradle Wrapper

En Windows:

```powershell
.\gradlew.bat assembleDebug
```

En Linux/macOS:

```bash
./gradlew assembleDebug
```

El APK de depuración se genera normalmente en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## ⚙️ Configuración técnica

El proyecto usa:

```text
compileSdk 34
minSdk 24
targetSdk 34
versionCode 1
versionName 1.0
```

Dependencias principales:

```gradle
implementation 'androidx.appcompat:appcompat:1.7.0'
implementation 'com.google.android.material:material:1.12.0'
implementation 'androidx.constraintlayout:constraintlayout:2.2.0'
testImplementation 'junit:junit:4.13.2'
androidTestImplementation 'androidx.test.ext:junit:1.2.1'
androidTestImplementation 'androidx.test.espresso:espresso-core:3.6.1'
```

---

## 🧠 Conceptos aplicados

Este proyecto aplica varios conceptos importantes de desarrollo móvil:

- Desarrollo Android con Java.
- Manejo del ciclo de vida de actividades.
- Navegación entre actividades mediante `Intent`.
- Captura de imágenes con cámara externa.
- Uso de `MediaStore.ACTION_IMAGE_CAPTURE`.
- Uso de `FileProvider`.
- Creación de archivos temporales `.jpg`.
- Almacenamiento local con SQLite.
- Creación de tablas con `SQLiteOpenHelper`.
- Operaciones CRUD.
- Uso de `RecyclerView`.
- Creación de adaptadores personalizados.
- Uso de `ViewHolder`.
- Carga de imágenes desde rutas locales.
- Decodificación de imágenes con `BitmapFactory`.
- Diseño de interfaces con XML.
- Uso de `ConstraintLayout`.
- Uso de animaciones con `ObjectAnimator`.
- Uso de `AnimationDrawable`.
- Manejo de recursos en `res/drawable`, `res/layout`, `res/values` y `res/xml`.

---

## 🚧 Mejoras futuras

Algunas mejoras que se pueden implementar son:

- Solicitar permisos de cámara y almacenamiento en tiempo de ejecución.
- Agregar permisos modernos para Android 13+.
- Agregar confirmación antes de eliminar una foto.
- Eliminar también el archivo físico cuando se elimina el registro de SQLite.
- Agregar búsqueda por título.
- Agregar ordenamiento por fecha.
- Agregar filtros por fecha.
- Agregar pantalla de vista completa.
- Permitir compartir imágenes.
- Permitir renombrar fotos desde un diálogo.
- Agregar validación de título vacío.
- Agregar contador total de fotos.
- Agregar modo oscuro.
- Agregar exportación de imágenes.
- Optimizar carga de imágenes grandes.
- Agregar miniaturas para mejorar rendimiento.
- Usar `ActivityResultLauncher` en lugar de `startActivityForResult`.
- Separar la lógica de datos en una capa Repository.

---

## 🔍 Posibles mejoras técnicas

Además de las mejoras funcionales, se pueden mejorar algunos aspectos internos del código:

- Evitar concatenar SQL directamente y usar métodos seguros.
- Cerrar correctamente objetos `SQLiteDatabase` y `Cursor` en todas las operaciones.
- Manejar excepciones con logs más detallados.
- Agregar validaciones cuando la cámara no esté disponible.
- Agregar validación cuando la foto no se pueda decodificar.
- Evitar cargar imágenes grandes directamente con `BitmapFactory.decodeFile()` sin escalado.
- Usar `inSampleSize` para reducir consumo de memoria.
- Migrar a Room en lugar de SQLite manual.
- Usar ViewBinding para evitar errores con `findViewById`.
- Evitar guardar directorios sensibles o dependientes del dispositivo.
- Revisar permisos obsoletos como `WRITE_EXTERNAL_STORAGE` en versiones modernas de Android.
- Eliminar archivos generados de `build/` del repositorio si fueron subidos.
- Añadir capturas adicionales de la pantalla principal y la galería.

---

## 👨‍💻 Autor

**Paulo Salazar**

- GitHub: [@SalazarPaulo](https://github.com/SalazarPaulo)
- Repositorio: [CameraGalery](https://github.com/SalazarPaulo/CameraGalery)

---

## 📄 Licencia

Este proyecto fue desarrollado con fines académicos y de aprendizaje.  
Si se desea reutilizar, distribuir o ampliar, se recomienda agregar una licencia formal al repositorio.

---

## 📌 Estado del proyecto

Proyecto académico en desarrollo, creado para practicar desarrollo Android con Java, uso de cámara, almacenamiento local con SQLite, manejo de imágenes, `RecyclerView`, navegación entre actividades y diseño de interfaces móviles con XML.
