package service;

import java.util.List;
import dao.employeeDao;
import dto.employeeDto;

public class employeeService {
    private employeeDao dao = new employeeDao();

    public List<employeeDto> list() {
        return dao.getAllEmployees();
    }

    public boolean updateClockOut(Integer attId, String clockOut) {
        return dao.updateClockOut(attId, clockOut);
    }

    // 근태(attendance) 상세 조회
    public employeeDto getAttendance(int attId) {
        return dao.getAttendance(attId);
    }
    // 근태 수정
    public boolean updateAttendance(int attId, String workHours, String workKindPurpose, String clockIn, String clockOut) {
        return dao.updateAttendance(attId, workHours, workKindPurpose, clockIn, clockOut);
    }


}

