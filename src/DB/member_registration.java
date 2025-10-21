package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import com.mysql.cj.jdbc.result.ResultSetMetaData;

import java.awt.Font;
import java.awt.SystemColor;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.awt.event.ActionEvent;

public class member_registration {

	private JFrame frame;
	private JTextField tfName;
	private JTextField tfNum;
	private JTextField tfPhoneNum;
	private JTextField tfAddress;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	
	private Connection conn;
	private final DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					member_registration window = new member_registration();
					window.frame.setVisible(true);
					window.frame.setLocation(650, 230);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public member_registration() {
		initialize();
		conn = db.init(); // DB연동
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("회원검색");
		frame.setBounds(100, 100, 290, 247);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("회원등록");
		lblNewLabel.setForeground(SystemColor.text);
		lblNewLabel.setBackground(SystemColor.desktop);
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 0, 278, 37);
		frame.getContentPane().add(lblNewLabel);
		lblNewLabel.setOpaque(true);
		
		tfName = new JTextField();
		tfName.setBounds(132, 36, 142, 28);
		frame.getContentPane().add(tfName);
		tfName.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("이름 :");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_1.setBounds(0, 36, 98, 28);
		frame.getContentPane().add(lblNewLabel_1);
		
		JButton btnNewButton = new JButton("확인");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				  // 텍스트 필드 중 하나라도 비어 있는지 확인
		        if (tfName.getText().trim().isEmpty() || tfNum.getText().trim().isEmpty() || 
		            tfPhoneNum.getText().trim().isEmpty() || tfAddress.getText().trim().isEmpty()) {
		        	// 만약, 사용자가 이름 필드에 아무것도 입력하지 않았거나, 공백만 입력한 경우
		        	// 텍스트 필드가 비어 있으면 경고 메시지 창을 띄움
		            JOptionPane.showMessageDialog(frame, "모든 항목을 입력하세요.", "입력 오류", JOptionPane.WARNING_MESSAGE);
		        } else {
		        	// 주민번호 중복 확인 쿼리 실행
					try {
						// 주민번호 중복 확인 쿼리 실행
		        		String checkSql = "SELECT COUNT(*) FROM `world[202345042]`.`member` "
		        				+ "WHERE mb_num = ?";
		        		PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
					
		        		checkPstmt.setString(1, tfNum.getText());
		        		ResultSet rs = checkPstmt.executeQuery();
		        		
		        		if(rs.next() && rs.getInt(1) > 0) {
		        			// 쿼리 결과에서 데이터가 존재하고 첫 번째 열의 값이 0보다 큰지 확인
		        			// 중복된 주민번호가 존재하는 경우
		        			JOptionPane.showMessageDialog(frame, "중복된 아이디가 있습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE); // 중복 메시지 창을 띄움
		        			return;
		        		}					
					
					} catch (SQLException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
	        		
		            // 주민번호가 동일할 경우 실행
		        	try {
						String sql = "INSERT INTO `world[202345042]`.`member` "
								+ "(mb_name, mb_num, mb_phone, mb_addr) "
								+ "VALUES(?, ?, ?, ?)"; // sql 쿼리문 정의
						PreparedStatement pstmt = conn.prepareStatement(sql); // 데이터베이스 연결 객체(conn)를 사용하여 PreparedStatement 객체를 생성
						
						pstmt.setString(1, tfName.getText());
						pstmt.setString(2, tfNum.getText());
						pstmt.setString(3, tfPhoneNum.getText());
						pstmt.setString(4, tfAddress.getText());
						
						pstmt.execute();
						pstmt.close();
						
						JOptionPane.showMessageDialog(frame, "처리가 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);
						
						member_list mem_list = new member_list();
						mem_list.getFrame().setVisible(true);
						
						frame.setVisible(false); // 기존 화면닫기
						
						
					} catch (SQLException e1) { // SQL 발생 시 처리하기 위한 블록
						e1.printStackTrace(); // 오류 발생 시, 스택 트레이스 출력
					}
		        }
				
			}
		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton.setBounds(59, 161, 69, 37);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("취소");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				frame.setVisible(false);
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 14));
		btnNewButton_1.setBounds(132, 161, 69, 37);
		frame.getContentPane().add(btnNewButton_1);
		
		tfNum = new JTextField();
		tfNum.setColumns(10);
		tfNum.setBounds(132, 65, 142, 28);
		frame.getContentPane().add(tfNum);
		
		tfPhoneNum = new JTextField();
		tfPhoneNum.setColumns(10);
		tfPhoneNum.setBounds(132, 94, 142, 28);
		frame.getContentPane().add(tfPhoneNum);
		
		tfAddress = new JTextField();
		tfAddress.setColumns(10);
		tfAddress.setBounds(132, 123, 142, 28);
		frame.getContentPane().add(tfAddress);
		
		lblNewLabel_2 = new JLabel("주민번호 :");
		lblNewLabel_2.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_2.setBounds(0, 65, 98, 28);
		frame.getContentPane().add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("연락처 :");
		lblNewLabel_3.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_3.setBounds(0, 94, 98, 28);
		frame.getContentPane().add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("주소 :");
		lblNewLabel_4.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_4.setBounds(0, 123, 98, 28);
		frame.getContentPane().add(lblNewLabel_4);
	}

	public JFrame getFrame() {
		return frame;
	}
	
	private void setTableFromDB(ResultSet rs) throws SQLException {
		ResultSetMetaData metaData = (ResultSetMetaData) rs.getMetaData(); // ResultSet 메타데이터를 가져옴.
		
		int cnt = metaData.getColumnCount(); // ResultSet의 컬럼 수를 가져옴.
		Vector<String> columnNames = new Vector<String>(); // 컬럼 이름을 저장할 벡터를 생성함.
		
		for(int i =1; i<=cnt; i++) { // ResultSet의 각 컬럼 이름을 벡터에 추가함. 1부터 **
			columnNames.add(metaData.getColumnName(i));
		}
		
		/* for(String column : columnNames) {
			System.out.println(column);
		} 디버깅용 */
		
		Vector<Vector<Object>> data = new Vector<Vector<Object>>(); // 데이터 행을 저장할 벡터를 생성함.
		while(rs.next()) {
			Vector<Object> row = new Vector<Object>(); // 하나의 행을 저장할 벡터를 생성함
			for(int i = 1; i <= cnt; i++) {  // 각 컬럼의 데이터를 읽어와 행 벡터에 추가함.
				row.add(rs.getObject(i));
			}
			data.add(row); // 행 벡터를 데이터 벡터에 추가함.
				
		}
		
		tableModel.setDataVector(data, columnNames);  // 읽어온 데이터와 컬럼 이름을 테이블 모델에 설정함.
	}
}
