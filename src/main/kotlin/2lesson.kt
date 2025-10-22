//import kotlin.collections.minusAssign
//import kotlin.compareTo
//import kotlin.div
//import kotlin.random.Random
//import kotlin.times
//
//fun calculateDemege(bacseAttak: Int): Int{
//    val variation = Random.nextInt(80,121)
//    return (bacseAttak * variation)/100
//}
//
//fun performAttack(attackerName: String, attackerAttack: Int,defenderName: String, defenderHandle: Int): Int{
//    println("Move: $attackerName")
//    val damage = calculateDemege(attackerAttack)
//    var newHealth = defenderHandle - damage
//
//    println("$attackerName attack $defenderName with $damage demage")
//
//    println("$defenderName HP: $newHealth")
//
//    return newHealth
//}
//
//fun startBatle(){
//
//    val playerName: String = "Oleg"
//    var playerHealth: Int = 100
//    val playerAttack: Int = 18
//
//    val monsterName = "тунтунтун Сахур"
//    var monsterHealth: Int = 60
//    val monsterAttack: Int = 12
//
//    println("Player: $playerName (HP: $playerHealth, ATK: $playerAttack)")
//    println("monster: $monsterName (HP: $monsterHealth, ATK: $monsterAttack)")
//    println("\n>>> FIGHT! <<<")
//
//
//    var round = 1
//
//
//    while (playerHealth > 0 && monsterHealth > 0){
//        println("\n--- Round: $round ---")
//
//
//        monsterHealth = performAttack(playerName, playerAttack, monsterName, monsterHealth)
//
//
//
//        if (monsterHealth <=0) break
//
//        playerHealth = performAttack(monsterName, monsterAttack, playerName, playerHealth)
//
//        round++
//    }
//    println("\n=== Fight is over ===")
//
//    if (playerHealth > 0){
//        println("You Win! $playerName beat $monsterName")
//    }else{
//        println("You Lose! $monsterName beat $playerName")
//    }
//
//}
//
//fun main(){
//    println("=== Бой ДО ПОСЛКДНЕЙ КРОВИ ===")
//    startBatle()
//    println("=== GAME IS OVER ===")
//}
