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
                "Convertible Smart Fridge",
                "Flex-zone cooling with dual compressors and voice control.",
                949.99,
                "https://images.unsplash.com/photo-1571175443880-49e1d25b2bc5?auto=format&fit=crop&q=80&w=800",
                "Smart Living",
                listOf("Capacity" to "560L", "Energy" to "A+++")
            ),
            Product(
                2,
                "EcoWave Twin Drum Washer",
                "Dual-drum design washes two loads simultaneously.",
                699.99,
                "https://images.unsplash.com/photo-1626806787461-102c1bfaaea1?auto=format&fit=crop&q=80&w=800",
                "Smart Living",
                listOf("Capacity" to "10KG", "Spin Speed" to "1600 RPM")
            ),
            Product(
                3,
                "SilentWave Dishwasher",
                "Whisper-quiet at 38dB with auto-open drying.",
                579.99,
                "https://images.unsplash.com/photo-1556909211-36987daf7b4d?auto=format&fit=crop&q=80&w=800",
                "Smart Living",
                listOf("Place Settings" to "16", "Noise Level" to "38dB")
            ),
            Product(
                4,
                "Combi Steam Oven Pro",
                "Convection, steam, and grill in one premium unit.",
                899.99,
                "https://images.unsplash.com/photo-1556909212-d5b604d0c90d?auto=format&fit=crop&q=80&w=800",
                "Smart Living",
                listOf("Cooking Modes" to "12", "Capacity" to "80L")
            ),

            Product(
                5,
                "Barista Espresso Station",
                "Dual boiler, PID temperature control, café-grade extraction.",
                289.99,
                "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?auto=format&fit=crop&q=80&w=800",
                "Kitchen Pro",
                listOf("Pressure" to "15 Bar", "Boiler" to "Dual")
            ),
            Product(
                6,
                "Precision Air Fryer XL",
                "12 smart programs with a rapid heat circulation system.",
                169.99,
                "https://images.unsplash.com/photo-1585771724684-38269d6639fd?auto=format&fit=crop&q=80&w=800",
                "Kitchen Pro",
                listOf("Capacity" to "7L", "Programs" to "12")
            ),
            Product(
                7,
                "TurboBlend Pro 1500",
                "Ultra-high torque motor for silky smoothies and soups.",
                189.99,
                "https://images.unsplash.com/photo-1570222094114-d054a817e56b?auto=format&fit=crop&q=80&w=800",
                "Kitchen Pro",
                listOf("Jar" to "2.2L", "Power" to "1500W")
            ),
            Product(
                8,
                "Artisan Bread Maker",
                "17 programs for sourdough, brioche, and gluten-free loaves.",
                134.99,
                "https://images.unsplash.com/photo-1509440159596-0249088772ff?auto=format&fit=crop&q=80&w=800",
                "Kitchen Pro",
                listOf("Programs" to "17", "Loaf Size" to "Up to 1.5KG")
            ),
            Product(
                9,
                "FlexZone Induction Hub",
                "Bridgeable zones, booster mode, and child lock.",
                219.99,
                "https://images.unsplash.com/photo-1556909114-f6e7ad7d3136?auto=format&fit=crop&q=80&w=800",
                "Kitchen Pro",
                listOf("Zones" to "4 + Bridge", "Power" to "7400W")
            ),

            Product(
                10,
                "LaserNav Robot Cleaner",
                "LiDAR mapping, auto-empty base, and mop combo.",
                419.99,
                "https://images.unsplash.com/photo-1518364538800-6bae3c2ea0f2?auto=format&fit=crop&q=80&w=800",
                "Home Wellness",
                listOf("Runtime" to "150 min", "Suction" to "4000Pa")
            ),
            Product(
                11,
                "PureAir 360 Purifier",
                "Triple filtration: pre-filter, H13 HEPA, and activated carbon.",
                219.99,
                "https://images.unsplash.com/photo-1558002038-1055907df827?auto=format&fit=crop&q=80&w=800",
                "Home Wellness",
                listOf("Coverage" to "55 sqm", "Filter" to "H13 HEPA")
            ),
            Product(
                12,
                "SteamFlex Mop System",
                "Continuous steam sanitizes floors without chemicals.",
                149.99,
                "https://images.unsplash.com/photo-1581578731548-c64695cc6952?auto=format&fit=crop&q=80&w=800",
                "Home Wellness",
                listOf("Steam Temp" to "160°C", "Tank" to "0.5L")
            ),
            Product(
                13,
                "CloudMist Humidifier",
                "Ultrasonic cool-mist with essential oil diffuser mode.",
                79.99,
                "https://images.unsplash.com/photo-1544161513-0179fe746fd5?auto=format&fit=crop&q=80&w=800",
                "Home Wellness",
                listOf("Tank" to "5L", "Runtime" to "30h")
            ),

            Product(
                14,
                "EcoSense Thermostat",
                "Learns your routine and cuts energy bills by up to 23%.",
                199.99,
                "https://images.unsplash.com/photo-1585771724684-38269d6639fd?auto=format&fit=crop&q=80&w=800",
                "Connected Home",
                listOf("Display" to "AMOLED 3.5\"", "Protocol" to "Wi-Fi + Zigbee")
            ),
            Product(
                15,
                "GuardView Doorbell Cam",
                "4K HDR, night vision, two-way audio, local storage.",
                164.99,
                "https://images.unsplash.com/photo-1557853197-aefb550b6fdc?auto=format&fit=crop&q=80&w=800",
                "Connected Home",
                listOf("Resolution" to "4K HDR", "Storage" to "Local + Cloud")
            ),
            Product(
                16,
                "LumiHub Smart Light Bridge",
                "Controls up to 50 smart bulbs across multiple rooms.",
                109.99,
                "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?auto=format&fit=crop&q=80&w=800",
                "Connected Home",
                listOf("Bulb Limit" to "50", "Protocol" to "Zigbee 3.0")
            ),
            Product(
                17,
                "OmniGuard 4K Camera",
                "360° pan-tilt, AI motion zones, weatherproof IP67.",
                239.99,
                "https://images.unsplash.com/photo-1557853197-aefb550b6fdc?auto=format&fit=crop&q=80&w=800",
                "Connected Home",
                listOf("Resolution" to "4K", "Rating" to "IP67")
            )
        )
}
