package in.anil.dtos;

import lombok.Data;

@Data
public class EnqFilterDto {

	private String classMode;
	private String status;
	private Integer courseId;
	@Override
	public String toString() {
		return "EnqFilterDto [classmode=" + classMode + ", status=" + status + ", courseId=" + courseId + "]";
	}
	public String getClassMode() {
		return classMode;
	}
	public void setClassMode(String classMode) {
		this.classMode = classMode;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Integer getCourseId() {
		return courseId;
	}
	public void setCourseId(Integer courseId) {
		this.courseId = courseId;
	}
	
}
