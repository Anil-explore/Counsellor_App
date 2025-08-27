package in.anil.services;

import in.anil.entities.Counseller;

public interface CounsellerService {

	public Counseller validateLogin(String email,String password);
	
	public boolean saveCounseller(Counseller c);
	
	public Counseller getCounseller(Integer cid);
	
}
