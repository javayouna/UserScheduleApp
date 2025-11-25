package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import service.employeeService;

//퇴근업데이트    
@WebServlet("/updateClockOut")
public class updateClockOutController  extends HttpServlet {
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

	        String attId = req.getParameter("attId");
	        String clockOut = req.getParameter("clockOut");
	        
	        int attIdChange = Integer.parseInt(req.getParameter("attId"));

	        employeeService service = new employeeService();
	        boolean result = service.updateClockOut(attIdChange, clockOut);

	        resp.setContentType("text/plain; charset=UTF-8");
	        resp.getWriter().write(result ? "success" : "fail");
	    }

}
