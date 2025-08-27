package in.anil.dtos;

import lombok.Data;

@Data
public class EnquiryDto {
	
	 private Integer enquiryId;
	 private String studentName;
	 private Long studentPhonenum;
	 private String classMode;
	 private Integer courseId;
	 private String status;
	@Override
	public String toString() {
		return "EnquiryDto [studentName=" + studentName + ", studentPhonenum=" + studentPhonenum + ", classMode="
				+ classMode + ", courseId=" + courseId + ", status=" + status + "]";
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
	public Integer getCourseId() {
		return courseId;
	}
	public void setCourseId(Integer courseId) {
		this.courseId = courseId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Integer getEnquiryId() {
		return enquiryId;
	}
	public void setEnquiryId(Integer enquiryId) {
		this.enquiryId = enquiryId;
	}

}
