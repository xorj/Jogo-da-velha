import kotlin.random.Random

var board = arrayListOf<ArrayList<String>>()

fun main() {
    for (i in 0..2) {
        val row = arrayListOf<String>()
        for (j in 0..2) {
            row.add("")
        }
        board.add(row)
    }
    printBoard()

    var continueGame = true
    var player = true
    do {
       if(player){
           println("Please enter a position (e.g 1, 1): ")
           val input = readLine() ?: ""
           var x = 0
           var y = 0
           try {
               val positions = input.split(",")
               x = positions[0].trim().toInt()
               y = positions[1].trim().toInt()

               if (board[x - 1][y - 1] != "") {
                   println("Position is already taken. Try again!")
                   continue
               } else {
                   board[x - 1][y - 1] = "X"
               }
               val playerWon = checkWinner(player)
               if(playerWon) {
                   println("Congratulations, you won!\uD83C\uDF89\uD83E\uDD73")
                   continueGame = false
               }
               if(!playerWon && checkDraw()){
                   println("It's a tie...\uD83D\uDE12\uD83D\uDE12")
                   continueGame = false
               }
               printBoard()
               player = false
           } catch (e: Exception) {
               println("Invalid input, please try again!")
           }
       } else {
           machineMoves()
           printBoard()
           val playerWon = checkWinner(player)
           if(playerWon) {
               println("You lost!\uD83D\uDE1E\uD83D\uDE1E")
               continueGame = false
           }
           if(!playerWon && checkDraw()){
               println("It's a tie...\uD83D\uDE12\uD83D\uDE12")
               continueGame = false
           }
           player = true
       }
    } while (continueGame)
}

fun printBoard() {
    println("-------------")
    for (i in 0..2) {
        for (j in 0..2) {
            when (board[i][j]) {
                "X" -> print("| X ")
                "O" -> print("| O ")
                "" -> print("|   ")
            }
        }
        println("|")
        println("-------------")
    }
}

fun checkWinner(player: Boolean): Boolean{
    var won = false
    val checkSymbol = if(player) "X" else "O"
    for(i in 0..2){
        //Horizontal wins
        if(board[i][0] == checkSymbol && board[i][1] == checkSymbol && board[i][2] == checkSymbol){
            won = true
            break
        }
        //Vertical wins
        if(board[0][i] == checkSymbol && board[1][i] == checkSymbol && board[2][i] == checkSymbol){
            won = true
            break
        }
    }
    //Diagonal wins
    if(board[0][0] == checkSymbol && board[1][1] == checkSymbol && board[2][2] == checkSymbol){
        won = true
    }

    if(board[0][2] == checkSymbol && board[1][1] == checkSymbol && board[2][0] == checkSymbol){
        won = true
    }

    return won
}

fun checkDraw(): Boolean {
    var checkFull = true
    for(i in 0..2){
        for(j in 0..2){
            if(board[i][j] == ""){
                checkFull = false
                break
            }
        }
    }
    return checkFull
}

fun machineMoves(){
    var x = 0
    var y = 0
    while(board[x][y] != ""){
       x = Random.nextInt(0, 3)
       y = Random.nextInt(0, 3)
    }
    board[x][y] = "O"
}

