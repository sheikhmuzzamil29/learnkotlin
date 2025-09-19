fun main()
{

//    val b=BankAccount("124")
//    val b2=BankAccount("124")
//    println(b)


    //b.toString()
    val user1=User(1,"ali",true)
    val user2=User(1,"ali",true)
    val user3=User(2,"ali",true)
    val(id,std,status)=user1
    println("$id $std $status")
    println(user1==user2)
}
data class User(val id:Int,val name: String,val isAvtive: Boolean)
//class BankAccount(private val accountNUMBER: String) {
//    private var balance: Double = 0.0
//    protected val accountType = "savings"
//    internal val bankCode = "Abc123"
//    public val holdername = "john"
//    private fun validateTransaction(amount: Double): Boolean {
//        return amount > 0 && amount <= balance
//    }
//
//    fun withdraw(amount: Double) {
//        if (validateTransaction(amount)) {
//            balance -= amount
//        }
//    }
//
//    override fun toString(): String {
//        return "Account(Balance:$balance,account number:$accountNUMBER)"
//    }
//
//
//
//
//
//
//
//}
