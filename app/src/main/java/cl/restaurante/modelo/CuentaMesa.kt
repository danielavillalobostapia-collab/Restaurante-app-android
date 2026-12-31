package cl.restaurante.modelo

//Guarda los platos pedidos en la mesa y calcula totales y propina
class CuentaMesa (val mesa: Int){
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean =true

    // Agrega un plato indicando el item del menu y la cantidad
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int){
        val nuevoItem = ItemMesa (itemMenu, cantidad)
        _items.add(nuevoItem)
    }

    //Agrega un item de mesa ya creado
    fun agregarItem(itemMesa:ItemMesa) {
        _items.add(itemMesa)
    }

    //Suma el subtotal de todos los platos sin propina
    fun calcularTotalSinPropina(): Int {
        var total = 0
        for (item in _items) {
            total = total + item.calcularSubtotal()
        }
        return total
    }

    // Si acepta propina calcula el 10% si no devuelve 0
    fun calcularPropina(): Int {
        if (aceptaPropina) {
            return calcularTotalSinPropina() /10
        } else {
            return 0
        }
    }

    //suma el total de la comida más la propina
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }

}

