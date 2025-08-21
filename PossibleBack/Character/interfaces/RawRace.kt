package interfaces
import constants.*

interface RawRace {
    val moviment: Int
    val infravision: Int
    val alignment: Alignment

    val attributeMap: Map<String, String>
}