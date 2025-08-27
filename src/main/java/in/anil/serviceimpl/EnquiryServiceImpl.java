package in.anil.serviceimpl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import in.anil.dtos.DashboardDto;
import in.anil.dtos.EnqFilterDto;
import in.anil.dtos.EnquiryDto;
import in.anil.entities.Counseller;
import in.anil.entities.Course;
import in.anil.entities.Enquiry;
import in.anil.repostories.CounsellerRepository;
import in.anil.repostories.CourseRepository;
import in.anil.repostories.EnquiryRepository;
import in.anil.services.EnquiryService;

@Service
public class EnquiryServiceImpl implements EnquiryService{
	private EnquiryRepository enqRepo;
	private CounsellerRepository counsellerRepo;
	private CourseRepository courseRepo;
	public EnquiryServiceImpl(EnquiryRepository enqRepo,CounsellerRepository counsellerRepo,CourseRepository courseRepo) {
		this.enqRepo=enqRepo;
		this.counsellerRepo=counsellerRepo;
		this.courseRepo=courseRepo;
	}

	@Override
	public boolean upsertEnquiry(EnquiryDto dto, Integer cid) {
		Enquiry e;
		if (dto.getEnquiryId()!=null) {
			e = enqRepo.findById(dto.getEnquiryId())
	                   .orElse(new Enquiry());;
		}
		else {
			 e = new Enquiry();
		}
		
		BeanUtils.copyProperties(dto,e,"enquiryId");
		
		Course c= courseRepo.findByCourseId(dto.getCourseId());
		e.setCourse(c);
		Counseller counseller = counsellerRepo.findByCounsellerId(cid);
		e.setCounseller(counseller);
		Enquiry save = enqRepo.save(e);
		return save!=null;
	} 

	@Override
	public List<Enquiry> getAllEnquiries(Integer cid) {
		return enqRepo.findByCounsellerCounsellerId(cid);
		
	}

	@Override
	public List<Enquiry> filteredEnquiries(Integer cid, EnqFilterDto dto) {
		Enquiry e= new Enquiry();
		Counseller c= new Counseller();
		c.setCounsellerId(cid);
		e.setCounseller(c);
		Course course= new Course();
		course.setCourseId(dto.getCourseId());
		e.setCourse(course);
		e.setStatus(dto.getStatus());
		e.setClassMode(dto.getClassMode());
		
		ExampleMatcher matcher = ExampleMatcher.matching().withIgnoreNullValues();
		Example<Enquiry> example= Example.of(e,matcher);
		return enqRepo.findAll(example);
	}

	@Override
	public Enquiry getEnquiry(Integer eid) {
		return enqRepo.findByEnquiryId(eid);
	}

	@Override
	public DashboardDto dashBoard(Integer cid) {
	    List<Enquiry> list = enqRepo.findByCounsellerCounsellerId(cid);

	    DashboardDto dto = new DashboardDto();
	    if(list != null && !list.isEmpty()) {
	        dto.setTotalEnq((long) list.size());
	        dto.setOpenEnq(list.stream().filter(i -> "OPEN".equals(i.getStatus())).count());
	        dto.setLostEnq(list.stream().filter(i -> "LOST".equals(i.getStatus())).count());
	        dto.setEnrolledEnq(list.stream().filter(i -> "Enrolled".equals(i.getStatus())).count());
	    } else {
	        dto.setTotalEnq(0L);
	        dto.setOpenEnq(0L);
	        dto.setLostEnq(0L);
	        dto.setEnrolledEnq(0L);
	    }

	    return dto;
	}

}
