package dto;

import java.sql.Timestamp;

public class employeeDto {

	//employee 테이블
	private int empNo;
    private String empName;
    private String dept;
    private String role;
    private String phone;
	
    public int getEmpNo() {
		return empNo;
	}
	public void setEmpNo(int empNo) {
		this.empNo = empNo;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}

	//attendance 테이블
	private int attId;
	private String attDate;
    private String startTime;
    private String endTime;
    private Double  workHours;
    private String workKind;
    private String workKindPurpose;
    private String clockIn;
    private String clockOut;

    public String getClockIn() {
		return clockIn;
	}
	public void setClockIn(String clockIn) {
		this.clockIn = clockIn;
	}
	public String getClockOut() {
		return clockOut;
	}
	public void setClockOut(String clockOut) {
		this.clockOut = clockOut;
	}
	public int getAttId() {
		return attId;
	}
	public void setAttId(int attId) {
		this.attId = attId;
	}
	public String getAttDate() {
		return attDate;
	}
	public void setAttDate(String attDate) {
		this.attDate = attDate;
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String string) {
		this.startTime = string;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String string) {
		this.endTime = string;
	}
	public Double getWorkHours() {
	    return workHours;
	}
	public void setWorkHours(Double workHours) {
	    this.workHours = workHours;
	}
	public String getWorkKind() {
		return workKind;
	}
	public void setWorkKind(String workKind) {
		this.workKind = workKind;
	}
	public String getWorkKindPurpose() {
		return workKindPurpose;
	}
	public void setWorkKindPurpose(String workKindPurpose) {
		this.workKindPurpose = workKindPurpose;
	}

	
}
