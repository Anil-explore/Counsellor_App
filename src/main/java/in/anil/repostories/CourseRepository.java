package in.anil.repostories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.anil.entities.Course;

public interface CourseRepository extends JpaRepository<Course,Integer> {

	public Course findByCourseId(Integer cid);
}
