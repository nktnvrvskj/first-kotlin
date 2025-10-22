//class Character{
//
//    var name: String = "Безымянный"
//    var health: Int = 100
//    val maxHealth: Int = 100
//    var attack: Int = 15
//    var isAlive: Boolean = true
//    var mana: Int = 25
//    val maxMana: Int = 25
//    val attackFireball: Int = 25
//    val manaFireball: Int = 5
//    var shield: Boolean = false
//
//    fun takeDamage(damage: Int){
//
//        if (shield){
//            health -= damage/2
//            println("$name take ${damage/2} damage! HP: $health")
//            shield = false
//        }else{
//            health -= damage
//            println("$name take $damage damage! HP: $health")
//        }
//
//
//
//        if (this.health<= 0){
//            isAlive = false
//            println("$name lose the game!")
//        }
//    }
//    fun heal(amount: Int){
//        if (isAlive){
//            health = minOf(health + amount,maxHealth)
//            println("$name regenerate $amount HP. Actual HP: $health / $maxHealth")
//        }else{
//            println("$name already die, and cant de healing")
//        }
//    }
//
//    fun attack(target: Character){
//        if (!isAlive){
//            println("$name you ded, and cant attack anymore")
//            return
//        }else{
//            val damage = calculateDemege(attack)
//            println("$name attack ${target.name}")
//            target.takeDamage(damage)
//        }
//    }
//    fun fireBall(target: Character){
//        if (!isAlive){
//            println("$name you ded, and cant attack anymore")
//            return
//        }else{
//            if (mana>= 5){
//                val damage = calculateDemege(attackFireball)
//                mana -= manaFireball
//                println("$name uses fireBall ${target.name}")
//                target.takeDamage(damage)
//                return
//            }else{
//                println("not enough mana")
//            }
//        }
//    }
//}
//
//class Item(val id: String, val name: String, val description: String, var cost: Int){
//    fun effect(player: Character){
//        if (id == "heal_potion"){
//            player.heal(25)
//            println("${player.name} healed 25 HP.")
//        }else if (id == "mana_potion"){
//            player.mana = minOf(player.mana + 10, player.maxMana)
//            println("${player.name} recovered 10 mana.")
//        }
//    }
//    fun shield(player: Character){
//        if(!player.shield) {
//            player.shield = true
//            println("${player.name} take up the shield.")
//        }else{
//            println("уже есть щит")
//        }
//    }
//}
//
//fun main(){
//    println("=== CREATE GAME CHARACTERS FROM CLASSES ===")
//
//    val player = Character()
//    val monster = Character()
//
//    player.name = "Oleg"
//    player.health = 100
//    player.attack = 18
//
//
//    monster.name = "Tun Tun Tun Sahur"
//    monster.health = 60
//    monster.attack = 12
//
//    println(">>> FIGHT! <<<")
//    player.attack(monster)
//
//    monster.attack(player)
//
//    println("\n--- Round status: ---")
//    println("Player ${player.name}: HP: ${player.health} / ${player.maxHealth}, Alive ${player.isAlive}, MP: ${player.mana} / ${player.maxMana}")
//    println("Monster ${monster.name}: HP: ${monster.health} / ${monster.maxHealth}, Alive ${monster.isAlive}, MP: ${monster.mana} / ${monster.maxMana} ")
//
//    println("\n--- Player hind heal potion ---")
//
//    player.fireBall(monster)
//
//    monster.fireBall(player)
//
//    println("\n--- Round status: ---")
//    println("Player ${player.name}: HP: ${player.health} / ${player.maxHealth}, Alive ${player.isAlive}, MP: ${player.mana} / ${player.maxMana}")
//    println("Monster ${monster.name}: HP: ${monster.health} / ${monster.maxHealth}, Alive ${monster.isAlive}, MP: ${monster.mana} / ${monster.maxMana} ")
//
//
//    val healPotion = Item("heal_potion", "heal potion", "Healing you by 25 HP", 50)
//    val manaPotion = Item("mana_potion", "Mana potion", "recover 10 mana", 25)
//    val shield = Item("shield", "shield", "Defend demesne", 60)
//
//    shield.shield(player)
//
//    player.fireBall(monster)
//
//    monster.attack(player)
//
//
//}