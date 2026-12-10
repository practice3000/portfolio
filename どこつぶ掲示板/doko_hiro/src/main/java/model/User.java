package model;

import java.io.Serializable;

public class User implements Serializable {
	private String id;
	private String name;
	private String pass;
	private String role = "User";//管理者
	private boolean deleted;//コメント修正・削除
	
	

	// ROLEまで指定する用(DAOから作るとき)
	public User(String id, String name, String pass, String role) {
		this.id = id;
		this.name = name;
		this.pass = pass;
		this.role = role;
	}
	
	public User() {
	}
	public User(String id, String name, String pass) {
		this.id = id;
		this.name = name;
		this.pass = pass;
	}

	public String getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getPass() {
		return pass;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	// 管理者かどうか(JSPでは ${loginUser.admin} で使える)
	public boolean isAdmin() {
		return "ADMIN".equals(role);
	}
	//投稿管理
	public boolean isDeleted() {
		return deleted;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}
}
