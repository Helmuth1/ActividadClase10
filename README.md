¿Qué carpetas crea Android Studio y para qué sirven?

Cuando se crea un proyecto en Android Studio, generan varias carpetas importantes:



  - app/:  Contiene todo el código fuente y recursos de la aplicación.

  - java/:  Código fuente en Kotlin o Java.

  - res/:  Recursos de la app (layouts, strings, drawables, colores, estilos, etc.).

  - manifests/: Contiene AndroidManifest.xml, donde se definen actividades, permisos y configuraciones básicas.



\- gradle/

  Archivos relacionados con el sistema de construcción \*Gradle\*. Contiene configuraciones y scripts.



\- .idea/

  Archivos de configuración del proyecto propios de Android Studio/IntelliJ.



\- build/

  Archivos generados automáticamente durante la compilación (no se editan manualmente).

¿Qué es Compose?

es un framework moderno de Android para crear interfaces gráficas con código declarativo.

En lugar de usar XML para definir vistas, se usan funciones anotadas con @Composable.

Ventajas:

\- Menos código y más legible.

\- Mayor flexibilidad y reutilización de componentes.

\- Fácil integración con arquitectura MVVM y LiveData/StateFlow.



¿Qué es el archivo build.gradle (Module) y cómo habilita Compose?

El archivo \*build.gradle (Module: app)\* define configuraciones específicas de la aplicación:

\- Dependencias (librerías que usa la app).

\- Configuración del SDK (mínimo, objetivo y compilación).

\- Plugins utilizados.



Para \*habilitar Compose\*, se agregan configuraciones en este archivo, por ejemplo:



```gradle

android {

\&nbsp;   buildFeatures {

\&nbsp;       compose true

\&nbsp;   }



\&nbsp;   composeOptions {

\&nbsp;       kotlinCompilerExtensionVersion '1.5.0'

\&nbsp;   }

}



dependencies {

\&nbsp;   implementation "androidx.compose.ui:ui:1.5.0"

\&nbsp;   implementation "androidx.compose.material3:material3:1.1.0"

\&nbsp;   implementation "androidx.compose.ui:ui-tooling-preview:1.5.0"

}





¿Qué es la arquitectura MVVM?

MVVM (Model-View-ViewModel) es un patrón de arquitectura muy usado en Android:

Model → Maneja la lógica de negocio y los datos (repositorios, APIs, base de datos).

View → La interfaz gráfica (pantallas que ve el usuario).

ViewModel → Actúa como intermediario, contiene la lógica de presentación y provee datos a la vista.



Beneficios:

-Separación de responsabilidades.

-Mejor organización del código.

-Facilita pruebas y mantenibilidad.





¿Qué es ViewModel?

ViewModel es una clase que sobrevive a los cambios de configuración (como rotaciones de pantalla).

Su función principal es almacenar y gestionar datos relacionados con la UI de manera eficiente.

Pertenece a androidx.lifecycle.ViewModel.

Se comunica con el Model para obtener datos.

Expone datos observables a la View mediante LiveData o StateFlow.



¿Que es LiveData?

LiveData es una clase observable que pertenece a androidx.lifecycle.

Características:

-Almacena datos que pueden ser observados por la UI.

-Se actualiza automáticamente cuando los datos cambian.

-Respeta el ciclo de vida de la aplicación (solo notifica a la vista cuando está activa).



¿Qué librerías se necesitan para trabajar con ViewModel y LiveData dentro de Compose?

Para usar ViewModel y LiveData en proyectos con Compose, se requieren estas dependencias en build.gradle (Module: app):

Estas librerías permiten observar datos desde un ViewModel dentro de funciones @Composable.


