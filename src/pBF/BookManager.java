package pBF;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;



	

public class BookManager  {
	private List<Book> bk = new ArrayList<Book>();
	
	
	
	public BookManager() {
	
		try {
			load("book.txt");
		} catch (IOException e) {
		
			e.printStackTrace();
		}
	}
	
	
	
	//insert
	
	public boolean insert(String name, String author,String publisher, String year, int isbn ) {
		if (name == null || name.isEmpty()) return false;
		bk.add(new Book(name, isbn, author, publisher, year));
		return true;
	}
	
	
	
	
	//select
	
	public void select() {
		for(Book b:bk) {
			if(b.getISBN()!=0) {
				System.out.println(b);
			}
		}
	}
	
	public void selectByIsbn(int isbn) {
		int i=0;
		for(Book b:bk) {
			if(b.getISBN()==isbn) {
				System.out.println(b);
				break;
			}
			if(bk.size()-1==i) {
				System.out.println("없는 도서번호입니다.");
			}
			i++;
		
		}
	}
	
	//update
		public void update(String searchName, Book b) {
			for(Book _b:bk) {
				if(_b.getName().equals(searchName)) {
					if(b.getName()!=null){_b.setName(b.getName());}
					if(b.getAuthor()!=null){_b.setAuthor(b.getAuthor());}
					if(b.getPublisher()!=null){_b.setPublisher(b.getPublisher());}
					if(b.getYear()!=null){_b.setYear(b.getYear());}
				}
			}
		}
	//delete
		public void delete(String searchName) {
			Iterator<Book> ibk = bk.iterator();
			while(ibk.hasNext()) {
				Book b = ibk.next();
				if(b.getName().equals(searchName)) {
					ibk.remove();
					break;
				}
				
			}
			
		}
		
		public boolean isExist(String searchname) {
			for(Book b:bk) {
				if(b.getName().equals(searchname)) {
				return true;}
			}
			return false;
		}
		
		public Book getBookByname(String name) {
			for(Book b:bk) {
				if (b.getName().equals(name)) {
					return new Book(b.getName(), b.getISBN(), b.getAuthor(), b.getPublisher(), b.getYear());
				}
			}
				return null;
		}
		
		
		//load
		public void load(String filename) throws IOException{
			bk = new ArrayList<Book>();
			FileReader reader = new FileReader(filename);
			BufferedReader br = new BufferedReader(reader);
			String buf = "";
			
			while((buf=br.readLine())!=null) {
				String[] datas = buf.split(" ");
				String name=datas[0];
				String author=datas[1];
				String publisher=datas[2];
				String year=datas[3];
				int isbn=Integer.parseInt(datas[4]);
				
				insert(name, author, publisher, year, isbn);
				
			}
		}
		
		
		//save
		public void save(String filename) throws IOException {
			FileWriter fw = new FileWriter(filename);
			BufferedWriter bw = new BufferedWriter(fw);
			int i=0;
			for(Book b:bk) {
				String li = b.getName()+" "+b.getAuthor()+" "+b.getPublisher()+" "+b.getYear()+" "+b.getISBN();
				bw.write(li);
				if(i!=bk.size()-1) {bw.newLine();}
				i++;
			}
			
			bw.flush();
			bw.close();
			
		}
		
		public List<Book> getList() {
			return bk;
		}


}	

