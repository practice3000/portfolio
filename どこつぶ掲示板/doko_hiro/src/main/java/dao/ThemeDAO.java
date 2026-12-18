package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Theme;

public class ThemeDAO {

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

	// 有効なテーマを、投稿数つきで取得
	public List<Theme> findAll() {
		List<Theme> list = new ArrayList<>();
		String sql = "SELECT T.ID, T.NAME, T.DESCRIPTION, "
				+ "(SELECT COUNT(*) FROM MUTTER M WHERE M.THEME_ID = T.ID AND M.DELETED = FALSE) AS POST_COUNT "
				+ "FROM THEMES T WHERE T.DELETED = FALSE ORDER BY T.ID";

		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				list.add(new Theme(
						rs.getInt("ID"),
						rs.getString("NAME"),
						rs.getString("DESCRIPTION"),
						rs.getInt("POST_COUNT")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	// テーマを1件取得(無効なテーマ・存在しないIDは null)
	public Theme findById(int id) {
		String sql = "SELECT ID, NAME, DESCRIPTION FROM THEMES WHERE ID = ? AND DELETED = FALSE";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return new Theme(rs.getInt("ID"), rs.getString("NAME"),
							rs.getString("DESCRIPTION"), 0);
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	// 同じ名前の有効なテーマがあるか
	public boolean existsByName(String name) {
		String sql = "SELECT COUNT(*) FROM THEMES WHERE NAME = ? AND DELETED = FALSE";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, name);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() && rs.getInt(1) > 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return true; // 失敗時は「ある」扱いにして、登録を止める
		}
	}

	// テーマを追加
	public boolean create(String name, String description) {
		String sql = "INSERT INTO THEMES(NAME, DESCRIPTION) VALUES(?, ?)";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, name);
			ps.setString(2, description);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}