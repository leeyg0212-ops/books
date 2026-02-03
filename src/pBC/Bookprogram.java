package pBC;

import java.io.IOException;
import java.util.Scanner;

public class Bookprogram {
	Scanner scan = new Scanner(System.in);
	BookManager bm = new BookManager();
	String name = null;
	String author = null;
	String publisher = null;
	String year = null;
	int isbn = 1;
	
	
	
	public Bookprogram() throws IOException {
		while(true){		
			switch(menu()) {
			case 1: insert(); break;
			case 2: views(); break;
			case 3: view(); break;
			case 4: update(); break;
			case 5: delete(); break;				
			case 6: fileload(); break;	
			case 7: filesave(); break;	
			case 0: 
				System.out.println("프로그램을 종료합니다.");
				bm.save("book.txt");
				System.exit(0);
			}
			
			}
	}
	
	private int menu() {
		System.out.println("+==================+");
		System.out.println("|      도서 관리     |");
		System.out.println("+==================+");
		System.out.println("| 1.도서부 입력       |");
		System.out.println("| 2.도서부 전체출력    |");
		System.out.println("| 3.도서부 선택출력    |");
		System.out.println("| 4.도서부 수정       |");
		System.out.println("| 5.도서부 삭제       |");
		System.out.println("| 6.도서부 불러오기    |");
		System.out.println("| 7.도서부 저장하기    |");
		System.out.println("| 0.프로그램 종료     |");
		System.out.println("+==================+");
		return scan.nextInt();
		
	}
	
	private void insert() {
		System.out.println("도서명을 입력하세요");
		name = scan.next();
		System.out.println("저자를 입력하세요");
		author = scan.next();
		System.out.println("발행사를 입력하세요");
		publisher = scan.next();
		System.out.println("발행년도를 입력하세요");
		year = scan.next();
		System.out.println("도서번호 뒷자리 5자리를 입력하세요");
		isbn = scan.nextInt();
		bm.insert(name, author, publisher, year, isbn);
	}
	
	private void views() throws IOException {
		bm.select();
		System.in.read();
	}
	
	private void view() throws IOException {
		System.out.println("찾는 도서번호의 뒷자리 5자리 입력하세요");
		int findnum = scan.nextInt();
		bm.selectByIsbn(findnum);
		System.in.read();
	}
	
	private void update() throws IOException {
		if(scan.hasNextLine()) {
			scan.nextLine();
		}
		System.out.println("변경할 책의 이름을 입력하세요");
		String scanname = scan.nextLine();
		if(!bm.isExist(scanname)) {
			System.out.println("없는 책의 이름입니다.");
			System.in.read();
			return;
		}Book b = bm.getBookByname(scanname);
		
		System.out.println("변경할 도서명을 입력하세요[변경사항이 없으면 enter]");
		name = scan.nextLine();
		System.out.println("변경할 저자를 입력하세요[변경사항이 없으면 enter]");
		author = scan.nextLine();
		System.out.println("변경할 발행자를 입력하세요[변경사항이 없으면 enter]");
		publisher = scan.nextLine();
		System.out.println("변경할 발행년도를 입력하세요[변경사항이 없으면 enter]");
		year = scan.nextLine();
		
		if(!name.equals("")) {b.setName(name);}
		if(!author.equals("")) {b.setAuthor(author);}
		if(!publisher.equals("")) {b.setPublisher(publisher);}
		if(!year.equals("")) {b.setYear(year);}
		System.out.println(b);
		
		bm.update(scanname, b);
	}
	
	private void delete() throws IOException{
		System.out.println("삭제할 책의 이름을 입력하세요");
		name = scan.next();
		if(!bm.isExist(name)) {
			System.out.println("없는 책의 이름입니다.");
			System.in.read();
			return;
		}
		bm.delete(name);
		System.out.println("삭제되었습니다.");
		System.in.read();
	}
	
	private void fileload() throws IOException {
		System.out.println("불러올 파일명을 입력해 주세요");
		String filename = scan.next();
		bm.load(filename);
	}
	
	private void filesave() throws IOException {
		System.out.println("저장할 파일명을 입력해 주세요");
		String savefilename = scan.next();
		System.out.println("파일을 저장합니다.");
		bm.save(savefilename);
	}
	
}

	