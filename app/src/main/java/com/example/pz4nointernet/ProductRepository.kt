package com.example.pz4nointernet

/** Общий список товаров, доступный всем Activity во время работы приложения. */
object ProductRepository {
    val products: MutableList<Product> = mutableListOf()
    private var initialized = false

    fun initialize() {
        if (initialized) return
        initialized = true

        products.addAll(
            listOf(
                Product(1, "Наушники", "Беспроводные наушники для музыки и звонков.", 2500.0, R.drawable.product_headphones),
                Product(2, "Клавиатура", "Компактная клавиатура для компьютера.", 1800.0, R.drawable.product_keyboard),
                Product(3, "Ноутбук", "Ноутбук для учёбы и повседневных задач.", 65000.0, R.drawable.product_laptop),
                Product(4, "Монитор", "Монитор с качественным изображением.", 12500.0, R.drawable.product_monitor),
                Product(5, "Мышь", "Компьютерная мышь с удобной формой.", 900.0, R.drawable.product_mouse),
                Product(6, "Телефон", "Современный смартфон.", 32000.0, R.drawable.product_phone),
                Product(7, "Колонка", "Портативная колонка для прослушивания музыки.", 3500.0, R.drawable.product_speaker),
                Product(8, "Планшет", "Планшет для чтения, учёбы и просмотра видео.", 21000.0, R.drawable.product_tablet)
            )
        )
    }
}
