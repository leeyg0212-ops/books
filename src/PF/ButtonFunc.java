package PF;

import java.awt.Dimension;
import java.awt.List;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonFunc implements ActionListener {

	PhonebookFrame f;
	java.util.List<Phonebook> list;
	
	
	
	public ButtonFunc(PhonebookFrame phonebookFrame, java.util.List<Phonebook> list) {
		this.f=phonebookFrame;
		this.list = list;
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		f.setVisible();
		
		f.getListBox().removeAll();
		
		String header = new String("아이디 이름 전화번호 이메일");
		f.getListBox().add(header);
		
		for(Phonebook p:this.list) {
			f.getListBox().add(p.getId()+" "+p.getName()+" "+p.getHp());
		}
		
		
		f.getListBox().setVisible(true);
		f.revalidate();
		f.repaint();
		//list.setVisible(false);
		

	}

}
