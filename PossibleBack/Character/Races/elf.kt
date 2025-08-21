package races
import interfaces.*
import constants.*

class Elf : RawRace {
    override val moviment: Int = 9
    override val infravision: Int = 18
    override val alignment = Alignment.NEUTRAL

    override val attributeMap: Map<String, String> = mapOf(
        "Natural Perception" to "Description of Natural Perception",
        "Graceful" to "Description of Graceful",
        "Racial training" to "Description of Racial training",
        "Immunities" to "Description of Immunities"
    )
}