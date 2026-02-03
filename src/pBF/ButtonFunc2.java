package pBF;

import java.awt.Dimension;
import java.awt.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonFunc2 implements ActionListener {

	BookFrame bf;
	java.util.List<Book> list;
	
	
	
	public ButtonFunc2(BookFrame bookframe, java.util.List<Book> list) {
		this.bf = bookframe;
		this.list = list;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		bf.setVisible();
		
		bf.getListBox().removeAll();
		
		String header = new String("이름 저자 발행사 발행년도 ISBN");
		bf.getListBox().add(header);
		
		for(Book b:this.list) {
			bf.getListBox().add(b.getName()+" "+b.getAuthor()+" "+b.getPublisher()+" "+b.getYear()+" "+b.getISBN());
		}
		
		
		bf.getListBox().setVisible(true);
		bf.revalidate();
		bf.repaint();
//		list.setVisible(false);
		

	}

}
