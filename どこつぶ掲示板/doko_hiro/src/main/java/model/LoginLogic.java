package model;

import dao.UserDAO;

public class LoginLogic {
	// 認証できたらDBから取り出したUser、失敗ならnullを返す
	public User execute(String id, String pass) {
		if (id == null || pass == null || id.isEmpty() || pass.isEmpty()) {
			return null;
		}
		User user = new UserDAO().findByUserId(id);
		if (user != null && user.getPass().equals(pass)) {
			return user;
		}
		return null;
	}

}
