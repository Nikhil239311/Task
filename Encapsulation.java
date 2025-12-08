package hi;

public class Encapsulation {
	private String title;
    private String author;
 
    public void setTitle(String title) {
        this.title = title;
    }
 
    public String getTitle() {
        return title;
    }
 
    public void setAuthor(String author) {
        this.author = author;
    }
 
    public String getAuthor() {
        return author;
    }
 
    void displayInfo() {
        System.out.println("Title of book: " + title);
        System.out.println("Author of book : " + author);
    }
 
    public static void main(String[] args) {
    	Encapsulation b = new Encapsulation();
        b.setTitle("Hitman");
        b.setAuthor("Rohit Sharma");
        b.displayInfo();
    }
}
