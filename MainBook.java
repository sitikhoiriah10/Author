/*
 * //Nama : SITI KHOIRIAH
 * //Nim  :2501081011
 * //tgl   :praktikum 20/04/2026
 */
package praktikum20042026;

/**
 *
 * @author HP
 */
public class MainBook {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Author Rin = new Author("Rinaldi Munir","rinaldi@gmail.com",'m');
        System.out.println(Rin);
        
        Book dummyBook = new Book("Algoritma dan pemrograman",Rin,98000, 99);
        System.out.println(dummyBook);
        
        dummyBook.setPrice(120000);
        dummyBook.setQty(88);
        System.out.println("name is: " + dummyBook.getName());
        System.out.println("price is: " + dummyBook.getPrice());
        System.out.println("qty is: " + dummyBook.getQty());
        System.out.println("author is: " + dummyBook.getAuthor());
        
        System.out.println("author's name is: " + dummyBook.getAuthor().getName());
        System.out.println("author's email is: "+ dummyBook.getAuthor().getEmail());
        System.out.println("author's gender is: "+ dummyBook.getAuthor().getGender());
        
        Book moreDummyBook= new Book("Java For More dummies",
                new Author("peter Lee", "peter@nowhere.com",'m'), 19.99, 8);
        System.out.println(moreDummyBook);
    }
   
    
}
