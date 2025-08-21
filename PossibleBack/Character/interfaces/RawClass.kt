package interfaces

import constants.*

interface RawClass {
    
    val weapons: Weapons
    val armors: Armors
    val magic: MagicItens

    val tableoflevel: Map<Int, Array<String>>

    val classAbility: Map<String, String>
}