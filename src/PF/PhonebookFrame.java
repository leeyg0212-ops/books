package PF;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.List;
import java.awt.Panel;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;



public class PhonebookFrame extends Frame{
	private PhonebookManager pm = new PhonebookManager();
	//메인메뉴 부품
	private Button menuinsertbtn;
	private Button menuallprintbtn;
	private Button menuviewbtn;
	private Button menuupdatebtn;
	private Button menudeletebtn;
	private Button menusavebtn;
	
	//입력 부품
	private Label insertnamelb;
	private Label inserthplb;
	private Label insertemaillb;
	private TextField insertnametf;
	private TextField inserthptf;
	private TextField insertemailtf;
	private Button insertinsertbtn;
	
	//전체 출력 부품
	private java.awt.List listBox;
	
	private Label viewidlb, viewnamelb, viewhplb, viewemaillb ;
	
	//찾기 부품
	private Label serchnamelb;
	private TextField serchnametf;
	private Button serchnamebtn;
	private java.awt.List serchlistbox;
	
	private Label serchviewidlb, serchviewnamelb, serchviewhplb, serchviewemaillb ;
	
	//수정 부품
	private Label updatenamelb;
	private TextField updatenametf;
	private Button updatenamebtn;
	private java.awt.List updatelistbox;
	
	private Label updateviewnamelb, updateviewhplb, updateviewemaillb ;
	private TextField updateviewnametf;
	private TextField updateviewhptf;
	private TextField updateviewemailtf;
	
	private Button updateupdatebtn;
	private Button updatecancelbtn;
	
	private Label updateid;
	
	//삭제 부품
	private Label deletenamelb;
	private TextField deletenametf;
	private Button deletenamebtn;
	
	private Dialog dialog;
	private Label label;
	private Button okbutton;
	
