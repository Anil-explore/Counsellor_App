package in.anil.repostories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.anil.entities.Enquiry;

public interface EnquiryRepository extends JpaRepository<Enquiry, Integer> {
	
	public List<Enquiry> findByCounsellerCounsellerId(Integer cid);
	
	public Enquiry findByEnquiryId(Integer eid);
	

}
