package model;

import dao.MutterDAO;

public class PostMutterLogic {
	public void execute(Mutter mutter) {
		// 投稿をDBに追加する
		MutterDAO dao = new MutterDAO();
		dao.create(mutter);
	}

}
