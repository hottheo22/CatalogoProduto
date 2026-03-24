package com.example.productcatalog.model

object ProductRepository {

    fun getAllProducts(): List<Product> = listOf(
        // Electronics
        Product(1, "Smartphone Pro X", 2999.99,
            "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400",
            "Smartphone de última geração com câmera de 108MP", Category.ELECTRONICS),
        Product(2, "Notebook Ultrabook", 5499.90,
            "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400",
            "Notebook leve e potente para uso profissional", Category.ELECTRONICS),
        Product(3, "Fone Bluetooth", 399.90,
            "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400",
            "Fone sem fio com cancelamento de ruído ativo", Category.ELECTRONICS),
        Product(4, "Smart TV 55\"", 3199.00,
            "https://images.unsplash.com/photo-1593359677879-a4bb92f4834a?w=400",
            "Televisão 4K com sistema operacional integrado", Category.ELECTRONICS),
        Product(5, "Tablet Pro", 1899.90,
            "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400",
            "Tablet com tela AMOLED e caneta stylus", Category.ELECTRONICS),
        Product(6, "Câmera DSLR", 4299.00,
            "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=400",
            "Câmera profissional 24MP com lente intercambiável", Category.ELECTRONICS),

        // Clothing
        Product(7, "Jaqueta Jeans Premium", 289.90,
            "https://images.unsplash.com/photo-1551537482-f2075a1d41f2?w=400",
            "Jaqueta jeans estilo vintage com lavagem especial", Category.CLOTHING),
        Product(8, "Tênis Running Pro", 499.90,
            "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400",
            "Tênis de corrida com amortecimento avançado", Category.CLOTHING),
        Product(9, "Camiseta Básica", 89.90,
            "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400",
            "Camiseta 100% algodão em diversas cores", Category.CLOTHING),
        Product(10, "Calça Skinny", 199.90,
            "https://images.unsplash.com/photo-1541099649105-f69ad21f3246?w=400",
            "Calça jeans slim fit com elastano", Category.CLOTHING),
        Product(11, "Vestido Floral", 249.90,
            "https://images.unsplash.com/photo-1572804013309-59a88b7e92f1?w=400",
            "Vestido leve com estampa floral colorida", Category.CLOTHING),
        Product(12, "Moletom Oversized", 179.90,
            "https://images.unsplash.com/photo-1556821840-3a63f15732ce?w=400",
            "Moletom confortável estilo streetwear", Category.CLOTHING),

        // Books
        Product(13, "Clean Code", 89.90,
            "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=400",
            "O guia definitivo para escrever código limpo", Category.BOOKS),
        Product(14, "O Poder do Hábito", 49.90,
            "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400",
            "Como os hábitos funcionam e como mudá-los", Category.BOOKS),
        Product(15, "Sapiens", 59.90,
            "https://images.unsplash.com/photo-1589829085413-56de8ae18c73?w=400",
            "Uma breve história da humanidade", Category.BOOKS),
        Product(16, "Kotlin in Action", 129.90,
            "https://images.unsplash.com/photo-1532012197267-da84d127e765?w=400",
            "Programação Kotlin para desenvolvimento Android", Category.BOOKS),
        Product(17, "Design Thinking", 69.90,
            "https://images.unsplash.com/photo-1509266272358-7701da638078?w=400",
            "Inovação centrada no ser humano", Category.BOOKS),
        Product(18, "Inteligência Artificial", 79.90,
            "https://images.unsplash.com/photo-1677442135703-1787eea5ce01?w=400",
            "Uma introdução moderna ao aprendizado de máquina", Category.BOOKS)
    )

    fun getByCategory(category: Category): List<Product> =
        if (category == Category.ALL) getAllProducts()
        else getAllProducts().filter { it.category == category }
}
