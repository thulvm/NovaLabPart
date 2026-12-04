package lab.core.controller;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Front controller. Core actions: Login, Logout, Home.
 * A part action looks like "tb.Borrow": the part code before the dot selects
 * WEB-INF/routes/tb.properties, and the name after the dot selects the controller URL in that file.
 * Students never edit this class; they only add their own routes file.
 */
@WebServlet(name = "MainController", urlPatterns = {"/MainController"})
public class MainController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        boolean logged = request.getSession().getAttribute("LOGIN_USER") != null;
        String url;
        if ("Login".equals(action)) {
            url = "/LoginController";
        } else if (!logged) {
            url = "/login.jsp";
        } else if (action == null || "Home".equals(action)) {
            url = "/core/home.jsp";
        } else if ("Logout".equals(action)) {
            url = "/LogoutController";
        } else {
            url = resolve(action);
            if (url == null) {
                request.setAttribute("ERROR", "Unknown action: " + action);
                url = "/core/home.jsp";
            }
        }
        request.getRequestDispatcher(url).forward(request, response);
    }

    private String resolve(String action) throws IOException {
        int dot = action.indexOf('.');
        if (dot <= 0 || !action.substring(0, dot).matches("[a-z]{2}\\d?")) {
            return null;
        }
        String part = action.substring(0, dot);
        Properties p = new Properties();
        try (InputStream in = getServletContext().getResourceAsStream("/WEB-INF/routes/" + part + ".properties")) {
            if (in == null) {
                return null;
            }
            p.load(in);
        }
        return p.getProperty(action.substring(dot + 1));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        processRequest(request, response);
    }
}
