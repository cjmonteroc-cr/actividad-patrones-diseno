package patterns.creational

interface Producto {
    fun descripcion(): String
}

abstract class Taller {
    fun prepararPedido(): String {
        val producto = crearProducto()
        return "Pedido preparado para ${producto.descripcion()}"
    }

    protected abstract fun crearProducto(): Producto
}

class ProductoLocal : Producto {
    override fun descripcion(): String {
        return "producto local"
    }
}

class TallerLocal : Taller() {
    override fun crearProducto(): Producto {
        return ProductoLocal()
    }
}

class FactoryMethodDemo {
    fun ejecutar(): String {
        val taller: Taller = TallerLocal()
        return taller.prepararPedido()
    }
}

fun main() {
    val demo = FactoryMethodDemo()
    println(demo.ejecutar())
}
