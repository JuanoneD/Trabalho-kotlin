package races

import interfaces.*
import constants.*

class Human : RawRace {
    override val moviment: Int = 9
    override val infravision: Int = 0
    override val alignment = Alignment.ANYTHING

    override val attributeMap: Map<String, String> = mapOf(
        "Learning" to "Description of Learning",
        "Adaptability" to "Description of Adaptability",
    )
}