	public PhonebookFrame() {
		setTitle("전화번호부 프로그램");
		setBounds(0,0,400,1000);
		setLayout(new FlowLayout());
		setVisible(true);
		
		dialog = new Dialog(this, "", true);
	    dialog.setLayout(new BorderLayout());
	    label = new Label("", Label.CENTER);
	    dialog.add(label, BorderLayout.CENTER);

	    okbutton = new Button("확인");
	    okbutton.addActionListener(e -> {dialog.setVisible(false);});
	    dialog.add(okbutton, BorderLayout.SOUTH);

	    dialog.setSize(300, 150);
	    dialog.setLocationRelativeTo(this);
	    dialog.setVisible(false);
		
		addWindowListener(new WindowAdapter() {
		@Override
		public void windowClosing(WindowEvent e) {
			// TODO Auto-generated method stub
			super.windowClosing(e);
			System.exit(0);
		}
		});
		
		//메인메뉴 부품만들기
		menuinsertbtn = new Button("전화번호부 입력");
		menuallprintbtn = new Button("전화번호부 전체출력");
		menuviewbtn = new Button("전화번호부 찾기");
		menuupdatebtn = new Button("전화번호부 수정");
		menudeletebtn = new Button("전화번호부 삭제");
		menusavebtn = new Button("전화번호부 저장");
		
		Dimension btnSize = new Dimension(300, 50);
		
		menuinsertbtn.setPreferredSize(btnSize);
		menuallprintbtn.setPreferredSize(btnSize);
		menuviewbtn.setPreferredSize(btnSize);
		menuupdatebtn.setPreferredSize(btnSize);
		menudeletebtn.setPreferredSize(btnSize);
		menusavebtn.setPreferredSize(btnSize);
		
		
		
		//부품을 추가하기
		add(menuinsertbtn);
		add(menuallprintbtn);
		add(menuviewbtn);
		add(menuupdatebtn);
		add(menudeletebtn);
		add(menusavebtn);
		
		//insert기능에 부품을 만들고 add
		insertnamelb = new Label("이름: ");
		inserthplb = new Label("전화번호: ");
		insertemaillb = new Label("이메일: ");
		insertnametf = new TextField();
		inserthptf = new TextField();
		insertemailtf = new TextField();
		insertinsertbtn = new Button("전화번호부 입력");
		
		insertnamelb.setVisible(false);
		inserthplb.setVisible(false);
		insertemaillb.setVisible(false);
		insertnametf.setVisible(false);
		inserthptf.setVisible(false);
		insertemailtf.setVisible(false);
		insertinsertbtn.setVisible(false);
		
		add(insertnamelb);
		add(insertnametf);
		add(inserthplb);
		add(inserthptf);
		add(insertemaillb);
		add(insertemailtf);
		add(insertinsertbtn);
		
		insertnamelb.setPreferredSize(new Dimension(100,50));
		insertnamelb.setAlignment(Label.RIGHT);
		insertnametf.setColumns(30);
		inserthplb.setPreferredSize(new Dimension(100,50));
		inserthplb.setAlignment(Label.RIGHT);
		inserthptf.setColumns(30);
		insertemaillb.setPreferredSize(new Dimension(100,50));
		insertemaillb.setAlignment(Label.RIGHT);
		insertemailtf.setColumns(30);
		insertinsertbtn.setPreferredSize(new Dimension(300,50));
		
		//찾기 메뉴 부품 만들기
		serchnamelb = new Label("찾을 이름: ");
		serchnametf = new TextField();
		serchnamebtn = new Button("찾기");
				
		serchnamelb.setVisible(false);
		serchnametf.setVisible(false);
		serchnamebtn.setVisible(false);
				
		add(serchnamelb);
		add(serchnametf);
		add(serchnamebtn);
				
		serchnamelb.setPreferredSize(new Dimension (80,30));
		serchnametf.setPreferredSize(new Dimension(150,30));
		serchnamebtn.setPreferredSize(new Dimension(100,30));
		
		serchviewidlb = new Label("아이디:"); 
		serchviewidlb.setBackground(Color.orange);
		serchviewidlb.setPreferredSize(new Dimension(300,30));
		add(serchviewidlb);
		
		serchviewnamelb = new Label("이름:"); 
		serchviewnamelb.setBackground(Color.yellow);
		serchviewnamelb.setPreferredSize(new Dimension(300,30));
		add(serchviewnamelb);
		
		serchviewhplb = new Label("전화번호:"); 
		serchviewhplb.setBackground(Color.cyan);
		serchviewhplb.setPreferredSize(new Dimension(300,30));
		add(serchviewhplb);
		
		serchviewemaillb = new Label("이메일: ");
		serchviewemaillb.setBackground(Color.pink);
		serchviewemaillb.setPreferredSize(new Dimension(300,30));
		add(serchviewemaillb);
		
		serchviewidlb.setVisible(false);
		serchviewnamelb.setVisible(false);
		serchviewhplb.setVisible(false);
		serchviewemaillb.setVisible(false);
		
		serchlistbox = new List();
		serchlistbox.setVisible(false);
		add(serchlistbox);
		
		//수정 부품
		updatenamelb = new Label("수정할 이름: ");
		updatenametf = new TextField();
		updatenamebtn = new Button("찾기");
				
		updatenamelb.setVisible(false);
		updatenametf.setVisible(false);
		updatenamebtn.setVisible(false);
				
		add(updatenamelb);
		add(updatenametf);
		add(updatenamebtn);
		
		updatenamelb.setPreferredSize(new Dimension (80,30));
		updatenametf.setPreferredSize(new Dimension(150,30));
		updatenamebtn.setPreferredSize(new Dimension(100,30));
		
		updatelistbox = new List();
		updatelistbox.setVisible(false);
		add(updatelistbox);
		
		updateid = new Label();
		updateid.setPreferredSize(new Dimension(300,30));
		updateid.setBackground(Color.lightGray);
		add(updateid);
		updateid.setVisible(false);
		
		updateviewnamelb = new Label("이름:"); 
		updateviewnamelb.setBackground(Color.yellow);
		updateviewnamelb.setPreferredSize(new Dimension(150,30));
		add(updateviewnamelb);
		
		updateviewnametf = new TextField();
		updateviewnametf.setPreferredSize(new Dimension(150,30));
		add(updateviewnametf);
		
		updateviewhplb = new Label("전화번호:"); 
		updateviewhplb.setBackground(Color.cyan);
		updateviewhplb.setPreferredSize(new Dimension(150,30));
		add(updateviewhplb);
		
		updateviewhptf = new TextField();
		updateviewhptf.setPreferredSize(new Dimension(150,30));
		add(updateviewhptf);
		
		updateviewemaillb = new Label("이메일: ");
		updateviewemaillb.setBackground(Color.pink);
		updateviewemaillb.setPreferredSize(new Dimension(150,30));
		add(updateviewemaillb);
		
		updateviewemailtf = new TextField();
		updateviewemailtf.setPreferredSize(new Dimension(150,30));
		add(updateviewemailtf);
		
		updateviewnamelb.setVisible(false);
		updateviewhplb.setVisible(false);
		updateviewemaillb.setVisible(false);
		updateviewnametf.setVisible(false);
		updateviewhptf.setVisible(false);
		updateviewemailtf.setVisible(false);
		
		updateupdatebtn = new Button("수정");
		updateupdatebtn.setPreferredSize(new Dimension(150,30));
		add(updateupdatebtn);
		
		updatecancelbtn = new Button("취소");
		updatecancelbtn.setPreferredSize(new Dimension(150,30));
		add(updatecancelbtn);
		
		updateupdatebtn.setVisible(false);
		updatecancelbtn.setVisible(false);
		
		
		
		//삭제 부품
		deletenamelb = new Label("삭제할 이름: ");
		deletenametf = new TextField();
		deletenamebtn = new Button("삭제");
				
		deletenamelb.setVisible(false);
		deletenametf.setVisible(false);
		deletenamebtn.setVisible(false);
				
		add(deletenamelb);
		add(deletenametf);
		add(deletenamebtn);
		
		deletenamelb.setPreferredSize(new Dimension (80,30));
		deletenametf.setPreferredSize(new Dimension(150,30));
		deletenamebtn.setPreferredSize(new Dimension(100,30));
		
		//추가한 부품을 처리하기 위한 버튼 이벤트 추가
		menuinsertbtn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				setVisible();
				
				insertnamelb.setVisible(true);
				inserthplb.setVisible(true);
				insertemaillb.setVisible(true);
				insertnametf.setVisible(true);
				inserthptf.setVisible(true);
				insertemailtf.setVisible(true);
				insertinsertbtn.setVisible(true);
				
				revalidate();  // 레이아웃 재계산
				repaint();   // 화면 다시 그림
				
				

			}
		});
		
		//insertbtn눌렀을때 이벤트 처리
		insertinsertbtn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				/*
				System.out.println(insertnametf.getText());
				System.out.println(inserthptf.getText());
				System.out.println(insertemailtf.getText());
				*/
				boolean success = pm.insert(
				        insertnametf.getText(),
				        inserthptf.getText(),
				        insertemailtf.getText()
				);

				if (success) {
				    showMessageDialog("성공", "전화번호부가 정상적으로 추가되었습니다.");
				    setVisible();
				    
				} else {
				    showMessageDialog("실패", "전화번호부 추가에 실패했습니다.");
				   
				}

				System.out.println(pm.getList());
				insertnametf.setText("");
				inserthptf.setText("");
				insertemailtf.setText("");
				insertnametf.setFocusable(true);
			
			}
		});
		
		
		//전체출력 부품 생성 및 설정
		listBox = new List();
		listBox.setPreferredSize(new Dimension(300,300)); //리스트박스 사이즈 너비 300
		/*
		Panel panel = new Panel();
		panel.setLayout(new BorderLayout());
		panel.setSize(500, 0);
		panel.add(listBox);
		add(panel);*/
		
		Panel listPanel = new Panel(new BorderLayout());
		listPanel.setPreferredSize(new Dimension(300, 300));
		listPanel.add(listBox, BorderLayout.CENTER);
		add(listPanel);
		listBox.setVisible(false);
