package lab.ex.controller;

import java.io.IOException;
import java.net.URLEncoder;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import lab.core.dto.UserDTO;
import lab.core.service.ProjectService;
import lab.core.service.Services;
import lab.ex.dao.NoteDAO;
import lab.ex.dto.NoteDTO;

/**
 * Example part EX: project notes with full CRUD. Shows the conventions every part follows:
 * URL under /ex/, actions ex.List, ex.Create, ex.Edit, ex.Update, ex.Delete declared in
 * WEB-INF/routes/ex.properties, data checked again on the server, permission checked in the
 * controller and in the SQL, other parts reached only through core service interfaces.
 */
@WebServlet(name = "ExNoteController", urlPatterns = {"/ex/NoteController"})
public class NoteController extends HttpServlet {

    private static final int MAX_LEN = 200;

    /** Server side validation: returns an error message, or null when the content is valid. */
    private String validate(String content) {
        if (content == null || content.trim().isEmpty()) {
            return "Note is empty.";
        }
        if (content.trim().length() > MAX_LEN) {
            return "Note is longer than " + MAX_LEN + " characters.";
        }
        return null;
    }

    private int intParam(HttpServletRequest request, String name, int fallback) {
        try {
            return Integer.parseInt(request.getParameter(name));
        } catch (Exception e) {
            return fallback;
        }
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UserDTO u = (UserDTO) request.getSession().getAttribute("LOGIN_USER");
        String action = request.getParameter("action");
        String projectId = request.getParameter("projectId");
        String q = request.getParameter("q") == null ? "" : request.getParameter("q").trim();
        NoteDAO dao = new NoteDAO();
        ProjectService projects = Services.get(ProjectService.class);
        try {
            if (projectId == null || projectId.isEmpty()) {
                projectId = projects.all().isEmpty() ? "" : projects.all().get(0).getProjectId();
            }
            String back = request.getContextPath() + "/MainController?action=ex.List&projectId=" + projectId
                    + "&q=" + URLEncoder.encode(q, "UTF-8");

            if ("ex.Create".equals(action)) {
                String content = request.getParameter("content");
                String err = validate(content);
                if (!projects.isMember(projectId, u.getUserId())) {
                    err = "Only members of the project can add notes.";
                }
                if (err == null) {
                    dao.insert(projectId, u.getUserId(), content.trim());
                }
                request.getSession().setAttribute("FLASH", err == null ? "Note added." : err);
                response.sendRedirect(back);
                return;
            }
            if ("ex.Update".equals(action)) {
                int id = intParam(request, "noteId", -1);
                String content = request.getParameter("content");
                String err = validate(content);
                if (err == null && !dao.update(id, u.getUserId(), content.trim())) {
                    err = "You can only edit your own notes.";
                }
                request.getSession().setAttribute("FLASH", err == null ? "Note updated." : err);
                response.sendRedirect(back);
                return;
            }
            if ("ex.Delete".equals(action)) {
                int id = intParam(request, "noteId", -1);
                boolean ok = dao.delete(id, u.getUserId());
                request.getSession().setAttribute("FLASH", ok ? "Note deleted." : "You can only delete your own notes.");
                response.sendRedirect(back);
                return;
            }
            if ("ex.Edit".equals(action)) {
                NoteDTO note = dao.find(intParam(request, "noteId", -1));
                if (note == null || !note.getUserId().equals(u.getUserId())) {
                    request.setAttribute("ERROR", "You can only edit your own notes.");
                } else {
                    request.setAttribute("EDIT_NOTE", note);
                    projectId = note.getProjectId();
                }
            }
            int total = dao.count(projectId, q);
            int pages = Math.max(1, (total + NoteDAO.PAGE_SIZE - 1) / NoteDAO.PAGE_SIZE);
            int page = Math.min(Math.max(1, intParam(request, "page", 1)), pages);
            request.setAttribute("PROJECTS", projects.all());
            request.setAttribute("PROJECT_ID", projectId);
            request.setAttribute("Q", q);
            request.setAttribute("PAGE", page);
            request.setAttribute("PAGES", pages);
            request.setAttribute("TOTAL", total);
            request.setAttribute("NOTES", dao.search(projectId, q, page));
        } catch (Exception e) {
            log("EX error", e);
            request.setAttribute("ERROR", "System error: " + e.getMessage());
        }
        request.getRequestDispatcher("/ex/list.jsp").forward(request, response);
    }
}
