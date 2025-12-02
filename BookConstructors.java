public class BookConstructors{
public static void main(String[] args){
Book b1 = new Book();
Book b2 = new Book("Java","Author");
Book b3 = new Book("Java","Author", 500);
System.out.println(b2.title + " " + b3.price);
}
}
class Book{
String title, author; double price;
Book(){ title=""; author=""; price=0; }
Book(String t, String a){ title=t; author=a; }
Book(String t, String a, double p){ title=t; author=a; price=p; }
}