package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.User;

public class UserDAO {
	private final String JDBC_URL = "jdbc:h2:tcp://localhost/~/doko_hiro";
	private final String DB_USER = "sa";
	private final String DB_PASS = "";

	// 【新規登録】ユーザー情報をデータベース(USER_INFO)に保存する
	public boolean register(User user) {
		try {
			Class.forName("org.h2.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		String sql = "INSERT INTO USER_INFO (USERID, USERNAME, PASSWORD) VALUES (?, ?, ?)";

		try (Connection c = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement pStmt = c.prepareStatement(sql)) {

			pStmt.setString(1, user.getId()); // 引数1: id
			pStmt.setString(2, user.getName()); // 引数2: name
			pStmt.setString(3, user.getPass()); // 引数3: pass

			int result = pStmt.executeUpdate();
			return result == 1;
		} catch (SQLException e) {
			e.printStackTrace();
			return false;
		}
	}

	// 【ログイン用】ユーザーIDで検索(無効にされたユーザーは見つからない)
	public User findByUserId(String id) {
		try {
			Class.forName("org.h2.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		String sql = "SELECT USERID, USERNAME, PASSWORD, ROLE FROM USER_INFO "
				+ "WHERE USERID = ? AND DELETED = FALSE";

		try (Connection c = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement pStmt = c.prepareStatement(sql)) {

			pStmt.setString(1, id);
			try (ResultSet rs = pStmt.executeQuery()) {
				if (rs.next()) {
					return new User(
							rs.getString("USERID"),
							rs.getString("USERNAME"),
							rs.getString("PASSWORD"),
							rs.getString("ROLE"));
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	// 【重複チェック用】無効ユーザーも含めて、そのIDが使われているか
	public boolean existsByUserId(String id) {
		try {
			Class.forName("org.h2.Driver");
		} catch (ClassNotFoundException e) {
			throw new IllegalStateException("JDBCドライバを読み込めませんでした");
		}

		String sql = "SELECT COUNT(*) FROM USER_INFO WHERE USERID = ?";

		try (Connection c = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
				PreparedStatement pStmt = c.prepareStatement(sql)) {

			pStmt.setString(1, id);
			try (ResultSet rs = pStmt.executeQuery()) {
				return rs.next() && rs.getInt(1) > 0;
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return true; // 失敗時は「使用済み」扱いにして、登録を止める
		}
	}
    // 【管理画面用】無効ユーザーも含めて全員を取得(パスワードは読まない)
    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT USERID, USERNAME, ROLE, DELETED FROM USER_INFO ORDER BY USERID";
        try (Connection c = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
             PreparedStatement pStmt = c.prepareStatement(sql);
             ResultSet rs = pStmt.executeQuery()) {
            while (rs.next()) {
                User u = new User(rs.getString("USERID"), rs.getString("USERNAME"),
                        "", rs.getString("ROLE"));
                u.setDeleted(rs.getBoolean("DELETED"));
                list.add(u);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 【管理画面用】名前・権限を更新。newPass が空でなければパスワードも更新
    public boolean updateByAdmin(String id, String name, String role, String newPassHash) {
        boolean changePass = newPassHash != null && !newPassHash.isEmpty();
        String sql = changePass
                ? "UPDATE USER_INFO SET USERNAME = ?, ROLE = ?, PASSWORD = ? WHERE USERID = ?"
                : "UPDATE USER_INFO SET USERNAME = ?, ROLE = ? WHERE USERID = ?";
        try (Connection c = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
             PreparedStatement pStmt = c.prepareStatement(sql)) {
            pStmt.setString(1, name);
            pStmt.setString(2, role);
            if (changePass) {
                pStmt.setString(3, newPassHash);
                pStmt.setString(4, id);
            } else {
                pStmt.setString(3, id);
            }
            return pStmt.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 【管理画面用】無効フラグの切り替え(削除=true、復活=false)
    public boolean setDeleted(String id, boolean deleted) {
        String sql = "UPDATE USER_INFO SET DELETED = ? WHERE USERID = ?";
        try (Connection c = DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASS);
             PreparedStatement pStmt = c.prepareStatement(sql)) {
            pStmt.setBoolean(1, deleted);
            pStmt.setString(2, id);
            return pStmt.executeUpdate() == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
