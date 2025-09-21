package vm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import model.Product

data class Product(val name: String, val price: Float)

class ProductViewModel : ViewModel() {
    // TODO(Equipo): Inicializar el estado con un producto por defecto (por ejemplo, Audífonos, 21.99F).
    private val _product = MutableLiveData(Product("Audífonos", 21.99F))
    val product: LiveData<Product> get() = _product
    // Colores para el nombre: usen Int ARGB (0xFFAABBCC.toInt()).
    private val colors = listOf(

        0xFF03DAC5.toInt(), // Teal
        0xFFBB86FC.toInt(), // Purple
        0xFF6200EE.toInt(), // Dark Purple
        0xFFFF0000.toInt()
    )

    private val _nameColor = MutableLiveData(colors.first())
    val nameColor: LiveData<Int> get() = _nameColor


    // TODO(Equipo): Implementar la lógica para cambiar el producto y color.
    fun changeProduct() {
        val productList = listOf(
            Product("Teclado Mecánico", 899.99F),
            Product("Ratón Inalámbrico", 35.50F),
            Product("Monitor 240hz", 4500.00F),
            Product("Auriculares Gaming", 75.25F),
            Product("Mouse Pad", 12.99F)
        )

        _product.value = productList.random()

        // Asignar al atributo _nameColor un color aleatorio.
        _nameColor.value = colors.random()
    }
}