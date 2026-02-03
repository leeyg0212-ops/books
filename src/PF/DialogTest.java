package PF;

import java.awt.Button;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

public class DialogTest{

	public static void main(String[] args) {
		
		DialogFrame f = new DialogFrame();
		//윈도우 닫기 버튼은 윈도에 포함된 객체
		f.addWindowListener(new WindowAdapter() {
		@Override
		public void windowClosing(WindowEvent e) {
		System.exit(0);
		}
		});
		
		//버튼은 프레임 안에 존재하는 객체이다
		f.getButton().addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				f.getDialog().setVisible(true);
				
			}
		});
		
		//다이얼로그 위도우 닫기 처리
		f.getDialog().addWindowListener(new WindowAdapter() {
		@Override
		public void windowClosing(WindowEvent e) {
			f.getDialog().setVisible(false);
			
		}
		});
	}
}

class DialogFrame extends Frame{
	private Button button;
	private TextField text;
	private Dialog dialog;
	
	public DialogFrame() {
		setBounds(0,0,500,500);
		setLayout(new FlowLayout());
		setVisible(true);
		
		button = new Button("다일얼로그 실행");
		add(button);
		
		text = new TextField(30);
		add(text);
		
		// 다이얼 로그 상자 띄우기
		//3번째 입력값 모달 여부 true:모달이며 부모프레임이 사용 불가능 false: 모달이 아니며 부모프레임이 사용 가능
		dialog = new Dialog(this, "다이얼로그", true);
		dialog.setBounds(100,100,300,300);
		dialog.setVisible(false);
		
	}
	
	public Dialog getDialog() {
		return dialog;
	}

	public Button getButton() {
		return button;
	}

	public void setButton(Button button) {
		this.button = button;
	}
	
}