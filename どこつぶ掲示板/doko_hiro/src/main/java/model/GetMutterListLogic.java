package model;

import java.util.List;

import dao.MutterDAO;

public class GetMutterListLogic {
	
	public List<Mutter> execute(String loginUserId, int themeId) {
		MutterDAO dao = new MutterDAO();
		return dao.findAll(loginUserId, themeId);
	}
}
