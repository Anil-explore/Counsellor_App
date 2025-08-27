package in.anil.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.anil.entities.Course;
import in.anil.repostories.CourseRepository;
import in.anil.services.CourseService;

@Service
public class CourseServiceImpl implements CourseService {
	
	@Autowired
	private CourseRepository courseRepo;

	@Override
	public Course getCourse(Integer courseId) {
		
		return courseRepo.findByCourseId(courseId);
	}

	@Override
	public Object getAllCourses() {
		
		return courseRepo.findAll();
	}
	
	

}
