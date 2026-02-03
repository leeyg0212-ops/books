package pBF;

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
import java.io.IOException;

import PF.Phonebook;


public class BookFrame extends Frame{
	private BookManager bm = new BookManager();
	
	//버튼들
	private Button allprintbtn;
	private Button insertbtn;
	private Button viewbtn;
	private Button updatebtn;
	private Button deletebtn;
	private Button savebtn;
	
	//입력 부품
	private Label insertnamelb;
	private TextField insertnametf;
	private Label insertauthorlb;
	private TextField insertauthortf;
	private Label insertpublisherlb;
	private TextField insertpublishertf;
	private Label insertyearlb;
	private TextField insertyeartf;
	private Label insertisbnlb;
	private TextField insertisbntf;
	private Button insertinsertbtn;
	
	//전체 출력 부품
	private java.awt.List listBox;
	
	private Label viewisbnlb, viewnamelb, viewauthorlb, viewpublisherlb, viewyearlb;
	
	//찾기 부품
	private Label serchisbnlb;
	private TextField serchisbntf;
	private Button serchisbnbtn;
	private java.awt.List serchlistbox;
		
	private Label serchviewisbnlb, serchviewnamelb, serchviewauthorlb, serchviewpublisherlb, serchviewyearlb;
	
	//수정 부품
	private Label updatenamelb;
	private TextField updatenametf;
	private Button updatenamebtn;
	private java.awt.List updatelistbox;
	
	private Label updateviewnamelb, updateviewauthorlb, updateviewpublisherlb, updateviewyearlb ;
	private TextField updateviewnametf;
	private TextField updateviewauthortf;
	private TextField updateviewpublishertf;
	private TextField updateviewyeartf;
	
	private Button updateupdatebtn;
	private Button updatecancelbtn;
	
	private Label updateisbn;
	
