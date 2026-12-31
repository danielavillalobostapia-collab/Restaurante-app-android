package cl.restaurante.modelo

// Guarda el plato pedido en la mesa y su cantidad
class ItemMesa (
    val itemMenu: ItemMenu,
    val cantidad: Int
) {
// Calcula el subtotal multiplicando el precio unitario por la cantidad
    fun calcularSubtotal(): Int {
        val valorPlato = itemMenu.precio.toIntOrNull() ?: 0
        return valorPlato * cantidad
    }
}