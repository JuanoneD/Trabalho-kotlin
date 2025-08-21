package races

import interfaces.*
import constants.*

class Halfling : RawRace {
    override val moviment: Int = 6
    override val infravision: Int = 0
    override val alignment = Alignment.NEUTRAL

    override val attributeMap: Map<String, String> = mapOf(
        "Stealthy" to "Description of Stealthy",
        "Unfearing" to "Description of Unfearing",
        "Sharpshooter" to "Description of Sharpshooter",
        "Little" to "Description of Little",
        "Restrictions" to "Description of Restrictions"
    )
}
