package lab.core.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lab.core.dao.CoreDAO;
import lab.core.dto.UserDTO;

@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String id = request.getParameter("txtUserId");
            String pw = request.getParameter("txtPassword");
            UserDTO u = new CoreDAO().login(id == null ? "" : id.trim(), pw == null ? "" : pw);
            if (u != null) {
                request.getSession().setAttribute("LOGIN_USER", u);
                response.sendRedirect(request.getContextPath() + "/MainController?action=Home");
                return;
            }
            request.setAttribute("ERROR", "Incorrect user ID or password.");
        } catch (Exception e) {
            log("Login error", e);
            request.setAttribute("ERROR", "System error: " + e.getMessage());
        }
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
}
