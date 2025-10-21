package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.awt.event.ActionEvent;

public class rental_return {

	private JFrame frame;
	private JTextField tfNum;
	private JTextField tfBookCode;
	private JTextField tfTitle;
	private JTable table;
	private Connection conn;
	
	private final DefaultTableModel tableModel = new DefaultTableModel();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					rental_return window = new rental_return();
					window.frame.setVisible(true);
					window.frame.setLocation(500, 140);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public rental_return() {
	    initialize();
	    conn = db.init();
	}

	public rental_return(Vector<Object> rentalData) {
	    initialize();
	    conn = db.init();
	    addRentalDataToTable(rentalData);
	}
	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("대여/반납");
		frame.setBounds(100, 100, 481, 526);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("회원주민번호");
		lblNewLabel.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel.setBounds(23, 10, 101, 24);
		frame.getContentPane().add(lblNewLabel);
		
		tfNum = new JTextField();
		tfNum.setBounds(123, 10, 116, 24);
		frame.getContentPane().add(tfNum);
		tfNum.setColumns(10);
		
		JButton btnNewButton = new JButton("대여");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rentBook();
			}
		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton.setBounds(244, 10, 61, 24);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("반납");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				returnBook();
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1.setBounds(308, 11, 61, 24);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("취소");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				rental_return_main rental_main = new rental_return_main();
				rental_main.getFrame().setVisible(true);
				rental_main.getFrame().setLocation(370, 55);
				
				frame.setVisible(false);
			}
		});
		btnNewButton_1_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1_1.setBounds(373, 11, 61, 24);
		frame.getContentPane().add(btnNewButton_1_1);
		
		JLabel lblNewLabel_1 = new JLabel("도서번호");
		lblNewLabel_1.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_1.setBounds(49, 44, 61, 24);
		frame.getContentPane().add(lblNewLabel_1);
		
		tfBookCode = new JTextField();
		tfBookCode.setColumns(10);
		tfBookCode.setBounds(111, 44, 116, 24);
		frame.getContentPane().add(tfBookCode);
		
		JLabel lblNewLabel_1_1 = new JLabel("제  목");
		lblNewLabel_1_1.setFont(new Font("굴림", Font.BOLD, 14));
		lblNewLabel_1_1.setBounds(233, 44, 45, 24);
		frame.getContentPane().add(lblNewLabel_1_1);
		
		tfTitle = new JTextField();
		tfTitle.setColumns(10);
		tfTitle.setBounds(277, 44, 116, 24);
		frame.getContentPane().add(tfTitle);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(12, 79, 441, 398);
		frame.getContentPane().add(scrollPane);
		
		table = new JTable(tableModel);
		scrollPane.setViewportView(table);
	}

	public JFrame getFrame() {
		return frame;
	}
	
	private void addRentalDataToTable(Vector<Object> rentalData) {
        Vector<Vector<Object>> data = new Vector<>();
        data.add(rentalData);

        Vector<String> columnNames = new Vector<>();
        columnNames.add("대여번호");
        columnNames.add("회원이름");
        columnNames.add("회원전화");
        columnNames.add("도서이름");
        columnNames.add("도서번호");
        columnNames.add("날짜");

        tableModel.setDataVector(data, columnNames);
    }
	
	private void rentBook() {
	    try {
	        String memberNum = tfNum.getText();
	        String bookCode = tfBookCode.getText();
	        String bookTitle = tfTitle.getText();
	        // 텍스트 필드에서 회원 번호, 도서 번호, 도서 제목을 가져옴.

	        // 1. member와 lib 테이블을 조인하여 필요한 정보를 조회
	        String selectSql = "SELECT m.mb_name, m.mb_phone, l.lib_code, l.lib_name, l.lib_state " +
	                           "FROM `world[202345042]`.`member` m " + "JOIN `world[202345042]`.`lib` l ON l.lib_code = ? AND l.lib_name = ? " +
	                           "WHERE m.mb_num = ?"; // member 테이블과 lib 테이블을 조인
	        										 // FROM 절에서 JOIN 테이블명 ON 조건1 AND 조건2
	        PreparedStatement selectPstmt = conn.prepareStatement(selectSql);
	        selectPstmt.setString(1, bookCode);
	        selectPstmt.setString(2, bookTitle);
	        selectPstmt.setString(3, memberNum);
	        ResultSet rs = selectPstmt.executeQuery(); // 데이터 조회 및 결과 반환

	        // 조회된 정보가 존재하는 경우
	        if (rs.next()) { // 각 행을 이동시킴.
	            String libState = rs.getString("lib_state");

	            // 대여 상태 확인
	            if ("N".equals(libState)) {
	                JOptionPane.showMessageDialog(frame, "대여중인 도서입니다.", "ErrorMessage", JOptionPane.ERROR_MESSAGE);
	                return;
	            }

	            String memName = rs.getString("mb_name");
	            String memPhone = rs.getString("mb_phone");
	            String libCode = rs.getString("lib_code");
	            String libName = rs.getString("lib_name");

	            // 2. rent 테이블에 데이터를 삽입합니다.
	            String insertSql = "INSERT INTO `world[202345042]`.`rent` (mem_name, mem_phone, lib_code, lib_name, rent_date) " +
	                               "VALUES (?, ?, ?, ?, CURDATE())";
	            PreparedStatement insertPstmt = conn.prepareStatement(insertSql);
	            insertPstmt.setString(1, memName);
	            insertPstmt.setString(2, memPhone);
	            insertPstmt.setString(3, libCode);
	            insertPstmt.setString(4, libName);

	            int rowsInserted = insertPstmt.executeUpdate(); // 영향 받은 행 업데이트

	            if (rowsInserted > 0) {
	                // 대여된 도서의 상태를 'N'으로 업데이트
	                String updateLibStateSql = "UPDATE `world[202345042]`.`lib` SET lib_state = 'N' WHERE lib_code = ?"; // WHERE는 조건을 지정하여 특정 행(row), lib_code만 변경
	                PreparedStatement updateLibStatePstmt = conn.prepareStatement(updateLibStateSql);
	                updateLibStatePstmt.setString(1, libCode);
	                updateLibStatePstmt.executeUpdate();
	                updateLibStatePstmt.close();

	                JOptionPane.showMessageDialog(frame, "대여가 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);

	                // 삽입된 데이터를 조회하여 테이블에 추가
	                String getMaxRentNoSql = "SELECT MAX(rent_no) AS rent_no FROM `world[202345042]`.`rent`"; // MAX 함수는 rent_no 열에서 가장 큰 값을 반환
	                PreparedStatement getMaxRentNoPstmt = conn.prepareStatement(getMaxRentNoSql);
	                ResultSet rsMaxRentNo = getMaxRentNoPstmt.executeQuery();

	                if (rsMaxRentNo.next()) {
	                    int rentNo = rsMaxRentNo.getInt("rent_no");

	                    String checkSql = "SELECT * FROM `world[202345042]`.`rent` WHERE rent_no = ?";
	                    PreparedStatement checkPstmt = conn.prepareStatement(checkSql);
	                    checkPstmt.setInt(1, rentNo);
	                    ResultSet rsCheck = checkPstmt.executeQuery();

	                    if (rsCheck.next()) {
	                        Vector<Object> rentalData = new Vector<>();
	                        rentalData.add(rsCheck.getInt("rent_no"));
	                        rentalData.add(rsCheck.getString("mem_name"));
	                        rentalData.add(rsCheck.getString("mem_phone"));
	                        rentalData.add(rsCheck.getString("lib_name"));
	                        rentalData.add(rsCheck.getString("lib_code"));
	                        rentalData.add(rsCheck.getDate("rent_date"));

	                        // rental_return 클래스의 인스턴스를 생성하고 데이터를 전달
	                        rental_return rentalWindow = new rental_return(rentalData);
	                        rentalWindow.getFrame().setVisible(true);
	                        rentalWindow.getFrame().setLocation(500, 140);
	                        
	                        frame.setVisible(false);
	                    }

	                    checkPstmt.close();
	                    rsCheck.close();
	                } else {
	                    JOptionPane.showMessageDialog(frame, "대여에 실패했습니다.", "메시지", JOptionPane.ERROR_MESSAGE);
	                }

	                rsMaxRentNo.close();
	                getMaxRentNoPstmt.close();
	            } else {
	                JOptionPane.showMessageDialog(frame, "대여에 실패했습니다.", "메시지", JOptionPane.ERROR_MESSAGE);
	            }

	            insertPstmt.close();
	        } else {
	            JOptionPane.showMessageDialog(frame, "회원 정보 또는 도서 정보를 찾을 수 없습니다.", "메시지", JOptionPane.ERROR_MESSAGE);
	        }

	        selectPstmt.close();
	        rs.close();
	    } catch (SQLException e1) {
	        e1.printStackTrace();
	    }
	}

    private void returnBook() {
        try {
            String bookCode = tfBookCode.getText();
            
            // 1. rent 테이블에서 해당 도서를 삭제
            String deleteSql = "DELETE FROM `world[202345042]`.`rent` WHERE lib_code = ?";
            PreparedStatement deletePstmt = conn.prepareStatement(deleteSql);
            deletePstmt.setString(1, bookCode);
            int rowsDeleted = deletePstmt.executeUpdate();
            deletePstmt.close();
            
            if (rowsDeleted > 0) {
                // 2. lib 테이블에서 해당 도서의 대여 상태를 'Y'로 업데이트
                String updateSql = "UPDATE `world[202345042]`.`lib` SET lib_state = 'Y' WHERE lib_code = ?";
                PreparedStatement updatePstmt = conn.prepareStatement(updateSql);
                updatePstmt.setString(1, bookCode);
                updatePstmt.executeUpdate();
                updatePstmt.close();
                
                JOptionPane.showMessageDialog(frame, "반납이 완료되었습니다.", "메시지", JOptionPane.INFORMATION_MESSAGE);

                // 3. 테이블에서 해당 도서 삭제
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (tableModel.getValueAt(i, 4).equals(bookCode)) {
                        tableModel.removeRow(i);
                        break;
                    }
                }
            } else {
                JOptionPane.showMessageDialog(frame, "반납에 실패했습니다.", "메시지", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
