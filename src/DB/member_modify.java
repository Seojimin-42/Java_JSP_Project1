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

import javax.security.auth.Refreshable;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.awt.event.ActionEvent;

public class member_modify {

	private JFrame frame;
	private JTextField tfName;
	private JTextField tfNum2;
	private JTextField tfPhoneNum;
	private JTextField tfAddress;
	private JTextField tfNum1;
	
	private Connection conn;
	private final DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					member_modify window = new member_modify();
					window.frame.setVisible(true);
					window.frame.setLocation(570, 270);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public member_modify() {
		initialize();
		conn = db.init(); // DB연동
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(SystemColor.menu);
		frame.setTitle("회원정보 수정");
		frame.setBounds(100, 100, 379, 235);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("이름 :");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1.setBounds(0, 42, 57, 25);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("주민번호 :");
		lblNewLabel_1_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1.setBounds(0, 69, 82, 25);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("연락처 :");
		lblNewLabel_1_1_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1_1.setBounds(0, 95, 82, 25);
		frame.getContentPane().add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("주소 :");
		lblNewLabel_1_1_1_1.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1_1_1.setBounds(0, 122, 82, 25);
		frame.getContentPane().add(lblNewLabel_1_1_1_1);
		
		JButton btnNewButton = new JButton("수정");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String sql = "UPDATE `world[202345042]`.`member` "
							+ "SET mb_name=?, mb_phone=?, mb_addr=? "
							+ "WHERE mb_num=? "; 
					PreparedStatement pstmt = conn.prepareStatement(sql); // 데이터베이스 연결 객체(conn)를 사용하여 PreparedStatement 객체를 생성
					
					pstmt.setString(1, tfName.getText()); // 위에 sql에 따라 순서대로 해야됨.
		            pstmt.setString(2, tfPhoneNum.getText());
		            pstmt.setString(3, tfAddress.getText());
		            pstmt.setString(4, tfNum2.getText());
					
					pstmt.executeUpdate();
					pstmt.close();
					
					JOptionPane.showMessageDialog(frame, "처리가 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);
					
					member_list mem_list = new member_list();
					mem_list.getFrame().setVisible(true);
					
					frame.setVisible(false); // 기존 화면닫기
					
					
				} catch (SQLException e1) { // SQL 발생 시 처리하기 위한 블록
					e1.printStackTrace(); // 오류 발생 시, 스택 트레이스 출력
				}
	        }
		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton.setBounds(88, 157, 76, 32);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("돌아가기");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_1.setBounds(170, 157, 115, 32);
		frame.getContentPane().add(btnNewButton_1);
		
		tfName = new JTextField();
		tfName.setBounds(147, 42, 216, 25);
		frame.getContentPane().add(tfName);
		tfName.setColumns(10);
		
		tfNum2 = new JTextField();
		tfNum2.setColumns(10);
		tfNum2.setBounds(147, 69, 216, 25);
		frame.getContentPane().add(tfNum2);
		
		tfPhoneNum = new JTextField();
		tfPhoneNum.setColumns(10);
		tfPhoneNum.setBounds(147, 96, 216, 25);
		frame.getContentPane().add(tfPhoneNum);
		
		tfAddress = new JTextField();
		tfAddress.setColumns(10);
		tfAddress.setBounds(147, 123, 216, 25);
		frame.getContentPane().add(tfAddress);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("회원 주민번호 :");
		lblNewLabel_1_1_2.setFont(new Font("굴림", Font.BOLD, 16));
		lblNewLabel_1_1_2.setBounds(12, 10, 123, 25);
		frame.getContentPane().add(lblNewLabel_1_1_2);
		
		tfNum1 = new JTextField();
		tfNum1.setColumns(10);
		tfNum1.setBounds(131, 11, 140, 21);
		frame.getContentPane().add(tfNum1);
		
		JButton btnNewButton_2 = new JButton("검색");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    String checkSql = "SELECT * FROM `world[202345042]`.`member` WHERE mb_num = ?";
                    PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
                    checkPstmt.setString(1, tfNum1.getText());
                    ResultSet rs = checkPstmt.executeQuery();

                    if(rs.next()) { // 검색 결과가 DB에 존재하는 경우
                    	tfName.setText(rs.getString("mb_name")); // db 이름있는 걸로 해야함. 오류 수정
                        tfNum2.setText(rs.getString("mb_num"));
                        tfPhoneNum.setText(rs.getString("mb_phone")); 
                        tfAddress.setText(rs.getString("mb_addr")); 
                    } else {
                        JOptionPane.showMessageDialog(frame, "회원주민번호 불일치", "메시지", JOptionPane.ERROR_MESSAGE);
                    }
                    
                    checkPstmt.close();
                    rs.close();

                } catch (SQLException e1) {
                    e1.printStackTrace();
                }
            }
		});
		btnNewButton_2.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_2.setBounds(279, 7, 76, 32);
		frame.getContentPane().add(btnNewButton_2);
	}

	public JFrame getFrame() {
		return frame;
	}
	
}
