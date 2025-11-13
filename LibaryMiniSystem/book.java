public class book {
String title  ;
String author ;
String isbn;
int avco ;
public book (String title ,String author ,String isbn ,int avco ){
this.title = title ;
this.author = author ;
this.isbn =isbn ;
this.avco =avco ;
} 
 public String getTitle() { return title; }
 public String getAuthor() { return author; }
 public String getISBN() { return isbn; }
 public int getAvailableCopies() { return avco; }
public void checkout(){
 if (avco>0){
avco -- ;
}
else {
System.out.println ("there is no book availibale ") ;
}
}
public void returnBook() {
avco++;

}

@Override
public String toString() {
return "Title: " + title + ", Author: " + author + 
", ISBN: " + isbn + ", Copies: " + avco;
}


}