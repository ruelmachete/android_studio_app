object OrderManager {
    val dishes = mutableListOf<Dish>()

    fun getTotal(): Double {
        return dishes.sumOf { it.price * it.quantity }
    }
}