	//삭제 부품
	private Label deletenamelb;
	private TextField deletenametf;
	private Button deletenamebtn;
	
	
	private Dialog dialog;
	private Label label;
	private Button okbutton;
	
	
	public BookFrame() {
		setTitle("도서관리 프로그램");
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
				System.exit(0);
			}
		});
		
				
				
				
				
				insertnamelb = new Label("책 이름:");
				insertauthorlb = new Label("저자: ");
				insertpublisherlb = new Label("발행사: ");
				insertyearlb = new Label("발행년도: ");
				insertisbnlb = new Label("ISBN: ");
				
				insertnametf = new TextField();
				insertauthortf = new TextField();
				insertpublishertf = new TextField();
				insertyeartf = new TextField();
				insertisbntf = new TextField();
				insertinsertbtn = new Button("도서부 입력");
				
				insertnamelb.setVisible(false);
				insertauthorlb.setVisible(false);
				insertpublisherlb.setVisible(false);
				insertyearlb.setVisible(false);
				insertisbnlb.setVisible(false);
				insertnametf.setVisible(false);
				insertauthortf.setVisible(false);
				insertpublishertf.setVisible(false);
				insertyeartf.setVisible(false);
				insertisbntf.setVisible(false);
				insertinsertbtn.setVisible(false);
				
				add(insertnamelb);
				add(insertnametf);
				add(insertauthorlb);
				add(insertauthortf);
				add(insertpublisherlb);
				add(insertpublishertf);
				add(insertyearlb);
				add(insertyeartf);
				add(insertisbnlb);
				add(insertisbntf);
				add(insertinsertbtn);
				
				insertnamelb.setPreferredSize(new Dimension(100,50));
				insertnamelb.setAlignment(Label.RIGHT);
				insertnametf.setColumns(30);
				insertauthorlb.setPreferredSize(new Dimension(100,50));
				insertauthorlb.setAlignment(Label.RIGHT);
				insertauthortf.setColumns(30);
				insertpublisherlb.setPreferredSize(new Dimension(100,50));
				insertpublisherlb.setAlignment(Label.RIGHT);
				insertpublishertf.setColumns(30);
				insertyearlb.setPreferredSize(new Dimension(100,50));
				insertyearlb.setAlignment(Label.RIGHT);
				insertyeartf.setColumns(30);
				insertisbnlb.setPreferredSize(new Dimension(100,50));
				insertisbnlb.setAlignment(Label.RIGHT);
				insertisbntf.setColumns(30);
				insertinsertbtn.setPreferredSize(new Dimension(300,50));
				
				
				

	
				
				//전체리스트에서 레이블설정	
				viewnamelb = new Label("이름:"); 
				viewnamelb.setBackground(Color.yellow);
				viewnamelb.setPreferredSize(new Dimension(300,30));
				viewnamelb.setVisible(false);
				add(viewnamelb);
				
				viewauthorlb = new Label("저자:"); 
				viewauthorlb.setBackground(Color.cyan);
				viewauthorlb.setPreferredSize(new Dimension(300,30));
				viewauthorlb.setVisible(false);
				add(viewauthorlb);
				
				viewpublisherlb = new Label("발행사: ");
				viewpublisherlb.setBackground(Color.pink);
				viewpublisherlb.setPreferredSize(new Dimension(300,30));
				viewpublisherlb.setVisible(false);
				add(viewpublisherlb);
				
				viewyearlb = new Label("발행년도: ");
				viewyearlb.setBackground(Color.green);
				viewyearlb.setPreferredSize(new Dimension(300,30));
				viewyearlb.setVisible(false);
				add(viewyearlb);
				
				viewisbnlb = new Label("ISBN: ");
				viewisbnlb.setBackground(Color.orange);
				viewisbnlb.setPreferredSize(new Dimension(300,30));
				viewisbnlb.setVisible(false);
				add(viewisbnlb);
				
				
				
				
				//찾기 메뉴 부품 만들기
				serchisbnlb = new Label("찾을 ISBN: ");
				serchisbntf = new TextField();
				serchisbnbtn = new Button("찾기");
						
				serchisbnlb.setVisible(false);
				serchisbntf.setVisible(false);
				serchisbnbtn.setVisible(false);
						
				add(serchisbnlb);
				add(serchisbntf);
				add(serchisbnbtn);
						
				serchisbnlb.setPreferredSize(new Dimension (80,30));
				serchisbntf.setPreferredSize(new Dimension(150,30));
				serchisbnbtn.setPreferredSize(new Dimension(100,30));
				
				
				
				serchviewnamelb = new Label("이름:"); 
				serchviewnamelb.setBackground(Color.orange);
				serchviewnamelb.setPreferredSize(new Dimension(300,30));
				add(serchviewnamelb);
				
				serchviewauthorlb = new Label("저자:"); 
				serchviewauthorlb.setBackground(Color.yellow);
				serchviewauthorlb.setPreferredSize(new Dimension(300,30));
				add(serchviewauthorlb);
				
				serchviewpublisherlb = new Label("발행사:"); 
				serchviewpublisherlb.setBackground(Color.cyan);
				serchviewpublisherlb.setPreferredSize(new Dimension(300,30));
				add(serchviewpublisherlb);
				
				serchviewyearlb = new Label("발행년도: ");
				serchviewyearlb.setBackground(Color.pink);
				serchviewyearlb.setPreferredSize(new Dimension(300,30));
				add(serchviewyearlb);
				
				serchviewisbnlb = new Label("ISBN: ");
				serchviewisbnlb.setBackground(Color.green);
				serchviewisbnlb.setPreferredSize(new Dimension(300,30));
				add(serchviewisbnlb);
				
				serchviewnamelb.setVisible(false);
				serchviewauthorlb.setVisible(false);
				serchviewpublisherlb.setVisible(false);
				serchviewyearlb.setVisible(false);
				serchviewisbnlb.setVisible(false);
				
				serchlistbox = new List();
				serchlistbox.setVisible(false);
				add(serchlistbox);
				
				//수정 부품
				
				updatebtn = new Button("수정");
				deletebtn = new Button("삭제");
				updatebtn.setPreferredSize(new Dimension(150,30));
				deletebtn.setPreferredSize(new Dimension(150,30));
				updatebtn.setVisible(false);
				deletebtn.setVisible(false);
				add(updatebtn);
				add(deletebtn);
				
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
				
				updateisbn = new Label();
				updateisbn.setPreferredSize(new Dimension(300,30));
				updateisbn.setBackground(Color.lightGray);
				add(updateisbn);
				updateisbn.setVisible(false);
				
				updateviewnamelb = new Label("이름:"); 
				updateviewnamelb.setBackground(Color.yellow);
				updateviewnamelb.setPreferredSize(new Dimension(150,30));
				add(updateviewnamelb);
				
				updateviewnametf = new TextField();
				updateviewnametf.setPreferredSize(new Dimension(150,30));
				add(updateviewnametf);
				
				updateviewauthorlb = new Label("저자:"); 
				updateviewauthorlb.setBackground(Color.cyan);
				updateviewauthorlb.setPreferredSize(new Dimension(150,30));
				add(updateviewauthorlb);
				
				updateviewauthortf = new TextField();
				updateviewauthortf.setPreferredSize(new Dimension(150,30));
				add(updateviewauthortf);
				
				updateviewpublisherlb = new Label("발행사: ");
				updateviewpublisherlb.setBackground(Color.pink);
				updateviewpublisherlb.setPreferredSize(new Dimension(150,30));
				add(updateviewpublisherlb);
				
				updateviewpublishertf = new TextField();
				updateviewpublishertf.setPreferredSize(new Dimension(150,30));
				add(updateviewpublishertf);
				
				updateviewyearlb = new Label("발행년도: ");
				updateviewyearlb.setBackground(Color.green);
				updateviewyearlb.setPreferredSize(new Dimension(150,30));
				add(updateviewyearlb);
				
				updateviewyeartf = new TextField();
				updateviewyeartf.setPreferredSize(new Dimension(150,30));
				add(updateviewyeartf);
				
				updateviewnamelb.setVisible(false);
				updateviewauthorlb.setVisible(false);
				updateviewpublisherlb.setVisible(false);
				updateviewyearlb.setVisible(false);
				updateviewnametf.setVisible(false);
				updateviewauthortf.setVisible(false);
				updateviewpublishertf.setVisible(false);
				updateviewyeartf.setVisible(false);
				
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
				deletenamebtn = new Button("찾기");
						
				deletenamelb.setVisible(false);
				deletenametf.setVisible(false);
				deletenamebtn.setVisible(false);
						
				add(deletenamelb);
				add(deletenametf);
				add(deletenamebtn);
				
				deletenamelb.setPreferredSize(new Dimension (80,30));
				deletenametf.setPreferredSize(new Dimension(150,30));
				deletenamebtn.setPreferredSize(new Dimension(100,30));
				
				
				
				
				
				
				//전체출력 부품
				listBox = new List();
				listBox.setPreferredSize(new Dimension(300,300));
				
				Panel listPanel = new Panel(new BorderLayout());
				listPanel.setPreferredSize(new Dimension(300, 300));
				listPanel.add(listBox, BorderLayout.CENTER);
				add(listPanel);
				setVisible();
				listBox.setVisible(true);
				listPanel.setVisible(true);
				
				add(new ButtonFunc(this, bm.getList()));
				
				
				insertbtn = new Button("도서 추가");
				insertbtn.setPreferredSize(new Dimension(300, 50));
				add(insertbtn, BorderLayout.CENTER);
				insertbtn.setVisible(true);
				
				revalidate();
				repaint();
				
				listBox.addItemListener(new ItemListener() {
					
					@Override
					public void itemStateChanged(ItemEvent e) {
						
						setVisible();
						listBox.setVisible(true);
						viewisbnlb.setVisible(true);
						viewnamelb.setVisible(true);
						viewauthorlb.setVisible(true);
						viewpublisherlb.setVisible(true);
						viewyearlb.setVisible(true);
						updatebtn.setVisible(true);
						deletebtn.setVisible(true);
						
						//아래의 데이터는 프레임에서 ListBox에 있는 내용이므로 Email을 확인 불가
//						String[] datas = listBox.getSelectedItem().split(" ");
						//listBox에서 id를 구하고 전체 리스트 정보에서 id와 비교하여 같은 아이디를 출력
						
//						Phonebook p = pm.getList().get((int) e.getItem()-1);
						int isbn = Integer.parseInt(listBox.getSelectedItem().split(" ")[4]);
						for(Book b:bm.getList()) {
							if(b.getISBN()==isbn && listBox.getSelectedIndex()!=0) {
							
								viewnamelb.setText("이름:" + b.getName());
								
								viewauthorlb.setText("저자:" + b.getAuthor());
						
								viewpublisherlb.setText("발행사:" + b.getPublisher());
								
								viewyearlb.setText("발행년도:" + b.getYear());
						
								viewisbnlb.setText("ISBN:" + b.getISBN());
								
								revalidate();
								repaint();
							}
							
						}
					}
					
				});
				
				
				insertbtn.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						setVisible();
						
						insertnamelb.setVisible(true);
						insertauthorlb.setVisible(true);
						insertpublisherlb.setVisible(true);
						insertyearlb.setVisible(true);
						insertisbnlb.setVisible(true);
						insertnametf.setVisible(true);
						insertauthortf.setVisible(true);
						insertpublishertf.setVisible(true);
						insertyeartf.setVisible(true);
						insertisbntf.setVisible(true);
						insertinsertbtn.setVisible(true);
						
						revalidate();
						repaint();
						
					}
				});
				
				
				insertinsertbtn.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						Boolean success = bm.insert(insertnametf.getText(), insertauthortf.getText(), insertpublishertf.getText()
								, insertyeartf.getText(), Integer.parseInt(insertisbntf.getText()));
						
						if (success) {
						    showMessageDialog("성공", "도서부가 정상적으로 추가되었습니다.");
						    setVisible();
						    
						} else {
						    showMessageDialog("실패", "도서부 추가에 실패했습니다.");
						   
						}
						
						System.out.println(bm.getList());
						insertnametf.setText("");
						insertauthortf.setText("");
						insertpublishertf.setText("");
						insertyeartf.setText("");
						insertisbntf.setText("");
						insertnametf.setFocusable(true);
						setVisible();
						
						
					}
					
				});
				
				/*
				viewbtn.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						serchisbntf.setText("");
						
						setVisible();
						
						listBox.setVisible(false);
						serchisbnlb.setVisible(true);
						serchisbntf.setVisible(true);
						serchisbnbtn.setVisible(true);
						
						revalidate();
						repaint();
						
					}
				});
				*/
				
				serchisbnbtn.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						setVisible();
						
						int isbn = Integer.parseInt(serchisbntf.getText());
						
						for(Book b:bm.getList()) {
							if(b.getISBN()==isbn) {
								serchlistbox.setVisible(true);
								
								serchlistbox.add(b.getName()+" "+b.getAuthor()+" "+b.getPublisher()+" "+b.getYear()+" "+b.getISBN());
								
								
								serchviewnamelb.setVisible(false);
								serchviewauthorlb.setVisible(false);
								serchviewpublisherlb.setVisible(false);
								serchviewyearlb.setVisible(false);
								serchviewisbnlb.setVisible(false);
								
								
								serchviewnamelb.setText("이름:" + b.getName());
								
								serchviewauthorlb.setText("저자:" + b.getAuthor());
						
								serchviewpublisherlb.setText("발행사:" + b.getPublisher());
						
								serchviewyearlb.setText("발행년도:"+ b.getYear());
								
								serchviewisbnlb.setText("ISBN:"+ b.getISBN());
								revalidate();
								repaint();
							}
						}
					}
				});
				
				
				
				
				
				updatebtn.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						setVisible();
						updateviewnamelb.setText("이름: ");
						updateviewauthorlb.setText("저자: ");
						updateviewpublisherlb.setText("발행사: ");
						updateviewyearlb.setText("발행년도: ");
						updateisbn.setText("");
						
						
						
						String name = viewnamelb.getText().split(":")[1];
						System.out.println(name);
						updatenametf.setText("");
						for(Book b:bm.getList()) {
							if(b.getName().equals(name)) {
								
								updateviewnamelb.setVisible(true);
								updateviewauthorlb.setVisible(true);
								updateviewpublisherlb.setVisible(true);
								updateviewyearlb.setVisible(true);
								updateviewnametf.setVisible(true);
								updateviewauthortf.setVisible(true);
								updateviewpublishertf.setVisible(true);
								updateviewyeartf.setVisible(true);
								
								updateupdatebtn.setVisible(true);
								updatecancelbtn.setVisible(true);
								
								updatelistbox.add(b.getName()+" "+b.getAuthor()+" "+b.getPublisher()+" "+b.getYear()+" "+b.getISBN());
								
								
								
								updateviewnamelb.setText("이름: ");
								updateviewnametf.setText(b.getName());
								updateviewauthorlb.setText("저자: ");
								updateviewauthortf.setText(b.getAuthor());
								updateviewpublisherlb.setText("발행사: ");
								updateviewpublishertf.setText(b.getPublisher());
								updateviewyearlb.setText("발행년도: ");
								updateviewyeartf.setText(b.getYear());
								
								
								updateisbn.setText("isbn: "+b.getISBN());
								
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
						String updateauthor = updateviewauthortf.getText();
						String updatepublisher = updateviewpublishertf.getText();
						String updateyear = updateviewyeartf.getText();
						updatenametf.setText("");
						updateviewnametf.setText("");
						updateviewauthortf.setText("");
						updateviewpublishertf.setText("");
						updateviewyeartf.setText("");
						
						int isbn = Integer.parseInt(updateisbn.getText().split(" ")[1]);
						for(Book b:bm.getList()) {
							if(b.getISBN()==isbn) {
								boolean confirm = showConfirmDialog(
								        "수정 확인",
								        "정말로 수정하시겠습니까?"
								);

								if (!confirm) return;
								
								b.setName(updatename);
								b.setAuthor(updateauthor);
								b.setPublisher(updatepublisher);
								b.setYear(updateyear);
								
								showMessageDialog("수정 완료", "정보가 수정되었습니다.");
								
								updatelistbox.removeAll();
							}
						}
						
						
						revalidate();  // 레이아웃 재계산
						repaint();   // 화면 다시 그림
						
					}
				});
				
				
				
				
				
				
				
				deletebtn.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						setVisible();
						
						String name = viewnamelb.getText().split(":")[1];
						
						for(Book b:bm.getList()) {	
							if(name.equals(b.getName())) {
								boolean confirm = showConfirmDialog(
								        "삭제 확인",
								        "정말로 삭제하시겠습니까?"
								);

								if (confirm) {
								    bm.delete(b.getName());
								    showMessageDialog("삭제 완료", "삭제되었습니다.");
								}

								break;
							}
						}
						
					}
				});
				
				/*
				savebtn.addActionListener(new ActionListener() {
					
					@Override
					public void actionPerformed(ActionEvent e) {
						setVisible();
						
						try {
							bm.save("book.txt");
						} catch (IOException e1) {
							// TODO Auto-generated catch block
							e1.printStackTrace();
						}
						
						revalidate();  // 레이아웃 재계산
						repaint();   // 화면 다시 그림
					}
				});
				*/
				
				
		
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
	
	public void setVisible() {
		insertnamelb.setVisible(false);
		insertauthorlb.setVisible(false);
		insertpublisherlb.setVisible(false);
		insertyearlb.setVisible(false);
		insertisbnlb.setVisible(false);
		insertnametf.setVisible(false);
		insertauthortf.setVisible(false);
		insertpublishertf.setVisible(false);
		insertyeartf.setVisible(false);
		insertisbntf.setVisible(false);
		insertinsertbtn.setVisible(false);
		
		viewisbnlb.setVisible(false);
		viewnamelb.setVisible(false);
		viewauthorlb.setVisible(false);
		viewpublisherlb.setVisible(false);
		viewyearlb.setVisible(false);
		
		serchisbnlb.setVisible(false);
		serchisbntf.setVisible(false);
		serchisbnbtn.setVisible(false);
		
		serchviewnamelb.setVisible(false);
		serchviewauthorlb.setVisible(false);
		serchviewpublisherlb.setVisible(false);
		serchviewyearlb.setVisible(false);
		serchviewisbnlb.setVisible(false);
		serchlistbox.setVisible(false);
		
		updatenamelb.setVisible(false);
		updatenametf.setVisible(false);
		updatenamebtn.setVisible(false);
		updatelistbox.setVisible(false);
		updateisbn.setVisible(false);
		updateviewnamelb.setVisible(false);
		updateviewauthorlb.setVisible(false);
		updateviewpublisherlb.setVisible(false);
		updateviewyearlb.setVisible(false);
		updateviewnametf.setVisible(false);
		updateviewauthortf.setVisible(false);
		updateviewpublishertf.setVisible(false);
		updateviewyeartf.setVisible(false);
		
		updateupdatebtn.setVisible(false);
		updatecancelbtn.setVisible(false);
		
		deletenamelb.setVisible(false);
		deletenametf.setVisible(false);
		deletenamebtn.setVisible(false);
		
		updatebtn.setVisible(false);
		deletebtn.setVisible(false);
		

		
		
		revalidate();
		repaint();
	}
	
	
	
	
}
