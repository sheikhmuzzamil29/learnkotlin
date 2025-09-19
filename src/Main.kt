//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //val studentgrade=listOf(85,92,78,65,88,92,35,72,45,90,83)

   val studentgrade=mutableListOf<Int>()
    println("enter list number")
    var a=readln().toInt()
    while (a!=0)
    {
        studentgrade.add(a)
        a=readln().toInt()
    }



    println("Student with Grade A: ${getLettergrade(studentgrade)}")
    println("Class Average:${calculateaverage(studentgrade)}")
    isPassed(grade = studentgrade)
    println("student with grade above 80: ${countgradeabove(studentgrade)}")
}