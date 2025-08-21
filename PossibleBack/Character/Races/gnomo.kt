package races

import interfaces.*
import constants.*

class Gnome : RawRace {
    override val moviment: Int = 6
    override val infravision: Int = 18
    override val alignment = Alignment.NEUTRAL

    override val attributeMap: Map<String, String> = mapOf(
        "Appraiser" to "Description of appraiser",
        "Tinker" to "Description of Tinker",
        "Sagacious and Vigorous" to "Description of Sagacious and Vigorous",
        "Restrictions" to "Description of Restrictions"
    )
}