//		add(listBox);
		
		
		//전체 리스트 보기
		menuallprintbtn.addActionListener(new ButtonFunc(this, pm.getList()));
		
		//전체리스트에서 레이블설정
		viewidlb = new Label("아이디:"); 
		viewidlb.setBackground(Color.orange);
		viewidlb.setPreferredSize(new Dimension(300,30));
		viewidlb.setVisible(false);
		add(viewidlb);
		
		viewnamelb = new Label("이름:"); 
		viewnamelb.setBackground(Color.yellow);
		viewnamelb.setPreferredSize(new Dimension(300,30));
		viewnamelb.setVisible(false);
		add(viewnamelb);
		
		viewhplb = new Label("전화번호:"); 
		viewhplb.setBackground(Color.cyan);
		viewhplb.setPreferredSize(new Dimension(300,30));
		viewhplb.setVisible(false);
		add(viewhplb);
		
		viewemaillb = new Label("이메일: ");
		viewemaillb.setBackground(Color.pink);
		viewemaillb.setPreferredSize(new Dimension(300,30));
		viewemaillb.setVisible(false);
		add(viewemaillb);
		
		//전체리스트에서 하나의 아이템을 선택했을 때 상세보기
		//1) 리스트를 클릭할 때
		//2) 리스트의 정보를 가지고 온 후 분리
		//3) 분리된 데이터를 레이블에 표시(레이블을 생성/설정/추가)
		
