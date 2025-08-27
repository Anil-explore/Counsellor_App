package in.anil.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Enquiry {
	
	 @Id
	 @GeneratedValue(strategy=GenerationType.IDENTITY)
	 private Integer enquiryId;
	 private String studentName;
	 private Long studentPhonenum;
	 private String classMode;
	 @ManyToOne
	 @JoinColumn(name = "courseId")
	 private Course course;
	 private String status;
	 public Integer getEnquiryId() {
		return enquiryId;
	}
	public void setEnquiryId(Integer enquiryId) {
		this.enquiryId = enquiryId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public Long getStudentPhonenum() {
		return studentPhonenum;
	}
	public void setStudentPhonenum(Long studentPhonenum) {
		this.studentPhonenum = studentPhonenum;
	}
	public String getClassMode() {
		return classMode;
	}
	public void setClassMode(String classMode) {
		this.classMode = classMode;
	}
	public Course getCourse() {
		return course;
	}
	public void setCourse(Course course) {
		this.course = course;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Counseller getCounseller() {
		return counseller;
	}
	@ManyToOne
	 @JoinColumn(name="counsellerId")
	 private Counseller counseller;
	public void setCounseller(Counseller counseller) {
    this.counseller = counseller;
}
	 

}
