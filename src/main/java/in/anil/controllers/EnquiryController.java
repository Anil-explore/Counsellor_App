package in.anil.controllers;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import in.anil.dtos.EnqFilterDto;
import in.anil.dtos.EnquiryDto;
import in.anil.entities.Course;
import in.anil.entities.Enquiry;
import in.anil.services.CounsellerService;
import in.anil.services.CourseService;
import in.anil.services.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnquiryController {
	EnquiryService enqService;
	CounsellerService counsellerService;
	CourseService courseService;

	public EnquiryController(EnquiryService enqService, CounsellerService counsellerService,
			CourseService courseService) {
		this.counsellerService = counsellerService;
		this.courseService = courseService;
		this.enqService = enqService;
	}

	@GetMapping({ "/enquiry", "/enquiry/{enqId}" })
	public String showaddEnquiryForm(@PathVariable(required = false) Integer enqId, Model model) {
		EnquiryDto dto = new EnquiryDto();
		if (enqId != null) {
			Enquiry enquiry = enqService.getEnquiry(enqId);
			Course course = enquiry.getCourse();
			dto.setCourseId(course.getCourseId());
			BeanUtils.copyProperties(enquiry,dto);
			model.addAttribute("enquiryDto", dto);
		} else {
			model.addAttribute("enquiryDto",dto );
		}
		model.addAttribute("courses", courseService.getAllCourses());
		return "enquiryForm";

	}

	@PostMapping("/addEnquiry")
	public String addEnquiry(@ModelAttribute("enquiryDto") EnquiryDto dto, Model model, HttpServletRequest request) {
		Integer cid = (Integer) request.getSession().getAttribute("cid");
		boolean b = enqService.upsertEnquiry(dto, cid);
		if (b) {
			model.addAttribute("success", "enquiry added");
		} else {
			model.addAttribute("failure", "enquiry not added");
		}

		return "enquiryForm";
	}

	@GetMapping("/viewEnquiries")
	public String showEnquiries(Model model, HttpServletRequest request) {
		HttpSession session = request.getSession();
		Integer cid = (Integer) session.getAttribute("cid");
		List<Enquiry> enqList = enqService.getAllEnquiries(cid);
		model.addAttribute("enqList", enqList);
		model.addAttribute("filterDto", new EnqFilterDto());
		model.addAttribute("courses", courseService.getAllCourses());

		return "enquiriesData";
	}
	
	@PostMapping("/filter")
	public String filterEnqs(@ModelAttribute EnqFilterDto filterDto, Model model, HttpServletRequest request) {
		HttpSession session = request.getSession();
		Integer cid = (Integer) session.getAttribute("cid");
		model.addAttribute("courses", courseService.getAllCourses());
		if(filterDto.getCourseId()!=null && filterDto.getCourseId()==0) {
			filterDto.setCourseId(null);
		}
		if(filterDto.getStatus()!=null && filterDto.getStatus().isEmpty()) {
			filterDto.setStatus(null);
		}
		if(filterDto.getClassMode()!=null && filterDto.getClassMode().isEmpty()) {
			filterDto.setClassMode(null);
		}
		model.addAttribute("filterDto",filterDto);
		List<Enquiry> filteredEnquiries = enqService.filteredEnquiries(cid, filterDto);
		model.addAttribute("enqList", filteredEnquiries);
		return "enquiriesdata";
	}
}
