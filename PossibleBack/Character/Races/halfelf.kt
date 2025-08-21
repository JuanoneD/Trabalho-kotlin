package races

import interfaces.*
import constants.*

class HalfElf : RawRace {
    override val moviment: Int = 9
    override val infravision: Int = 9
    override val alignment = Alignment.NEUTRAL

    override val attributeMap: Map<String, String> = mapOf(
        "Learning" to "Description of Learning",
        "Graceful and vigorous" to "Description of Graceful and vigorous",
        "Extra language" to "Description of extra language",
        "Immunities" to "Description of Immunities"
    )
}
