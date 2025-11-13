import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class tp2{
public static void main (String args []){
   Scanner scanf = new Scanner (System.in);
   Library lib = new Library() ;
   List<String> isbn1 = new ArrayList<>();
   List<String> func = new ArrayList<>();
   func.add("1/removebook") ;
   func.add("2/checkoutbook") ;
   func.add("3/returnbook") ;


   System.out.println ("you have the right to chose how many book you need to insert ::");
   int numofbo = scanf.nextInt();
   for (int i=1 ; i<= numofbo ;i++ ){
  System.out.println("\n--- Book " + i + " ---");

    System.out.print("Enter title: ");
    String title = scanf.nextLine();

    System.out.print("Enter author: ");
    String author = scanf.nextLine();

    System.out.print("Enter ISBN: ");
    String isbn = scanf.nextLine();
    isbn1.add(isbn) ;
    System.out.print("Enter available copies: ");
    int copies = scanf.nextInt();
    scanf.nextLine(); // clear newline

   
    book b = new book(title, author, isbn, copies);
    lib.addBook(b);
    System.out.println("Book " + i + " added!");

   lib.displayBooks();


}
   System.out.println ("please select the isbn and the functions that you want to do  ::"+isbn1+"the functions ::"+func);
   System.out.println("enter the isbn num ::");
   String ui = scanf.nextLine();
    System.out.println("enter the function num ::");
   int funum =scanf.nextInt();
if(funum == 1){
lib.removeBook(ui);
}
if (funum == 2 ){
lib.checkoutBook(ui);
}
if (funum == 3 ){
lib.returnBook(ui);
}

lib.displayBooks();


 }

}