package in.anil.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Counseller {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer counsellerId;
	private String counsellerName;
	@Column(unique = true)
	private String email;
	private String password;
	private Long phoneNum;
	public Integer getCounsellerId() {
		return counsellerId;
	}
	public void setCounsellerId(Integer counsellerId) {
		this.counsellerId = counsellerId;
	}
	public String getCounsellerName() {
		return counsellerName;
	}
	public void setCounsellerName(String counsellerName) {
		this.counsellerName = counsellerName;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public Long getPhoneNum() {
		return phoneNum;
	}
	public void setPhoneNum(Long phoneNum) {
		this.phoneNum = phoneNum;
	}
	

}
