package in.anil.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.anil.dtos.DashboardDto;
import in.anil.entities.Counseller;
import in.anil.services.CounsellerService;
import in.anil.services.CourseService;
import in.anil.services.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellerController {
	EnquiryService enqService;
	CounsellerService counsellerService;
	CourseService courseService;

	public CounsellerController(EnquiryService enqService, CounsellerService counsellerService,
			CourseService courseService) {
		this.counsellerService = counsellerService;
		this.courseService = courseService;
		this.enqService = enqService;
	}

	@GetMapping("/")
	public String showLogin(Model model) { 
		model.addAttribute("counseller", new Counseller());
		return "index"; 
	}

	@PostMapping("/validate")
	public String login(@ModelAttribute("counseller") Counseller c, HttpServletRequest request,Model model) {
		Counseller counseller = counsellerService.validateLogin(c.getEmail(), c.getPassword());
		if (counseller != null) {
			HttpSession session= request.getSession(true);
			session.setAttribute("cid", counseller.getCounsellerId());
			return "redirect:/dashboard";
		} else {
			model.addAttribute("failure","Invalid Credentials");
			return "index";
		}
	}
	
	@GetMapping("/register")
	public String showRegister(Model model) {
		model.addAttribute("counseller", new Counseller());
		return "registrationForm";
	}
	
	
	@PostMapping("/saveCounseller")
	public String register(@ModelAttribute("counseller") Counseller c,Model model) {
		if(c!=null) {
			counsellerService.saveCounseller(c);
			model.addAttribute("success","Counseller has been regitered");
		}
		else {
			model.addAttribute("failure","Invalid inputs not registered");
		}
		
		return "registrationForm";
		
	}
	
	@GetMapping("/dashboard")
	public String showDashboard(Model model, HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		if (session == null || session.getAttribute("cid") == null) {
		    return "redirect:/"; // Not logged in
		}
		Integer cid = (Integer) session.getAttribute("cid");
		DashboardDto dto = null;
		if (cid != null) {
		    dto = enqService.dashBoard(cid);
		model.addAttribute("dashboardDto", dto);
		return "dashboard";
		}
		else {
			return "redirect:/";
		}
		
	}
	
	@GetMapping("/logout")
	public String logout(Model model, HttpServletRequest request) {
		HttpSession session = request.getSession();
		session.invalidate();
		return "redirect:/";
	}
	

}
