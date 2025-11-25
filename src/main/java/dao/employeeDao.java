package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.db;
import dto.employeeDto;

public class employeeDao {

	//당일복무상태 조회
	 public List<employeeDto> getAllEmployees() {
	       
		 List<employeeDto> list = new ArrayList<>();
   
	        String sql = "SELECT"
	        		+ "    e.emp_no as emp_no "
	        		+ "    ,e.emp_name as emp_name "
	        		+ "    ,e.dept as dept"
	        		+ "    ,e.role as role"
	        		+ "    ,e.phone as phone"
	        		+ "    ,e.status as status"
	        		+ "    ,a.att_id as att_id"
	        		+ "    ,a.att_date as att_date"
	        		+ "    ,a.start_time as start_time"
	        		+ "    ,a.end_time as end_time"
	        		+ "    ,a.work_hours as work_hours"
	        		+ "    ,a.work_kind as work_kind"
	        		+ "    ,a.work_kind_purpose as work_kind_purpose"
	        		+ "    ,a.clock_in as clock_in"
	        		+ "    ,a.clock_out as clock_out"
	        		+ " FROM employee e"
	        		+ " JOIN attendance a"
	        		+ "  ON e.emp_no = a.emp_no"
	        		+ "  WHERE e.status = 1"
	        		+ "  AND a.att_date = CURDATE()";
	        System.out.println("▶▶▶sql " + sql.toString());
	        try (Connection conn = db.getConnection();
	             PreparedStatement pstmt = conn.prepareStatement(sql);
	             ResultSet rs = pstmt.executeQuery()) {

	            while (rs.next()) {
	            	employeeDto e = new employeeDto();
	            	e.setEmpNo(rs.getInt("emp_no"));
	            	e.setEmpName(rs.getString("emp_name"));
	            	e.setDept(rs.getString("dept"));
	            	e.setRole(rs.getString("role"));
	            	e.setPhone(rs.getString("phone"));
	              	e.setDept(rs.getString("dept"));
	            	e.setRole(rs.getString("role"));
	            	e.setAttId(rs.getInt("att_id"));
	            	e.setStartTime(rs.getString("start_time"));
	            	e.setEndTime(rs.getString("end_time"));
	            	e.setWorkHours(rs.getDouble("work_Hours"));
	            	e.setWorkKind(rs.getString("work_kind"));
	            	e.setWorkKindPurpose(rs.getString("work_kind_purpose"));
	              	e.setClockIn(rs.getString("clock_in"));
	              	e.setClockOut(rs.getString("clock_out"));
	                list.add(e);
	            }
	            System.out.println("▶▶▶디비 호출" + list.toString());
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return list;
	    }
	 
	//퇴근업데이트     
	 public boolean updateClockOut(Integer attId, String clockOut) {

		    String sql = "UPDATE attendance "
		               + " SET clock_out = ? "
		               + " WHERE emp_no = ? "
		               + " AND att_date = CURDATE()";   

		    try (Connection conn = db.getConnection();
		         PreparedStatement pstmt = conn.prepareStatement(sql)) {

		        pstmt.setString(1, clockOut);
		        pstmt.setInt(2, attId);

		        int rows = pstmt.executeUpdate();
		        return rows > 0;

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return false;
		}
	 
	 
	 
	 public employeeDto getAttendance(int attId) {
	        String sql = "SELECT att_id, work_hours, work_kind_purpose, clock_in, clock_out, start_time, end_time, work_kind "
	                   + "FROM attendance WHERE att_id = ?";
	        employeeDto dto = null;

	        try (Connection conn = db.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, attId);

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    dto = new employeeDto();
	                    dto.setAttId(rs.getInt("att_id"));
	                    
	                    String workHoursStr = rs.getString("work_hours");
	                    Double workHours = (workHoursStr != null) ? Double.parseDouble(workHoursStr) : null;
	                    dto.setWorkHours(workHours);
	                    
	                    dto.setWorkKindPurpose(rs.getString("work_kind_purpose"));
	                    dto.setClockIn(rs.getString("clock_in"));
	                    dto.setClockOut(rs.getString("clock_out"));
	                    dto.setStartTime(rs.getString("start_time"));
	                    dto.setEndTime(rs.getString("end_time"));
	                    dto.setWorkKind(rs.getString("work_kind"));
	                }
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return dto;
	    }
	 
	 
	 //정보업데이트
	 public boolean updateAttendance(int attId, String workHours, String purpose, String clockIn, String clockOut) {
		    String sql = "UPDATE attendance SET work_hours=?, work_kind_purpose=?, clock_out=? WHERE att_id=?";
		    try (Connection conn = db.getConnection();
		         PreparedStatement ps = conn.prepareStatement(sql)) {

		        ps.setString(1, workHours);
		        ps.setString(2, purpose);
		        ps.setString(3, clockOut);
		        ps.setInt(4,attId);

		        System.out.println("▶▶▶service " + ps.toString());
		        return ps.executeUpdate() > 0;
		        
		        
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		    return false;
		}

	 
	 
}
