package model;

import java.io.Serializable;

public class Comment implements Serializable {
	private static final long serialVersionUID = 1L;
	private int id;
	private int mutterId;
	private String userId;
	private String userName;
	private String text;
	private String create;

	public Comment() {
	}

	public Comment(int id, int mutterId, String userId, String userName, String text, String create) {
		this.id = id;
		this.mutterId = mutterId;
		this.userId = userId;
		this.userName = userName;
		this.text = text;
		this.create = create;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getMutterId() {
		return mutterId;
	}

	public void setMutterId(int mutterId) {
		this.mutterId = mutterId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getCreate() {
		return create;
	}

	public void setCreate(String create) {
		this.create = create;
	}
}
