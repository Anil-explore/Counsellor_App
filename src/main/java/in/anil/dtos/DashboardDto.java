package in.anil.dtos;


public class DashboardDto {
    private Long totalEnq = 0L;
    private Long openEnq = 0L;
    private Long enrolledEnq = 0L;
    private Long lostEnq = 0L;
	
	public Long getTotalEnq() {
		return totalEnq;
	}
	public void setTotalEnq(Long totalEnq) {
		this.totalEnq = totalEnq;
	}
	public Long getOpenEnq() {
		return openEnq;
	}
	public void setOpenEnq(Long openEnq) {
		this.openEnq = openEnq;
	}
	public Long getEnrolledEnq() {
		return enrolledEnq;
	}
	public void setEnrolledEnq(Long enrolledEnq) {
		this.enrolledEnq = enrolledEnq;
	}
	public Long getLostEnq() {
		return lostEnq;
	}
	public void setLostEnq(Long lostEnq) {
		this.lostEnq = lostEnq;
	}
	@Override
	public String toString() {
		return "DashboardDto [totalEnq=" + totalEnq + ", openEnq=" + openEnq + ", enrolledEnq=" + enrolledEnq
				+ ", lostEnq=" + lostEnq + "]";
	}
	
}
