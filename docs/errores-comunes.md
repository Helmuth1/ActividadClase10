*Problema 1
El color del nombre no cambia al presionar el botón

*Causa
Se inicializaba _nameColor con colors.first() y nunca se cambiaba correctamente.

*Solucion
Seleccionar un color aleatorio cada vez usando Random y actualizar LiveData:
fun changeProduct() {
    _product.value = productos.random()
    _nameColor.value = colors.random()
}
--------------------------------------------------

*Problema 2
Al intentar crear un paquete ui o screens, Android Studio dice que ya existe, pero no aparece en el explorador de proyecto.

*Causa
El paquete existe en el sistema de archivos, pero Android Studio no lo refrescó.

*Solucion
Hacer refresh/rebuild del proyecto (File → Sync Project with Gradle Files).
Verificar la estructura real de carpetas en src/main/java/

---------------------------------------------------
*Problema 3
Android Studio no reconoce clases como LiveData, ViewModel o observeAsState

*Causa
-No se agregó correctamente la dependencia en app/build.gradle.
-Se agregó mal el implementation

*Solucion
-Asegurarse de escribir las dependencias correctamente con comillas
-Verificar los imports en tu código