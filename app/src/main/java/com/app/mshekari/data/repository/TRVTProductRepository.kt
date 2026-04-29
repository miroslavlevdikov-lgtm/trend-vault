package com.app.mshekari.data.repository

data class Product(
    val id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val category: String,
    val specifications: List<Pair<String, String>>
)

class TRVTProductRepository {

    fun getProducts(): List<Product> = products

    fun getProductById(id: Int): Product? = products.find { it.id == id }

    fun getCategories(): List<String> = products.map { it.category }.distinct()

    fun getProductsByCategory(category: String): List<Product> {
        return if (category == "All") products else products.filter { it.category == category }
    }

    private val products =
        listOf(
            Product(
                1,
                "Frost-Free Refrigerator",
                "Modern refrigerator with multi-airflow system and frost-free tech.",
                899.99,
                "https://images.unsplash.com/photo-1571175443880-49e1d25b2bc5?auto=format&fit=crop&q=80&w=800",
                "Large Appliances",
                listOf("Capacity" to "500L", "Energy" to "A++")
            ),
            Product(
                2,
                "Front Load Washing Machine",
                "Eco-friendly washer with 15 programs and steam clean.",
                549.99,
                "https://images.unsplash.com/photo-1626806787461-102c1bfaaea1?auto=format&fit=crop&q=80&w=800",
                "Large Appliances",
                listOf("Capacity" to "8KG", "Spin Speed" to "1400 RPM")
            ),
            Product(
                3,
                "Built-in Dishwasher",
                "Quiet and efficient dishwasher with 14 place settings.",
                499.99,
                "https://scdn.comfy.ua/89fc351a-22e7-41ee-8321-f8a9356ca351/https://cdn.comfy.ua/media/catalog/product/2/8/28_32901697_12_05_o_xi_6b0s3fsb-m_1_.jpg/f_auto",
                "Large Appliances",
                listOf("Place Settings" to "14", "Noise Level" to "44dB")
            ), //
            Product(
                4,
                "Double Door Oven",
                "Electric double oven with true convection cooking.",
                749.99,
                "https://kitchen-sinks.com.ua/image/cache/catalog/Gunter/dyhovki/EOM%20975%20PR-600x600.jpg",
                "Large Appliances",
                listOf("Type" to "Electric", "Capacity" to "70L")
            ), //
            Product(
                5,
                "Chest Freezer",
                "Deep freeze storage for all your bulk items.",
                329.99,
                "https://scdn.comfy.ua/89fc351a-22e7-41ee-8321-f8a9356ca351/https://cdn.comfy.ua/media/catalog/product/0/1/01_gc-q257cbfv_front_lighton_food.jpg/f_auto",
                "Large Appliances",
                listOf("Capacity" to "200L", "Control" to "Manual")
            ), //

            Product(
                6,
                "Espresso Coffee Maker",
                "Enjoy barista-quality coffee at home.",
                199.99,
                "https://content1.rozetka.com.ua/goods/images/big/653282692.jpg",
                "Small Appliances",
                listOf("Pressure" to "15 Bar", "Water Tank" to "1.5L")
            ), //
            Product(
                7,
                "Digital Air Fryer",
                "Healthy frying with 8 preset programs.",
                129.99,
                "https://images.prom.ua/6905703874_frityurnitsa-s-goryachim.jpg",
                "Small Appliances",
                listOf("Capacity" to "5.5L", "Power" to "1700W")
            ), //
            Product(
                8,
                "Professional Blender",
                "High-speed blender for smoothies and soups.",
                149.99,
                "https://images.unsplash.com/photo-1570222094114-d054a817e56b?auto=format&fit=crop&q=80&w=800",
                "Small Appliances",
                listOf("Jar Size" to "2L", "Power" to "1200W")
            ),
            Product(
                9,
                "Electric Kettle",
                "1.7L stainless steel kettle with fast boil.",
                49.99,
                "https://pwa-api.eva.ua/img/512/512/resize/1/5/1591407_1_1770289332.jpg",
                "Small Appliances",
                listOf("Capacity" to "1.7L", "Power" to "2200W")
            ), //
            Product(
                10,
                "Pop-up Toaster",
                "4-slice toaster with browning control.",
                59.99,
                "https://files.foxtrot.com.ua/PhotoNew/img_0_97_916_0_1_6nhAtu.webp",
                "Small Appliances",
                listOf("Slices" to "4", "Features" to "Defrost, Reheat")
            ), //
            Product(
                11,
                "Stand Mixer",
                "Heavy-duty mixer with multiple attachments.",
                249.99,
                "https://scdn.comfy.ua/89fc351a-22e7-41ee-8321-f8a9356ca351/https://cdn.comfy.ua/media/catalog/product/p/s/pseekm210fe00009.jpg/f_auto",
                "Small Appliances",
                listOf("Bowl" to "5L", "Speeds" to "6")
            ), //
            Product(
                12,
                "Microwave Oven",
                "Compact microwave with grill function.",
                119.99,
                "https://images.unsplash.com/photo-1574269909862-7e1d70bb8078?auto=format&fit=crop&q=80&w=800",
                "Small Appliances",
                listOf("Capacity" to "20L", "Power" to "800W")
            ),
            Product(
                13,
                "Food Processor",
                "Versatile food prep station.",
                139.99,
                "https://scdn.comfy.ua/89fc351a-22e7-41ee-8321-f8a9356ca351/https://cdn.comfy.ua/media/catalog/product/t/b/tb401eu_03-900x900.jpg/f_auto",
                "Small Appliances",
                listOf("Bowl" to "3L", "Speeds" to "2 + Pulse")
            ), //

            Product(
                14,
                "Robot Vacuum Cleaner",
                "Smart navigation and app control.",
                299.99,
                "https://content2.rozetka.com.ua/goods/images/big/620625900.jpg",
                "Home Care",
                listOf("Runtime" to "120 min", "Suction" to "2500Pa")
            ), //
            Product(
                15,
                "Cordless Stick Vacuum",
                "Lightweight and powerful for quick cleanups.",
                189.99,
                "https://content1.rozetka.com.ua/goods/images/big/633848878.jpg",
                "Home Care",
                listOf("Runtime" to "45 min", "Weight" to "2.5kg")
            ), //
            Product(
                16,
                "Air Purifier",
                "HEPA filter captures 99.97% of allergens.",
                159.99,
                "https://images.prom.ua/7066389557_vozduhoochistitel-dreo-macro.jpg",
                "Home Care",
                listOf("Coverage" to "40 sqm", "Filter" to "True HEPA")
            ),
            Product(
                17,
                "Steam Iron",
                "Powerful steam burst for tough wrinkles.",
                39.99,
                "https://scdn.comfy.ua/89fc351a-22e7-41ee-8321-f8a9356ca351/https://cdn.comfy.ua/media/catalog/product/p/h/philips_dst5040-80.jpg/f_auto",
                "Home Care",
                listOf("Soleplate" to "Ceramic", "Power" to "2400W")
            ), //
            Product(
                18,
                "Humidifier",
                "Ultrasonic cool mist for better breathing.",
                45.99,
                "https://cooper-hunter-ukraine.com.ua/sites/default/files/styles/667x577s/public/product_images/5ea91ddad79a8b5d5425213df0a57790.png?itok=IpTpRBE8",
                "Home Care",
                listOf("Tank" to "4L", "Runtime" to "24h")
            ),
            Product(
                19,
                "Garment Steamer",
                "Vertical steaming for delicate fabrics.",
                89.99,
                "https://files.foxtrot.com.ua/PhotoNew/img_0_95_1614_0.webp",
                "Home Care",
                listOf("Ready In" to "45 sec", "Tank" to "1.5L")
            ),
            Product(
                20,
                "Electric Heater",
                "Ceramic space heater with thermostat.",
                69.99,
                "https://files.foxtrot.com.ua/PhotoNew/img_0_861_374_0_1_638023949335501084.webp",
                "Home Care",
                listOf("Power" to "2000W", "Oscillation" to "Yes")
            )
        )
}
