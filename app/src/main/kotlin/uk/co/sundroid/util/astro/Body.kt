package uk.co.sundroid.util.astro

private fun argb(alpha: Int, red: Int, green: Int, blue: Int): Int {
    return ((alpha and 0xff) shl 24) or
            ((red and 0xff) shl 16) or
            ((green and 0xff) shl 8) or
            (blue and 0xff)
}

enum class Body constructor(val displayName: String, val darkColor: Int) {

    SUN("Sun", argb(255, 255, 204, 0)),
    MOON("Moon", argb(255, 255, 255, 255)),
    MERCURY("Mercury", argb(255, 220, 151, 110)),
    VENUS("Venus", argb(255, 255, 181, 85)),
    MARS("Mars", argb(255, 229, 144, 128)),
    JUPITER("Jupiter", argb(255, 244, 211, 172)),
    SATURN("Saturn", argb(255, 249, 210, 147)),
    URANUS("Uranus", argb(255, 98, 221, 222)),
    NEPTUNE("Neptune", argb(255, 98, 171, 222));

    companion object {
        val PLANETS = arrayOf(MERCURY, VENUS, MARS, JUPITER, SATURN, URANUS, NEPTUNE)
    }

}