//		listBox.addItemListener(new ButtonFunc(this, pm.getList())); 
		
		listBox.addItemListener(new ItemListener() {
			
			@Override
			public void itemStateChanged(ItemEvent e) {
				
				setVisible();
				listBox.setVisible(true);
				viewidlb.setVisible(true);
				viewnamelb.setVisible(true);
				viewhplb.setVisible(true);		
				viewemaillb.setVisible(true);		
				
				//아래의 데이터는 프레임에서 ListBox에 있는 내용이므로 Email을 확인 불가
//				String[] datas = listBox.getSelectedItem().split(" ");
				//listBox에서 id를 구하고 전체 리스트 정보에서 id와 비교하여 같은 아이디를 출력
				
//				Phonebook p = pm.getList().get((int) e.getItem()-1);
				int id = Integer.parseInt(listBox.getSelectedItem().split(" ")[0]);
				for(Phonebook p:pm.getList()) {
					if(p.getId()==id && listBox.getSelectedIndex()!=0) {
					
						viewidlb.setText("아이디:" + p.getId());
						
						viewnamelb.setText("이름:" + p.getName());
				
						viewhplb.setText("전화번호:" + p.getHp());
				
						viewemaillb.setText("이메일:"+ p.getEmail());
						revalidate();
						repaint();
					}
					
				}
			}
			
		});
		
		menuviewbtn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				serchnametf.setText("");
				
				setVisible();
				
				serchnamelb.setVisible(true);
				serchnametf.setVisible(true);
				serchnamebtn.setVisible(true);
				
				revalidate();  // 레이아웃 재계산
				repaint();   // 화면 다시 그림
				
			}
		});
		
		serchnamebtn.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				setVisible();
				
				String name = serchnametf.getText();
				
				
				for(Phonebook p:pm.getList()) {
					
					if(p.getName().equals(name)) {
						
						serchlistbox.setVisible(true);
						
						serchlistbox.add(p.getId()+" "+p.getName()+" "+p.getHp()+" "+p.getEmail());
						
						serchviewidlb.setText("아이디:" + p.getId());
						
						serchviewnamelb.setText("이름:" + p.getName());
				
						serchviewhplb.setText("전화번호:" + p.getHp());
				
						serchviewemaillb.setText("이메일:"+ p.getEmail());
						
						revalidate();
						repaint();
					}
				}
				
			}
		});
		
			serchlistbox.addItemListener(new ItemListener() {
			
			@Override
			public void itemStateChanged(ItemEvent e) {
				
				setVisible();
				serchviewidlb.setVisible(true);
				serchviewnamelb.setVisible(true);
				serchviewhplb.setVisible(true);
				serchviewemaillb.setVisible(true);		
				
				String name = serchnametf.getText();
				
				for(Phonebook p:pm.getList()) {
					
					if(p.getName().equals(name)) {
						
						serchlistbox.add(p.getId()+" "+p.getName()+" "+p.getHp()+" "+p.getEmail());
						
						serchviewidlb.setText("아이디:" + p.getId());
						
						serchviewnamelb.setText("이름:" + p.getName());
				
						serchviewhplb.setText("전화번호:" + p.getHp());
				
						serchviewemaillb.setText("이메일:"+ p.getEmail());
						
						revalidate();
						repaint();
					}
				}
				serchnametf.setText("");
			}
		});
			
			menuupdatebtn.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					setVisible();
					
					updatenamelb.setVisible(true);
					updatenametf.setVisible(true);
					updatenamebtn.setVisible(true);
					
					
					revalidate();  // 레이아웃 재계산
					repaint();   // 화면 다시 그림
				}
			});
			
			updatenamebtn.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					setVisible();
					updateviewnamelb.setText("이름: ");
					updateviewhplb.setText("전화번호: ");
					updateviewemaillb.setText("이메일: ");
					updateid.setText("");
	
					String name = updatenametf.getText();
					updatenametf.setText("");
					for(Phonebook p:pm.getList()) {
						if(p.getName().equals(name)) {
							
							
							updatelistbox.setVisible(true);
							updateviewnamelb.setVisible(true);
							updateviewhplb.setVisible(true);
							updateviewemaillb.setVisible(true);
							updateviewnametf.setVisible(true);
							updateviewhptf.setVisible(true);
							updateviewemailtf.setVisible(true);
							updateupdatebtn.setVisible(true);
							updatecancelbtn.setVisible(true);
							updateid.setVisible(true);
							
							updatelistbox.add(p.getId()+" "+p.getName()+" "+p.getHp()+" "+p.getEmail());
							
							
							
							updateviewnamelb.setText("이름: ");
							updateviewnametf.setText(p.getName());
							
							updateviewhplb.setText("전화번호: ");
							updateviewhptf.setText(p.getHp());
							
							updateviewemaillb.setText("이메일: ");
							updateviewemailtf.setText(p.getEmail());
							
							updateid.setText("id: "+p.getId());
							
							revalidate();  // 레이아웃 재계산
							repaint();   // 화면 다시 그림
						}
						
					}
					
				}
			});
			
			updateupdatebtn.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					setVisible();
					
					String updatename = updateviewnametf.getText();
					String updatehp = updateviewhptf.getText();
					String updateemail = updateviewemailtf.getText();
					updatenametf.setText("");
					updateviewnametf.setText("");
					updateviewhptf.setText("");
					updateviewemailtf.setText("");
					
					int id = Integer.parseInt(updateid.getText().split(" ")[1]);
					for(Phonebook p:pm.getList()) {
						if(p.getId()==id) {
							boolean confirm = showConfirmDialog(
							        "수정 확인",
							        "정말로 수정하시겠습니까?"
							);

							if (!confirm) return;

							// 기존 수정 로직
							p.setName(updatename);
							p.setHp(updatehp);
							p.setEmail(updateemail);

							showMessageDialog("수정 완료", "정보가 수정되었습니다.");

							updatelistbox.removeAll();
						}
					}
					
					
					revalidate();  // 레이아웃 재계산
					repaint();   // 화면 다시 그림
					
				}
			});
			
			
			updatecancelbtn.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					setVisible();
					updatenametf.setText("");
					updateviewnametf.setText("");
					updateviewhptf.setText("");
					updateviewemailtf.setText("");
					updatelistbox.removeAll();
					revalidate();  // 레이아웃 재계산
					repaint();   // 화면 다시 그림
					
				}
			});
			
			menudeletebtn.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					deletenametf.setText("");
					setVisible();
					deletenamelb.setVisible(true);
					deletenametf.setVisible(true);
					deletenamebtn.setVisible(true);
					revalidate();  // 레이아웃 재계산
					repaint();   // 화면 다시 그림
					
				}
			});
			
			deletenamebtn.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					setVisible();
					
					String name = deletenametf.getText();
					
					for(Phonebook p:pm.getList()) {	
						if(name.equals(p.getName())) {
							boolean confirm = showConfirmDialog(
							        "삭제 확인",
							        "정말로 삭제하시겠습니까?"
							);

							if (confirm) {
							    pm.delete(p.getName());
							    showMessageDialog("삭제 완료", "삭제되었습니다.");
							}

							break;
						}
					}
					
				}
			});

			menusavebtn.addActionListener(new ActionListener() {
				
				@Override
				public void actionPerformed(ActionEvent e) {
					setVisible();
					
					pm.filesave("phonebook.txt");
					
					revalidate();  // 레이아웃 재계산
					repaint();   // 화면 다시 그림
				}
			});
			

	}
	
	
	// 메시지 알림 다이얼로그
	private void showMessageDialog(String title, String message) {
	    dialog.setTitle(title);
	    label.setText(message);
	    dialog.setVisible(true);
	}

	// 확인 다이얼로그 (Yes / No)
	private boolean showConfirmDialog(String title, String message) {
	    final boolean[] result = {false};

	    final Dialog dialog = new Dialog(this, title, true);
	    dialog.setLayout(new BorderLayout());
	    dialog.add(new Label(message, Label.CENTER), BorderLayout.CENTER);

	    Panel panel = new Panel();
	    Button yes = new Button("예");
	    Button no = new Button("아니오");

	    yes.addActionListener(e -> {
	        result[0] = true;
	        dialog.dispose();
	    });

	    no.addActionListener(e -> dialog.dispose());

	    panel.add(yes);
	    panel.add(no);
	    dialog.add(panel, BorderLayout.SOUTH);

	    dialog.setSize(300, 150);
	    dialog.setLocationRelativeTo(this);
	    dialog.setVisible(true);

	    return result[0];
	}


	

	
	
	public java.awt.List getListBox() {
		return listBox;
	}


	public void setListBox(java.awt.List listBox) {
		this.listBox = listBox;
	}
	
	public void setVisible() {
		insertnamelb.setVisible(false);
		inserthplb.setVisible(false);
		insertemaillb.setVisible(false);
		insertnametf.setVisible(false);
		inserthptf.setVisible(false);
		insertemailtf.setVisible(false);
		insertinsertbtn.setVisible(false);
		
		
		listBox.setVisible(false);
		
		viewidlb.setVisible(false);
		viewnamelb.setVisible(false);
		viewhplb.setVisible(false);
		viewemaillb.setVisible(false);
		
		serchnamelb.setVisible(false);
		serchnametf.setVisible(false);
		serchnamebtn.setVisible(false);
		
		serchviewidlb.setVisible(false);
		serchviewnamelb.setVisible(false);
		serchviewhplb.setVisible(false);
		serchviewemaillb.setVisible(false);
		serchlistbox.setVisible(false);
		
		updatenamelb.setVisible(false);
		updatenametf.setVisible(false);
		updatenamebtn.setVisible(false);
		
		updatelistbox.setVisible(false);
		
		updateviewnamelb.setVisible(false);
		updateviewhplb.setVisible(false);
		updateviewemaillb.setVisible(false);
		updateviewnametf.setVisible(false);
		updateviewhptf.setVisible(false);
		updateviewemailtf.setVisible(false);
		updateid.setVisible(false);
		
		updateupdatebtn.setVisible(false);
		updatecancelbtn.setVisible(false);
		
		deletenamelb.setVisible(false);
		deletenametf.setVisible(false);
		deletenamebtn.setVisible(false);
	
	}
	
	
}
