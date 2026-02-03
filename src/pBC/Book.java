package pBC;

public class Book {
	String name; //책이름
	int isbn; //도서번호
	String author; //저자
	String publisher; //발행자
	String year; //발행년도
	
	
	public Book() {
		// TODO Auto-generated constructor stub
	}

	

	public Book(String name, int iSBN, String author, String publisher, String year) {
		super();
		this.name = name;
		isbn = iSBN;
		this.author = author;
		this.publisher = publisher;
		this.year = year;
	}
	
	public Book(String name, String author, String publisher, String year) {
		super();
		this.name = name;
		this.author = author;
		this.publisher = publisher;
		this.year = year;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public int getISBN() {
		return isbn;
	}

	public void setISBN(int iSBN) {
		isbn = iSBN;
	}

	@Override
	public String toString() {
		return "Book [name=" + name + ", author=" + author + ", publisher=" + publisher + ", year=" + year + ", ISBN="
				+ isbn + "]";
	}
	
	
	
	
	
}
