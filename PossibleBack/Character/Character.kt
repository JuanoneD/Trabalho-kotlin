package Character

import abstract.*
import Class.*
import races.*
import constants.*
import interfaces.*

class Character(val startOption: StartOption, val race: RawRace, val characterClass: RawClass) : RawStatus(startOption) {
    
    var experience = 0;

    init {
        // Next Function in the future
    }
}