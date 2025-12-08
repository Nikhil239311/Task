package hi;

public class Book {

	String title;
	String author;

	Book(String title, String author) {
		this.title = title;
		this.author = author;
	}

	void displayInfo() {
		System.out.println("Title of book : " + title);
		System.out.println("Author of book : " + author);
	}

	public static void main(String[] args) {
		Book b1 = new Book("Hitman", "Rohit Sharma");
		b1.displayInfo();
	}
}
