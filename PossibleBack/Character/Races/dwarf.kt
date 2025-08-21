package races

import interfaces.*
import constants.*

class Dwarf : RawRace {
    override val moviment: Int = 6
    override val infravision: Int = 18
    override val alignment = Alignment.GOOD

    override val attributeMap: Map<String, String> = mapOf(
        "Miners" to "Description of Miners",
        "Vigor" to "Description of Vigor",
        "Big weapons" to "Description of Big weapons",
        "Enemy" to "Description of Enemy"
    )
}
