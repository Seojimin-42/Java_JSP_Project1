package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import com.mysql.cj.jdbc.result.ResultSetMetaData;

import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.awt.event.ActionEvent;

public class rental_return_main {

	private JFrame frame;
	private JTable table;
	private Connection conn;
	
	private JTextField tfTitle1;
	private JTextField tfBookNum;
	private JTextField tfTitle2;
	private JTextField tfAuthor;
	private JTextField tfPrice;
	private JTextField tfPublisher;
	private JTextField tfRental;
	
	private final DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					rental_return_main window = new rental_return_main();
					window.frame.setVisible(true);
					window.frame.setLocation(370, 55);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public rental_return_main() {
		initialize();
		conn = db.init();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("도서대여/반납");
		frame.setBounds(100, 100, 849, 717);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 239, 833, 439);
		frame.getContentPane().add(scrollPane);
		
		table = new JTable(tableModel);
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel = new JLabel("도서명");
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 15));
		lblNewLabel.setBounds(239, 9, 47, 25);
		frame.getContentPane().add(lblNewLabel);
		
		tfTitle1 = new JTextField();
		tfTitle1.setBounds(298, 8, 166, 27);
		frame.getContentPane().add(tfTitle1);
		tfTitle1.setColumns(10);
		
		JButton btnNewButton = new JButton("검색");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    String checkSql = "SELECT * FROM `world[202345042]`.`lib` WHERE lib_name = ?";
                    PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
                    checkPstmt.setString(1, tfTitle1.getText());
                    ResultSet rs = checkPstmt.executeQuery();

                    if(rs.next()) { // 검색 결과가 DB에 존재하는 경우
                    	tfBookNum.setText(rs.getString("lib_code")); // db 이름있는 걸로 해야함. 오류 수정
                    	tfTitle2.setText(rs.getString("lib_name"));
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
		btnNewButton.setBounds(471, 4, 62, 35);
		frame.getContentPane().add(btnNewButton);
		
		JLabel lblNewLabel_1 = new JLabel("도서번호");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 15));
		lblNewLabel_1.setBounds(89, 50, 68, 25);
		frame.getContentPane().add(lblNewLabel_1);
		
		tfBookNum = new JTextField();
		tfBookNum.setColumns(10);
		tfBookNum.setBounds(158, 50, 166, 27);
		frame.getContentPane().add(tfBookNum);
		
		JLabel lblNewLabel_1_1 = new JLabel("제   목");
		lblNewLabel_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1.setFont(new Font("굴림", Font.BOLD, 15));
		lblNewLabel_1_1.setBounds(471, 51, 78, 25);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		tfTitle2 = new JTextField();
		tfTitle2.setColumns(10);
		tfTitle2.setBounds(540, 50, 166, 27);
		frame.getContentPane().add(tfTitle2);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("저   자");
		lblNewLabel_1_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1_1.setFont(new Font("굴림", Font.BOLD, 15));
		lblNewLabel_1_1_1.setBounds(79, 85, 78, 25);
		frame.getContentPane().add(lblNewLabel_1_1_1);
		
		tfAuthor = new JTextField();
		tfAuthor.setColumns(10);
		tfAuthor.setBounds(158, 85, 166, 27);
		frame.getContentPane().add(tfAuthor);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("가   격");
		lblNewLabel_1_1_1_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1_1_1.setFont(new Font("굴림", Font.BOLD, 15));
		lblNewLabel_1_1_1_1.setBounds(79, 121, 78, 25);
		frame.getContentPane().add(lblNewLabel_1_1_1_1);
		
		tfPrice = new JTextField();
		tfPrice.setColumns(10);
		tfPrice.setBounds(158, 120, 166, 27);
		frame.getContentPane().add(tfPrice);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("출 판 사");
		lblNewLabel_1_1_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1_1_2.setFont(new Font("굴림", Font.BOLD, 15));
		lblNewLabel_1_1_2.setBounds(471, 90, 78, 25);
		frame.getContentPane().add(lblNewLabel_1_1_2);
		
		tfPublisher = new JTextField();
		tfPublisher.setColumns(10);
		tfPublisher.setBounds(550, 87, 156, 27);
		frame.getContentPane().add(tfPublisher);
		
		JLabel lblNewLabel_1_2 = new JLabel("대출여부");
		lblNewLabel_1_2.setFont(new Font("굴림", Font.BOLD, 15));
		lblNewLabel_1_2.setBounds(481, 126, 68, 25);
		frame.getContentPane().add(lblNewLabel_1_2);
		
		tfRental = new JTextField();
		tfRental.setColumns(10);
		tfRental.setBounds(550, 123, 156, 27);
		frame.getContentPane().add(tfRental);
		
		JButton btnNewButton_1 = new JButton("대여/반납");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rental_return rtl_rtn = new rental_return();
				rtl_rtn.getFrame().setVisible(true);
				rtl_rtn.getFrame().setLocation(500, 140);
				
				frame.setVisible(false);
				
			}
		});
		btnNewButton_1.setBounds(12, 167, 99, 35);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("초기화");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				// 테이블 모델의 모든 행을 제거하여 테이블을 초기화
				tableModel.setRowCount(0);
			}
		});
		btnNewButton_1_1.setFont(new Font("굴림", Font.BOLD, 10));
		btnNewButton_1_1.setBounds(117, 167, 68, 35);
		frame.getContentPane().add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("새로고침");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
		            // 대여 상태가 "N"인 도서 목록을 조회하여 테이블에 표시
		            String selectSql = "SELECT * FROM `world[202345042]`.`lib`";
		            PreparedStatement selectPstmt = conn.prepareStatement(selectSql);
		            ResultSet rs = selectPstmt.executeQuery();

		            setTableFromDB(rs);

		            selectPstmt.close();
		            rs.close();
		        } catch (SQLException e1) {
		            e1.printStackTrace();
		        }
			}
		});
		btnNewButton_1_1_1.setBounds(193, 167, 92, 35);
		frame.getContentPane().add(btnNewButton_1_1_1);
		
		JButton btnNewButton_1_1_1_1 = new JButton("돌아가기");
		btnNewButton_1_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Main main = new Main();
				main.getFrame().setVisible(true);
				main.getFrame().setLocation(270, 45);
				
				frame.setVisible(false); // 현재 창 닫기
			}
		});
		btnNewButton_1_1_1_1.setBounds(293, 167, 92, 35);
		frame.getContentPane().add(btnNewButton_1_1_1_1);
	}

	public JFrame getFrame() {
		return frame;
	}
	
	private void setTableFromDB(ResultSet rs) throws SQLException {
		
		Vector<String> columnNames = new Vector<String>();
		columnNames.add("도서번호");
        columnNames.add("제목"); 
        columnNames.add("저자"); 
        columnNames.add("출판사"); 
        columnNames.add("가격"); 
        columnNames.add("대출여부"); // 1행 한글로 수정
		
		/* for(String column : columnNames) {
			System.out.println(column);
		} */
		
		Vector<Vector<Object>> data = new Vector<Vector<Object>>();
		 while (rs.next()) {
		        Vector<Object> row = new Vector<Object>();
		        row.add(rs.getObject("lib_code")); 
		        row.add(rs.getObject("lib_name"));
		        row.add(rs.getObject("lib_author"));
		        row.add(rs.getObject("lib_publisher"));
		        row.add(rs.getObject("lib_price"));
		        row.add(rs.getObject("lib_state"));
		        data.add(row);
		    }
		
		tableModel.setDataVector(data, columnNames); 
	}
	
	public rental_return_main(Vector<Object> rentalData) {
		initialize();  // GUI 요소들을 초기화하는 메서드 호출
		conn = db.init(); // DB연동을 여기서 초기화

        if (!rentalData.isEmpty()) { // 전달된 데이터가 비어 있지 않은지 확인
            Vector<Vector<Object>> data = new Vector<>(); // 행 데이터를 저장할 벡터 생성
            data.add(rentalData); // 검색된 회원 데이터를 행 데이터 벡터에 추가

            Vector<String> columnNames = new Vector<>(); // 열 이름을 저장할 벡터 생성
            columnNames.add("대여번호"); // 열 이름 "대여번호" 추가
            columnNames.add("회원이름"); // 열 이름 "회원이름" 추가
            columnNames.add("회원전화"); // 열 이름 "회원전화" 추가
            columnNames.add("도서이름"); // 열 이름 "도서이름" 추가
            columnNames.add("도서번호"); // 열 이름 "도서번호" 추가
            columnNames.add("날짜"); // 열 이름 "날짜" 추가

            tableModel.setDataVector(data, columnNames); // 테이블 모델에 데이터와 열 이름 설정
        }
    }
}
