package in.anil.serviceimpl;

import org.springframework.stereotype.Service;

import in.anil.entities.Counseller;
import in.anil.repostories.CounsellerRepository;
import in.anil.services.CounsellerService;

@Service
public class CounsellerServiceImpl implements CounsellerService{
	
	CounsellerRepository repo;
	public CounsellerServiceImpl(CounsellerRepository repo) {
		this.repo=repo;
	}

	@Override
	public boolean saveCounseller(Counseller c) {
		Counseller counseller = repo.save(c);
		return counseller!=null;
	}

	@Override
	public Counseller getCounseller(Integer cid) {
		
		return repo.findByCounsellerId(cid);
	}

	@Override
	public Counseller validateLogin(String email, String password) {
		return repo.findByEmailAndPassword(email, password);
	}

}
