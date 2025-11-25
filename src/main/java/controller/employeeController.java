package controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import service.employeeService;

//당일복무상태 조회
@WebServlet("/employee") 
public class employeeController extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        employeeService service = new employeeService();
        req.setAttribute("list", service.list());

        RequestDispatcher rd = req.getRequestDispatcher("/employee/employeeList.jsp");
        rd.forward(req, resp);
    }
    
}   
