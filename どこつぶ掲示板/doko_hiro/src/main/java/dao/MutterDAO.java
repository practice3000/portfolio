package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import model.Mutter;

public class MutterDAO {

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

	// 【一覧】指定したテーマの投稿を取得(いいね数と「自分がいいね済みか」も一緒に)
	public List<Mutter> findAll(String loginUserId, int themeId) {
		List<Mutter> mutterList = new ArrayList<>();

		String sql = "SELECT M.ID, M.USERID, M.NAME, M.TITLE, M.TEXT, M.CREATED_AT, "
				+ "(SELECT COUNT(*) FROM LIKES L WHERE L.MUTTER_ID = M.ID) AS LIKE_COUNT, "
				+ "(SELECT COUNT(*) FROM LIKES L WHERE L.MUTTER_ID = M.ID AND L.USERID = ?) AS MY_LIKE "
				+ "FROM MUTTER M WHERE M.DELETED = FALSE AND M.THEME_ID = ? ORDER BY M.ID DESC";
		SimpleDateFormat fmt = new SimpleDateFormat("yyyy/MM/dd HH:mm");

		try (Connection conn = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement pStmt = conn.prepareStatement(sql)) {

			pStmt.setString(1, loginUserId);
			pStmt.setInt(2, themeId);

			try (ResultSet rs = pStmt.executeQuery()) {
				while (rs.next()) {
					String created = rs.getTimestamp("CREATED_AT") == null
							? ""
							: fmt.format(rs.getTimestamp("CREATED_AT"));

					mutterList.add(new Mutter(
							rs.getInt("ID"),
							rs.getString("USERID"),
							rs.getString("NAME"),
							rs.getString("TITLE"),
							rs.getString("TEXT"),
							created,
							rs.getInt("LIKE_COUNT"),
							rs.getInt("MY_LIKE") > 0));
				}
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return mutterList;
	}

	// 【新規投稿】投稿者ID・名前・件名・本文・テーマ番号・投稿日時を保存
	public boolean create(Mutter mutter) {
		String sql = "INSERT INTO MUTTER(USERID, NAME, TITLE, TEXT, THEME_ID, CREATED_AT) "
				+ "VALUES(?, ?, ?, ?, ?, CURRENT_TIMESTAMP)";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, mutter.getUserId());
			ps.setString(2, mutter.getUserName());
			ps.setString(3, mutter.getTitle());
			ps.setString(4, mutter.getText());
			ps.setInt(5, mutter.getThemeId());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// 【管理者画面投稿の修正】WHERE に USERID を入れて、自分の投稿だけ更新できるようにする
	public boolean update(int id, String userId, String title, String text) {
		String sql = "UPDATE MUTTER SET TITLE = ?, TEXT = ? "
				+ "WHERE ID = ? AND USERID = ? AND DELETED = FALSE";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, title);
			ps.setString(2, text);
			ps.setInt(3, id);
			ps.setString(4, userId);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// 【削除】DELETE せず、無効フラグを立てるだけ(自分の投稿のみ)
	public boolean delete(int id, String userId) {
		String sql = "UPDATE MUTTER SET DELETED = TRUE WHERE ID = ? AND USERID = ?";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ps.setString(2, userId);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// 【いいね】トグル。戻り値:いいね状態になったら true、取り消したら false
	public boolean toggleLike(int mutterId, String userId) {
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS)) {
			try (PreparedStatement ps = con.prepareStatement(
					"DELETE FROM LIKES WHERE MUTTER_ID = ? AND USERID = ?")) {
				ps.setInt(1, mutterId);
				ps.setString(2, userId);
				if (ps.executeUpdate() > 0) {
					return false; // 既にいいね済みだったので取り消した
				}
			}
			try (PreparedStatement ps = con.prepareStatement(
					"INSERT INTO LIKES(MUTTER_ID, USERID) VALUES(?, ?)")) {
				ps.setInt(1, mutterId);
				ps.setString(2, userId);
				ps.executeUpdate();
				return true;
			}
		} catch (SQLException e) {
			throw new IllegalStateException(e); // 呼び出し側(Servlet)で 500 になる
		}
	}

	// 【いいね】その投稿のいいね数
	public int countLikes(int mutterId) {
		String sql = "SELECT COUNT(*) FROM LIKES WHERE MUTTER_ID = ?";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, mutterId);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? rs.getInt(1) : 0;
			}
		} catch (SQLException e) {
			throw new IllegalStateException(e);
		}
	}

	// 【管理画面用】削除済み・承認待ちも含めて全投稿を取得(テーマの名前つき)
	public List<Mutter> findAllForAdmin() {
		List<Mutter> list = new ArrayList<>();
		String sql = "SELECT M.ID, M.USERID, M.NAME, M.TITLE, M.TEXT, M.CREATED_AT, "
				+ "M.APPROVED, M.DELETED, M.THEME_ID, T.NAME AS THEME_NAME "
				+ "FROM MUTTER M LEFT JOIN THEMES T ON M.THEME_ID = T.ID "
				+ "ORDER BY M.APPROVED ASC, M.ID DESC";
		SimpleDateFormat fmt = new SimpleDateFormat("yyyy/MM/dd HH:mm");

		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Mutter m = new Mutter();
				m.setId(rs.getInt("ID"));
				m.setUserId(rs.getString("USERID"));
				m.setUserName(rs.getString("NAME"));
				m.setThemeName(rs.getString("THEME_NAME")); 
				m.setTitle(rs.getString("TITLE"));
				m.setText(rs.getString("TEXT"));
				m.setCreate(rs.getTimestamp("CREATED_AT") == null
						? ""
						: fmt.format(rs.getTimestamp("CREATED_AT")));
				m.setApproved(rs.getBoolean("APPROVED"));
				m.setDeleted(rs.getBoolean("DELETED"));
				m.setThemeId(rs.getInt("THEME_ID"));
				list.add(m);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	// 【管理画面用】件名・本文の修正(投稿者に関係なく修正できる)
	public boolean updateByAdmin(int id, String title, String text) {
		String sql = "UPDATE MUTTER SET TITLE = ?, TEXT = ? WHERE ID = ?";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, title);
			ps.setString(2, text);
			ps.setInt(3, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// 【管理画面用】無効フラグの切り替え(削除=true、復活=false)
	public boolean setDeleted(int id, boolean deleted) {
		String sql = "UPDATE MUTTER SET DELETED = ? WHERE ID = ?";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setBoolean(1, deleted);
			ps.setInt(2, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// 【管理画面用】承認フラグの切り替え(承認=true、取消=false)
	public boolean setApproved(int id, boolean approved) {
		String sql = "UPDATE MUTTER SET APPROVED = ? WHERE ID = ?";
		try (Connection con = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setBoolean(1, approved);
			ps.setInt(2, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}
}