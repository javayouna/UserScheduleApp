package controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import dto.employeeDto;
import service.employeeService;

@WebServlet("/getAttendance")
public class attendanceController extends HttpServlet {

	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String attId = req.getParameter("attId");

        employeeService service = new employeeService();
        int attIdInt = Integer.parseInt(attId);
        employeeDto dto = service.getAttendance(attIdInt);

        resp.setContentType("application/json; charset=UTF-8");
        resp.getWriter().write(new Gson().toJson(dto));
    }
}