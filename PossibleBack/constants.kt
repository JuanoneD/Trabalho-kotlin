package constants

const val STARTVALUE = 0

//dices
val ONEDTEN = "1d10"
val ONEDEIGTH = "1d8"
val ONEDFOUR = "1d4"

enum class StartOption {
    CLASSIC,
    ADVENTURER,
    HEROIC
}

enum class Alignment {
    GOOD,
    NEUTRAL,
    EVIL,
    ANYTHING
}

enum class Weapons {
    ANYTHING,
    IMPACT,
    LITTLE
}

enum class Armors {
    ANYTHING,
    NONE
}

enum class MagicItens {
    ANYTHING,
    NONE,
}