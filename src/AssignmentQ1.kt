fun getLettergrade(grade: List<Int>): String{
    var alpha =0
    for(gradenum in grade) {
            if (gradenum >= 90 && gradenum <= 100) {
                println("Grade:$gradenum : A Passed")
                alpha++
            }
            else if(gradenum>=80&&gradenum<=90)
            {
                println("Grade:$gradenum : B Passed")
            }
            else if(gradenum>=70&&gradenum<=80)
            {
                println("Grade:$gradenum : C Passed")
            }
            else if(gradenum>=60&&gradenum<=70)
            {
                println("Grade:$gradenum : D Passed")
            }
            else
            {
                println("Grade:$gradenum : F Failed")
            }
        }

    return alpha.toString()
}
fun calculateaverage(grades: List<Int>):Double{


   // println("Class Average:${grades.average()}")
    println("Highest grade:${grades.maxOrNull()}")
    println("Lowest grade:${grades.minOrNull()}")
    return grades.average().toDouble()


}
fun isPassed(grade: List<Int>)
{
    var pass=0
    var fail=0
    for(condition in grade)
    {
        if(condition>=60){
            pass++
        }
        else {
            fail++
        }
    }
    println("student pass:$pass")
    println("student fail:$fail")
}
fun countgradeabove(grade: List<Int>): Int{

    //val totalstd=grade.count()
   // println("Total student:$totalstd")
   // println("Max:${grade.maxOrNull()}")
   // println("Min:${grade.minOrNull()}")
    var a=0
    for (gradenum in grade)
    {

        if(gradenum>80)
        {
            a++
        }
    }
   return a
}