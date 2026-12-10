
package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Comment;

public class CommentDAO {

	private final String JDBC_URL = "jdbc:h2:tcp://localhost/~/doko_hiro";
	private final String DB_USER = "sa";
	private final String DB_PASS = "";

	static {
		try {
			Class.forName("org.h2.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバが見つかりません。");
		}
	}

	// 指定テーマのコメントを、投稿ID(MUTTER_ID)ごとにまとめて取得
	public Map<Integer, List<Comment>> findByTheme(int themeId) {
		Map<Integer, List<Comment>> map = new HashMap<>();
		String sql = "SELECT C.ID, C.MUTTER_ID, C.USERID, C.NAME, C.TEXT, C.CREATED_AT "
				+ "FROM COMMENTS C JOIN MUTTER M ON C.MUTTER_ID = M.ID "
				+ "WHERE M.THEME_ID = ? AND M.DELETED = FALSE AND C.DELETED = FALSE "
				+ "ORDER BY C.ID";
		SimpleDateFormat fmt = new SimpleDateFormat("yyyy/MM/dd HH:mm");

		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, themeId);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					Comment c = new Comment(
							rs.getInt("ID"),
							rs.getInt("MUTTER_ID"),
							rs.getString("USERID"),
							rs.getString("NAME"),
							rs.getString("TEXT"),
							rs.getTimestamp("CREATED_AT") == null
									? "" : fmt.format(rs.getTimestamp("CREATED_AT")));
					map.computeIfAbsent(c.getMutterId(), k -> new ArrayList<>()).add(c);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return map;
	}

	// コメント先の投稿が存在して、削除されていないか
	public boolean existsMutter(int mutterId) {
		String sql = "SELECT COUNT(*) FROM MUTTER WHERE ID = ? AND DELETED = FALSE";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, mutterId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() && rs.getInt(1) > 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// コメントの追加
	public boolean create(int mutterId, String userId, String userName, String text) {
		String sql = "INSERT INTO COMMENTS(MUTTER_ID, USERID, NAME, TEXT, CREATED_AT) "
				+ "VALUES(?, ?, ?, ?, CURRENT_TIMESTAMP)";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, mutterId);
			ps.setString(2, userId);
			ps.setString(3, userName);
			ps.setString(4, text);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// コメントの削除(無効フラグ)。管理者は誰のコメントでも、一般ユーザーは自分のだけ
	public boolean delete(int id, String userId, boolean isAdmin) {
		String sql = isAdmin
				? "UPDATE COMMENTS SET DELETED = TRUE WHERE ID = ?"
				: "UPDATE COMMENTS SET DELETED = TRUE WHERE ID = ? AND USERID = ?";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			if (!isAdmin) {
				ps.setString(2, userId);
			}
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}
