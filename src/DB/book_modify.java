package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import java.awt.SystemColor;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class book_modify {

	private JFrame frame;
	private JTextField tfBookNum2;
	private JTextField tfTitle;
	private JTextField tfAuthor;
	private JTextField tfPublisher;
	private JTextField tfBookNum1;
	private JTextField tfPrice;
	private JTextField tfRental;
	private Connection conn;
	
	private final DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					book_modify window = new book_modify();
					window.frame.setVisible(true);
					window.frame.setLocation(580, 240);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public book_modify() {
		initialize();
		conn = db.init(); 
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(SystemColor.menu);
		frame.setTitle("도서정보 수정");
		frame.setBounds(100, 100, 379, 291);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("도서번호");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1.setBounds(0, 42, 76, 25);
		frame.getContentPane().add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("수정");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String sql = "UPDATE `world[202345042]`.`lib` "
							+ "SET lib_name=?, lib_author=?, lib_publisher=?, lib_price=?, lib_state=? "
							+ "WHERE lib_code=? "; 
					PreparedStatement pstmt = conn.prepareStatement(sql); // 데이터베이스 연결 객체(conn)를 사용하여 PreparedStatement 객체를 생성
					
					pstmt.setString(1, tfTitle.getText()); // 위에 sql에 따라 순서대로 해야됨.
		            pstmt.setString(2, tfAuthor.getText());
		            pstmt.setString(3, tfPublisher.getText());
		            pstmt.setString(4, tfPrice.getText());
		            pstmt.setString(5, tfRental.getText());
		            pstmt.setString(6, tfBookNum2.getText());
					
					pstmt.executeUpdate();
					pstmt.close();
					
					JOptionPane.showMessageDialog(frame, "처리가 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);
					
					book_management bk_manage = new book_management();
					bk_manage.getFrame().setVisible(true);
					
					frame.setVisible(false); // 기존 화면닫기
					
				} catch (SQLException e1) { // SQL 발생 시 처리하기 위한 블록
					e1.printStackTrace(); // 오류 발생 시, 스택 트레이스 출력
				}
	        }
		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton.setBounds(87, 213, 76, 32);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("돌아가기");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_1.setBounds(169, 213, 115, 32);
		frame.getContentPane().add(btnNewButton_1);
		
		tfBookNum2 = new JTextField();
		tfBookNum2.setBounds(147, 42, 216, 25);
		frame.getContentPane().add(tfBookNum2);
		tfBookNum2.setColumns(10);
		
		tfTitle = new JTextField();
		tfTitle.setColumns(10);
		tfTitle.setBounds(147, 69, 216, 25);
		frame.getContentPane().add(tfTitle);
		
		tfAuthor = new JTextField();
		tfAuthor.setColumns(10);
		tfAuthor.setBounds(147, 96, 216, 25);
		frame.getContentPane().add(tfAuthor);
		
		tfPublisher = new JTextField();
		tfPublisher.setColumns(10);
		tfPublisher.setBounds(147, 123, 216, 25);
		frame.getContentPane().add(tfPublisher);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("도서번호 :");
		lblNewLabel_1_1_2.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1_2.setBounds(22, 10, 93, 25);
		frame.getContentPane().add(lblNewLabel_1_1_2);
		
		tfBookNum1 = new JTextField();
		tfBookNum1.setColumns(10);
		tfBookNum1.setBounds(110, 10, 144, 22);
		frame.getContentPane().add(tfBookNum1);
		
		JButton btnNewButton_2 = new JButton("검색");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    String checkSql = "SELECT * FROM `world[202345042]`.`lib` WHERE lib_code = ?";
                    PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
                    checkPstmt.setString(1, tfBookNum1.getText());
                    ResultSet rs = checkPstmt.executeQuery();

                    if(rs.next()) { // 검색 결과가 DB에 존재하는 경우
                    	tfBookNum2.setText(rs.getString("lib_code")); // db 이름있는 걸로 해야함. 오류 수정
                        tfTitle.setText(rs.getString("lib_name"));
                        tfAuthor.setText(rs.getString("lib_author")); 
                        tfPublisher.setText(rs.getString("lib_publisher"));
                        tfPrice.setText(rs.getString("lib_price"));
                        tfRental.setText(rs.getString("lib_state"));
                    } else {
                        JOptionPane.showMessageDialog(frame, "도서번호 불일치", "메시지", JOptionPane.ERROR_MESSAGE);
                    }
                    
                    checkPstmt.close();
                    rs.close();

                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
		});
		btnNewButton_2.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_2.setBounds(261, 7, 76, 32);
		frame.getContentPane().add(btnNewButton_2);
		
		tfPrice = new JTextField();
		tfPrice.setColumns(10);
		tfPrice.setBounds(147, 151, 216, 25);
		frame.getContentPane().add(tfPrice);
		
		tfRental = new JTextField();
		tfRental.setColumns(10);
		tfRental.setBounds(147, 178, 216, 25);
		frame.getContentPane().add(tfRental);
		
		JLabel lblNewLabel_1_1 = new JLabel("제목");
		lblNewLabel_1_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1.setBounds(0, 69, 76, 25);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("저자");
		lblNewLabel_1_1_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1_1.setBounds(0, 96, 76, 25);
		frame.getContentPane().add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("출판사");
		lblNewLabel_1_1_1_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1_1_1.setBounds(0, 123, 76, 25);
		frame.getContentPane().add(lblNewLabel_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel("가격");
		lblNewLabel_1_1_1_1_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1_1_1_1.setBounds(0, 151, 76, 25);
		frame.getContentPane().add(lblNewLabel_1_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1_1 = new JLabel("대여여부");
		lblNewLabel_1_1_1_1_1_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1_1_1_1_1.setBounds(0, 178, 76, 25);
		frame.getContentPane().add(lblNewLabel_1_1_1_1_1_1);
	}

	public JFrame getFrame() {
		return frame;
	}
	
	
}
