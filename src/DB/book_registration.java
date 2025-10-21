package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import java.awt.Font;
import java.awt.SystemColor;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.awt.event.ActionEvent;

public class book_registration {

	private JFrame frame;
	private JTextField tfBookNum;
	private JTextField tfTitle;
	private JTextField tfAuthor;
	private JTextField tfPublisher;
	private JTextField tfPrice;
	private JTextField tfRental;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JLabel lblNewLabel_6;
	
	private Connection conn;
	private final DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					book_registration window = new book_registration();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public book_registration() {
		initialize();
		conn = db.init(); // DB연동
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("회원검색");
		frame.setBounds(100, 100, 290, 303);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("도서등록");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBackground(SystemColor.desktop);
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 0, 278, 37);
		frame.getContentPane().add(lblNewLabel);
		lblNewLabel.setOpaque(true);
		
		tfBookNum = new JTextField();
		tfBookNum.setBounds(132, 36, 142, 28);
		frame.getContentPane().add(tfBookNum);
		tfBookNum.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("도서번호");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_1.setBounds(0, 36, 98, 28);
		frame.getContentPane().add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("확인");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 // 텍스트 필드 중 하나라도 비어 있는지 확인
		        if (tfBookNum.getText().trim().isEmpty() || tfTitle.getText().trim().isEmpty() || 
		            tfAuthor.getText().trim().isEmpty() || tfPublisher.getText().trim().isEmpty()
		            || tfPrice.getText().trim().isEmpty() || tfRental.getText().trim().isEmpty()) {
		        	// 만약, 사용자가 이름 필드에 아무것도 입력하지 않았거나, 공백만 입력한 경우
		        	// 텍스트 필드가 비어 있으면 경고 메시지 창을 띄움
		            JOptionPane.showMessageDialog(frame, "모든 항목을 입력하세요.", "입력 오류", JOptionPane.WARNING_MESSAGE);
		        } else {
		        	
		        	// 대여정보 Y나 N만 입력되게 추가
		        	String rentalInfo = tfRental.getText().trim().toUpperCase(); // tfRental 텍스트 필드의 값을 가져와서 공백을 제거한 후 대문자로 변환하여 rentalInfo 변수에 저장
		            if (rentalInfo.equals("Y") || rentalInfo.equals("N")) {
		            	
					try {
						// 주민번호 중복 확인 쿼리 실행
		        		String checkSql = "SELECT COUNT(*) FROM `world[202345042]`.`lib` "
		        				+ "WHERE lib_code = ?";
		        		PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
					
		        		checkPstmt.setString(1, tfBookNum.getText());
		        		ResultSet rs = checkPstmt.executeQuery();
		        		
		        		if(rs.next() && rs.getInt(1) > 0) {
		        			// 쿼리 결과에서 데이터가 존재하고 첫 번째 열의 값이 0보다 큰지 확인
		        			// 중복된 주민번호가 존재하는 경우
		        			JOptionPane.showMessageDialog(frame, "중복된 도서번호가 있습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE); // 중복 메시지 창을 띄움
		        			return;
		        		}					
					
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
	        		
		            // 주민번호가 동일할 경우 실행
		        	try {
						String sql = "INSERT INTO `world[202345042]`.`lib` "
								+ "(lib_code, lib_name, lib_author, lib_publisher, lib_price, lib_state) "
								+ "VALUES(?, ?, ?, ?, ?, ?)"; // sql 쿼리문 정의
						PreparedStatement pstmt = conn.prepareStatement(sql); // 데이터베이스 연결 객체(conn)를 사용하여 PreparedStatement 객체를 생성
						
						pstmt.setString(1, tfBookNum.getText());
						pstmt.setString(2, tfTitle.getText());
						pstmt.setString(3, tfAuthor.getText());
						pstmt.setString(4, tfPublisher.getText());
						pstmt.setString(5, tfPrice.getText());
						pstmt.setString(6, rentalInfo); // 수정된 부분
						
						pstmt.execute();
						pstmt.close();
						
						JOptionPane.showMessageDialog(frame, "입력이 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);
						
						book_management bk_manage = new book_management();
						bk_manage.getFrame().setVisible(true);
						
						frame.setVisible(false); // 기존 화면닫기
						
						
					} catch (SQLException e1) { // SQL 발생 시 처리하기 위한 블록
						e1.printStackTrace(); // 오류 발생 시, 스택 트레이스 출력
					}
		        }
		        	else { // rentalInfo 값이 'Y'나 'N'이 아닌 경우 경고 메시지 출력
		        		JOptionPane.showMessageDialog(frame, "대여정보 항목에는 'Y'나 'N'만 입력할 수 있습니다.", "입력 오류", JOptionPane.WARNING_MESSAGE);
		        		return;
		        	}
		       }
			}
		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton.setBounds(59, 219, 69, 37);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("취소");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_1.setBounds(132, 219, 69, 37);
		frame.getContentPane().add(btnNewButton_1);
		
		tfTitle = new JTextField();
		tfTitle.setColumns(10);
		tfTitle.setBounds(132, 65, 142, 28);
		frame.getContentPane().add(tfTitle);
		
		tfAuthor = new JTextField();
		tfAuthor.setColumns(10);
		tfAuthor.setBounds(132, 94, 142, 28);
		frame.getContentPane().add(tfAuthor);
		
		tfPublisher = new JTextField();
		tfPublisher.setColumns(10);
		tfPublisher.setBounds(132, 123, 142, 28);
		frame.getContentPane().add(tfPublisher);
		
		tfPrice = new JTextField();
		tfPrice.setColumns(10);
		tfPrice.setBounds(132, 152, 142, 28);
		frame.getContentPane().add(tfPrice);
		
		tfRental = new JTextField();
		tfRental.setColumns(10);
		tfRental.setBounds(132, 181, 142, 28);
		frame.getContentPane().add(tfRental);
		
		lblNewLabel_2 = new JLabel("제목");
		lblNewLabel_2.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_2.setBounds(0, 65, 98, 28);
		frame.getContentPane().add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("저자");
		lblNewLabel_3.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_3.setBounds(0, 94, 98, 28);
		frame.getContentPane().add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("출판사");
		lblNewLabel_4.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_4.setBounds(0, 123, 98, 28);
		frame.getContentPane().add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("가격");
		lblNewLabel_5.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_5.setBounds(0, 152, 98, 28);
		frame.getContentPane().add(lblNewLabel_5);
		
		lblNewLabel_6 = new JLabel("대여정보");
		lblNewLabel_6.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_6.setBounds(0, 181, 98, 28);
		frame.getContentPane().add(lblNewLabel_6);
	}

	public JFrame getFrame() {
		return frame;
	}

	
}
