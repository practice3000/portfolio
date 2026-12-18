package model;

import java.io.Serializable;

public class Mutter implements Serializable {
	private static final long serialVersionUID = 1L;
	private int id;
	private String userId;
	private String userName;
	private String title;
	private String text;
	private String create;
	private int likeCount;
	private boolean likeMe;
	private int themeId; // テーマの番号
	private String themeName; // テーマの名前(管理画面で使う)
	private boolean approved; // 承認済みか(管理画面用)
	private boolean deleted; // 削除済みか(管理画面用)

	public Mutter() {
	}

	// 新規投稿用(件名つき)
	public Mutter(String userId, String userName, String title, String text) {
		this.userId = userId;
		this.userName = userName;
		this.title = title;
		this.text = text;
	}

	// 新規投稿用(件名なし)
	public Mutter(String userId, String userName, String text) {
		this.userId = userId;
		this.userName = userName;
		this.text = text;
	}

	// 既存コード用
	public Mutter(int id, String userName, String text) {
		this.id = id;
		this.userName = userName;
		this.text = text;
	}

	// 一覧表示用(MutterDAO.findAll で使用)
	public Mutter(int id, String userId, String userName, String title, String text, String create,
			int likeCount, boolean likeMe) {
		this.id = id;
		this.userId = userId;
		this.userName = userName;
		this.title = title;
		this.text = text;
		this.create = create;
		this.likeCount = likeCount;
		this.likeMe = likeMe;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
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

	public int getLikeCount() {
		return likeCount;
	}

	public void setLikeCount(int likeCount) {
		this.likeCount = likeCount;
	}

	public boolean getLikeMe() {
		return likeMe;
	}

	public void setLikeMe(boolean likeMe) {
		this.likeMe = likeMe;
	}

	public int getThemeId() {
		return themeId;
	}

	public void setThemeId(int themeId) {
		this.themeId = themeId;
	}

	public String getThemeName() {
		return themeName;
	}

	public void setThemeName(String themeName) {
		this.themeName = themeName;
	}

	public boolean isApproved() {
		return approved;
	}

	public void setApproved(boolean approved) {
		this.approved = approved;
	}

	public boolean isDeleted() {
		return deleted;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}
}
