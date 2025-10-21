package DB;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;

import com.mysql.cj.jdbc.result.ResultSetMetaData;

import javax.swing.border.EtchedBorder;
import java.awt.Color;
import java.awt.SystemColor;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;
import java.awt.event.ActionEvent;

public class book_management {

	private JFrame frame;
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
					book_management window = new book_management();
					window.frame.setVisible(true);
					window.frame.setLocation(500, 90);
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public book_management() {
		initialize();
		conn = db.init();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setTitle("도서관리");
		frame.setBounds(100, 100, 492, 526);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("새로고침");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String sql = "SELECT * FROM lib";
					PreparedStatement pstmt = conn.prepareStatement(sql);
					ResultSet rs = pstmt.executeQuery();
					
					setTableFromDB(rs);
					
					pstmt.close();
					rs.close();
					
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
				
			}
		});
		btnNewButton.setFont(new Font("굴림", Font.BOLD, 11));
		btnNewButton.setBounds(22, 10, 81, 31);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("등록");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				book_registration bk_rgs = new book_registration();
				bk_rgs.getFrame().setVisible(true);
				bk_rgs.getFrame().setLocation(650, 230);
				
				frame.setVisible(false);
			}
		});
		btnNewButton_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1.setBounds(106, 10, 63, 31);
		frame.getContentPane().add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("조회");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				book_search bk_sch = new book_search();
				bk_sch.getFrame().setVisible(true);
				bk_sch.getFrame().setLocation(595, 250);
				
				frame.setVisible(false);
				
			}
		});
		btnNewButton_1_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1_1.setBounds(172, 10, 63, 31);
		frame.getContentPane().add(btnNewButton_1_1);
		
		JButton btnNewButton_1_1_1 = new JButton("수정");
		btnNewButton_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				book_modify bk_mod = new book_modify();
				bk_mod.getFrame().setVisible(true);
				bk_mod.getFrame().setLocation(580, 240);
				
				frame.setVisible(false);
				
			}
		});
		btnNewButton_1_1_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1_1_1.setBounds(239, 10, 63, 31);
		frame.getContentPane().add(btnNewButton_1_1_1);
		
		JButton btnNewButton_1_1_1_1 = new JButton("삭제");
		btnNewButton_1_1_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				book_delete bk_del = new book_delete();
				bk_del.getFrame().setVisible(true);
				bk_del.getFrame().setLocation(600, 270);
				
				frame.setVisible(false);
				
			}
		});
		btnNewButton_1_1_1_1.setFont(new Font("굴림", Font.BOLD, 12));
		btnNewButton_1_1_1_1.setBounds(305, 10, 63, 31);
		frame.getContentPane().add(btnNewButton_1_1_1_1);
		
		JButton btnNewButton_2 = new JButton("돌아가기");
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Main main = new Main();
				main.getFrame().setVisible(true);
				main.getFrame().setLocation(270, 45);
				
				frame.setVisible(false); // 현재 창 닫기
			}
		});
		btnNewButton_2.setFont(new Font("굴림", Font.BOLD, 11));
		btnNewButton_2.setBounds(371, 10, 81, 31);
		frame.getContentPane().add(btnNewButton_2);
		
		JPanel panel = new JPanel();
		panel.setToolTipText("");
		panel.setBorder(new TitledBorder(new EtchedBorder(EtchedBorder.LOWERED, new Color(255, 255, 255), new Color(160, 160, 160)), "\uB3C4\uC11C\uBAA9\uB85D", TitledBorder.LEADING, TitledBorder.TOP, null, SystemColor.desktop));
		panel.setBounds(0, 48, 476, 435);
		frame.getContentPane().add(panel);
		
		JScrollPane scrollPane = new JScrollPane();
		panel.add(scrollPane);
		
		table = new JTable(tableModel);
		scrollPane.setViewportView(table);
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
		
		int cnt = columnNames.size();
		
		/* for(String column : columnNames) {
			System.out.println(column);
		} */
		
		Vector<Vector<Object>> data = new Vector<Vector<Object>>();
		while(rs.next()) {
			Vector<Object> row = new Vector<Object>();
			for(int i = 1; i <= cnt; i++) {
				row.add(rs.getObject(i));
			}
			data.add(row);
				
		}
		
		tableModel.setDataVector(data, columnNames); 
	}
	
	public book_management(Vector<Object> libraryData) { // member_list 생성자, 검색된 회원 데이터를 인자로 받음
		initialize();  // GUI 요소들을 초기화하는 메서드 호출
		conn = db.init(); // DB연동을 여기서 초기화

        if (!libraryData.isEmpty()) { // 전달된 데이터가 비어 있지 않은지 확인
            Vector<Vector<Object>> data = new Vector<>(); // 행 데이터를 저장할 벡터 생성
            data.add(libraryData); // 검색된 회원 데이터를 행 데이터 벡터에 추가

            Vector<String> columnNames = new Vector<>(); // 열 이름을 저장할 벡터 생성
            columnNames.add("도서번호"); // 열 이름 "도서번호" 추가
            columnNames.add("제목"); // 열 이름 "제목" 추가
            columnNames.add("저자"); // 열 이름 "저자" 추가
            columnNames.add("출판사"); // 열 이름 "출판사" 추가
            columnNames.add("가격"); // 열 이름 "가격" 추가
            columnNames.add("대출여부"); // 열 이름 "대출여부" 추가

            tableModel.setDataVector(data, columnNames); // 테이블 모델에 데이터와 열 이름 설정
        }
    }
	
}
