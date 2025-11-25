package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import service.employeeService;

@WebServlet("/updateAttendance")
public class updateAttendanceController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		
	    req.setCharacterEncoding("UTF-8"); 
		System.out.println("▶▶▶updateAttendanceController");
		String attId = req.getParameter("attId");
		System.out.println("▶▶▶attId"+ attId);
//		int attIdInt = Integer.parseInt(attId);
        String workHours = req.getParameter("workHours");
        String workKindPurpose = req.getParameter("workKindPurpose");
        String clockIn = req.getParameter("clockIn");
        String clockOut = req.getParameter("clockOut");
        int attIdInt = Integer.parseInt(attId);

        System.out.println("▶▶▶updateAttendanceController " + attIdInt);
        employeeService service = new employeeService();
        boolean result = service.updateAttendance(attIdInt, workHours, workKindPurpose, clockIn, clockOut);

        resp.setContentType("text/plain; charset=UTF-8");
        resp.getWriter().write(result ? "success" : "fail");
    }
}

