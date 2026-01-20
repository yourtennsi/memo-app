package dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.MemoContent;

public class MemoContentDAO {
	private final String JDBC_URL="jdbc:h2:tcp://localhost/~/Memo";
	private final String DB_USER="sa";
	private final String DB_PASS="";

public boolean MemoRegister(MemoContent memo) {
//	ドライバーの読み込み
	try {
		Class.forName("org.h2.Driver");
	}catch(ClassNotFoundException e) {
		throw new IllegalStateException("JDBCドライバーを読み込めませんでした");
	}

//	データベースの接続
	try(Connection conn=DriverManager.getConnection(JDBC_URL,DB_USER,DB_PASS)){
		String sql="insert into MEMO_CONTENT(USER_ID,TITLE,MEMO) values(?,?,?)";

	PreparedStatement pStmt=conn.prepareStatement(sql);
	pStmt.setString(1, memo.getUserId());
	pStmt.setString(2, memo.getTitle());
	pStmt.setString(3, memo.getMemo());

	int result=pStmt.executeUpdate();

	if(result!=1) {
		return false;
	}
	}catch(SQLException e) {
		e.printStackTrace();
		return false;
	}
	return true;
	}

	public List<MemoContent> DisplayMemo(String userId){
		List<MemoContent>memoList=new ArrayList<>();

//		ドライバーの読みこみ
		try {
			Class.forName("org.h2.Driver");
		}catch(ClassNotFoundException e) {
			throw new IllegalStateException("ドライバを読み込めませんでした");
		}
//		データベースの接続
		try(Connection conn=DriverManager.getConnection(JDBC_URL,DB_USER,DB_PASS)){
//			sql文の準備
			String sql="select USER_ID,TITLE,MEMO from MEMO_CONTENT where USER_ID=?";
				PreparedStatement pStmt=conn.prepareStatement(sql);
				pStmt.setString(1,userId );
				ResultSet rs=pStmt.executeQuery();

				while(rs.next()) {
					String userid=rs.getString("USER_ID");
					String title=rs.getString("TITLE");
					String memo=rs.getString("MEMO");
					MemoContent memocontent=new MemoContent(userid,title,memo);
					memoList.add(memocontent);
				}

		}catch(SQLException e) {
			e.printStackTrace();
			return null;
		}
		return memoList;
	}









}
