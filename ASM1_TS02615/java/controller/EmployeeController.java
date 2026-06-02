package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Employee;
import dao.EmployeeDAO;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/employee")
public class EmployeeController extends HttpServlet {
    
    private EmployeeDAO dao = new EmployeeDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Thiết lập tiếng Việt cho request và response (đề phòng hiển thị)
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "list":
                    List<Employee> list = dao.getAllEmployees();
                    request.setAttribute("listEmp", list);
                    request.getRequestDispatcher("views/employee/list.jsp").forward(request, response);
                    break;
                case "new":
                    request.getRequestDispatcher("views/employee/form.jsp").forward(request, response);
                    break;
                case "edit":
                    int idEdit = Integer.parseInt(request.getParameter("id"));
                    request.setAttribute("employee", dao.getEmployeeById(idEdit));
                    request.getRequestDispatcher("views/employee/form.jsp").forward(request, response);
                    break;
                case "detail":
                    int idDetail = Integer.parseInt(request.getParameter("id"));
                    request.setAttribute("employee", dao.getEmployeeById(idDetail));
                    request.getRequestDispatcher("views/employee/detail.jsp").forward(request, response);
                    break;
                case "delete":
                    int idDel = Integer.parseInt(request.getParameter("id"));
                    // ĐÃ SỬA: Gọi đúng hàm deleteEmployee và truyền vào id nguyên vẹn
                    dao.deleteEmployee(idDel);
                    response.sendRedirect("employee?action=list");
                    break;
                default:
                    response.sendRedirect("employee?action=list");
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("employee?action=list");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // ĐÃ SỬA: Bắt buộc phải có dòng này để tránh bị lỗi hiển thị font Tiếng Việt (chữ có dấu thành ???)
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        try {
            String fullName = request.getParameter("fullName");
            String gender = request.getParameter("gender");
            String birthDateStr = request.getParameter("birthDate");
            String email = request.getParameter("email");
            String phone = request.getParameter("phone");
            String position = request.getParameter("position");
            
            // ĐÃ SỬA: Tránh lỗi crash nếu ô lương bị bỏ trống
            double salary = 0;
            String salaryStr = request.getParameter("salary");
            if (salaryStr != null && !salaryStr.trim().isEmpty()) {
                salary = Double.parseDouble(salaryStr);
            }

            // ĐÃ SỬA: Xử lý an toàn nếu ngày sinh bị bỏ trống
            Date birthDate = null;
            if (birthDateStr != null && !birthDateStr.trim().isEmpty()) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                birthDate = sdf.parse(birthDateStr);
            }

            Employee emp = new Employee(fullName, gender, birthDate, email, phone, position, salary);

            if ("insert".equals(action)) {
                dao.insertEmployee(emp);
            } else if ("update".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                emp.setId(id);
                dao.updateEmployee(emp);
            }
            response.sendRedirect("employee?action=list");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("employee?action=list");
        }
    }
}