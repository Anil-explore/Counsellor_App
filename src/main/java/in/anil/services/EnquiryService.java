package in.anil.services;

import java.util.List;

import in.anil.dtos.DashboardDto;
import in.anil.dtos.EnqFilterDto;
import in.anil.dtos.EnquiryDto;
import in.anil.entities.Enquiry;

public interface EnquiryService {

	public boolean upsertEnquiry(EnquiryDto dto, Integer cid);
	
	public List<Enquiry> getAllEnquiries(Integer cid);
	
	public List<Enquiry> filteredEnquiries(Integer cid,EnqFilterDto dto);
	
	public Enquiry getEnquiry(Integer eid);
	
	public DashboardDto dashBoard(Integer cid);
	

}
