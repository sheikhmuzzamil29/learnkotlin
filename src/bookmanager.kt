data class Book(val isbn: String,val title: String,val author: String,var isAvaible: Boolean=true)
class Library{
    private val books=mutableListOf<Book>()
    fun addbook(book: Book)
    {
        books.add(book)
        println("Added:${book.title}")
    }
    fun bookborrow(isbn: String): Boolean
    {

        val book=books.find { it.isbn==isbn && it.isAvaible }
        return if(book!=null)
        {
            book.isAvaible=false
            println("borrowed:${book.title}")

            true
        }else{
            println("book not avarible")
            false
        }
    }
    fun returnBook(isbn: String): Boolean{
        val book=books.find{ it.isbn==isbn&& !it.isAvaible }
        return if(book!=null){
            book.isAvaible=false
            println("Returned:${book.title}")
            true
        }else{
            println("book not found in borrow list")
            false
        }
    }
    fun listavariblebook(){
        val avarible=books.filter { it.isAvaible }
        println("avarible books")
        avarible.forEach { println("-${it.title} by ${it.author}") }
    }
}
fun main()
{

    val book1=Book("oop","intro to oop","ahmed",true)
    val book2=Book("python","intro to python","salik",true)
    val book3=Book("C++","intro to C++","bilal",true)
    val newbook=Book("Data structure","intro to data structure","umer",true)
    val l=Library()
    l.addbook(newbook)
    l.addbook(book1)
    l.addbook(book2)
    l.bookborrow("python")
    l.returnBook("C")
    l.listavariblebook()
    println("hello world")

}

