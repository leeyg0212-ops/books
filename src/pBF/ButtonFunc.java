package pBF;

import java.awt.Button;
import java.awt.Dimension;
import java.awt.List;
import java.awt.Panel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonFunc extends Panel {

    private BookFrame bf;
    private java.util.List<Book> list;

    public ButtonFunc(BookFrame bf, java.util.List<Book> list) {
        this.bf = bf;
        this.list = list;

        
       

        
            bf.setVisible();
            bf.getListBox().removeAll();

            bf.getListBox().add("이름 저자 발행사 발행년도 ISBN");
            for (Book b : list) {
                bf.getListBox().add(
                    b.getName() + " " +
                    b.getAuthor() + " " +
                    b.getPublisher() + " " +
                    b.getYear() + " " +
                    b.getISBN()
                );
            }

            bf.getListBox().setVisible(true);
            bf.revalidate();
            bf.repaint();
       
    }
}



