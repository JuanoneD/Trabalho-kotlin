package abstract
import kotlin.random.Random
import constants.*

abstract class RawStatus (val option: StartOption) {
    open var strength: Int = 0
    open var dexterity: Int = 0
    open var constitution: Int = 0
    open var intelligence: Int = 0
    open var wisdom: Int = 0
    open var charisma: Int = 0

    private fun starClassic(){
        for(i in 1..6) {
            val rolls = List(3) { Random.nextInt(1, 7) }
            println("Rolls for attribute $i: $rolls")
            val status = rolls.sum()

            when (i) {
                1 -> { 
                    strength = status
                    println("Strength attribute set to $strength") 
                }
                2 -> { 
                    dexterity = status
                    println("Dexterity attribute set to $dexterity")
                }
                3 -> { 
                    constitution = status
                    println("Constitution attribute set to $constitution")
                }
                4 -> { 
                    intelligence = status
                    println("Intelligence attribute set to $intelligence")
                }
                5 -> { 
                    wisdom = status
                    println("Wisdom attribute set to $wisdom")
                }
                6 -> { 
                    charisma = status
                    println("Charisma attribute set to $charisma")
                }
                else -> throw IllegalArgumentException("Invalid attribute index: $i")
            }
        }
    }

    private fun starAdventurerOrHeroic(option: StartOption) {
        val attributeMap = mutableMapOf<String, Int>()
        attributeMap["strength"] = STARTVALUE
        attributeMap["dexterity"] = STARTVALUE
        attributeMap["constitution"] = STARTVALUE
        attributeMap["intelligence"] = STARTVALUE
        attributeMap["wisdom"] = STARTVALUE
        attributeMap["charisma"] = STARTVALUE
        var status: Int = 0

        for(i in 1..6) {
            if(option == StartOption.ADVENTURER) {
                val rolls = List(3) { Random.nextInt(1, 7) }
                println("Rolls for attribute $i: $rolls")
                status = rolls.sum()
            } else {
                val rolls = List(4) { Random.nextInt(1, 7) }
                println("Rolls for attribute $i: $rolls")
                println("Highest 3 rolls: ${rolls.sortedDescending().take(3)}")
                status = rolls.sortedDescending().take(3).sum()
            }
            
            println("Total Value is $status type name with atribute you want to set: ")
            for ((key, value) in attributeMap) {
                if (value == STARTVALUE) {
                    print("$key ")
                }
            }
            while(true)
            {
                val attributeName = readLine() ?: throw IllegalArgumentException("Attribute name cannot be null")
                when (attributeName.lowercase()) {
                    "strength" -> {
                        if( strength != STARTVALUE) {
                            println("Strength attribute already set to $strength. Please choose another attribute.")
                            continue
                        }
                        strength = status
                        println("Strength attribute set to $strength")
                        break
                    }
                    "dexterity" -> {
                        if( dexterity != STARTVALUE) {
                            println("Dexterity attribute already set to $dexterity. Please choose another attribute.")
                            continue
                        }
                        dexterity = status
                        println("Dexterity attribute set to $dexterity")
                        break
                    }
                    "constitution" -> {
                        if( constitution != STARTVALUE) {
                            println("Constitution attribute already set to $constitution. Please choose another attribute.")
                            continue
                        }
                        constitution = status
                        println("Constitution attribute set to $constitution")
                        break
                    }
                    "intelligence" -> {
                        if( intelligence != STARTVALUE) {
                            println("Intelligence attribute already set to $intelligence. Please choose another attribute.")
                            continue
                        }
                        intelligence = status
                        println("Intelligence attribute set to $intelligence")
                        break
                    }
                    "wisdom" -> {
                        if( wisdom != STARTVALUE) {
                            println("Wisdom attribute already set to $wisdom. Please choose another attribute.")
                            continue
                        }
                        wisdom = status
                        println("Wisdom attribute set to $wisdom")
                        break
                    }
                    "charisma" -> {
                        if( charisma != STARTVALUE) {
                            println("Charisma attribute already set to $charisma. Please choose another attribute.")
                            continue
                        }
                        charisma = status
                        println("Charisma attribute set to $charisma")
                        break
                    }
                    else -> throw IllegalArgumentException("Invalid attribute name: $attributeName")
                }
            }
        }   
    }

    init {
        if(option == StartOption.CLASSIC) {
            starClassic()
        } else if (option == StartOption.ADVENTURER || option == StartOption.HEROIC) {
            starAdventurerOrHeroic(option)
        } else {
            throw IllegalArgumentException("Unknown attribute start option: $option")
        }
    }
}
