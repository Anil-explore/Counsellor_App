package in.anil.services;

import in.anil.entities.Course;

public interface CourseService {

	public Course getCourse(Integer courseId);

	public Object getAllCourses();
}
