<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Notes - Nova LAB</title><link rel="stylesheet" href="css/style.css"></head>
<body>
<%@include file="../core/header.jspf"%>
<div class="card">
    <h2>Project notes (example part EX, full CRUD)</h2>
    <form action="MainController" method="GET">
        <input type="hidden" name="action" value="ex.List">
        <select name="projectId" style="width:auto">
            <c:forEach var="p" items="${PROJECTS}"><option value="${p.projectId}" ${p.projectId eq PROJECT_ID ? 'selected' : ''}>${p.projectId} ${p.title}</option></c:forEach>
        </select>
        <input type="text" name="q" value="<c:out value='${Q}'/>" placeholder="Search notes" style="width:auto">
        <button class="light">Search</button>
    </form>

    <c:choose>
        <c:when test="${not empty EDIT_NOTE}">
            <form action="MainController" method="POST" style="margin-top:12px">
                <input type="hidden" name="projectId" value="${PROJECT_ID}">
                <input type="hidden" name="noteId" value="${EDIT_NOTE.noteId}">
                <input type="hidden" name="q" value="<c:out value='${Q}'/>">
                <label>Edit note #${EDIT_NOTE.noteId}</label>
                <input type="text" name="content" maxlength="200" value="<c:out value='${EDIT_NOTE.content}'/>">
                <p><button name="action" value="ex.Update">Save</button>
                   <a class="btn light" href="MainController?action=ex.List&projectId=${PROJECT_ID}">Cancel</a></p>
            </form>
        </c:when>
        <c:otherwise>
            <form action="MainController" method="POST" style="margin-top:12px">
                <input type="hidden" name="projectId" value="${PROJECT_ID}">
                <label>New note</label><input type="text" name="content" maxlength="200">
                <p><button name="action" value="ex.Create">Add note</button></p>
            </form>
        </c:otherwise>
    </c:choose>

    <p>${TOTAL} note(s), page ${PAGE} of ${PAGES}</p>
    <div class="table-wrap"><table>
        <tr><th>#</th><th>User</th><th>Note</th><th>Created</th><th>Updated</th><th></th></tr>
        <c:forEach var="n" items="${NOTES}">
            <tr><td>${n.noteId}</td><td>${n.userId}</td><td><c:out value="${n.content}"/></td><td>${n.createdAt}</td><td>${n.updatedAt}</td>
                <td><c:if test="${n.userId eq sessionScope.LOGIN_USER.userId}">
                    <a class="btn light small" href="MainController?action=ex.Edit&noteId=${n.noteId}&q=${Q}">Edit</a>
                    <form class="inline" action="MainController" method="POST" onsubmit="return confirm('Delete this note?')">
                        <input type="hidden" name="noteId" value="${n.noteId}"><input type="hidden" name="projectId" value="${PROJECT_ID}">
                        <button class="small warn" name="action" value="ex.Delete">Delete</button></form>
                </c:if></td></tr>
        </c:forEach>
    </table></div>
    <p>
        <c:if test="${PAGE > 1}"><a class="btn light small" href="MainController?action=ex.List&projectId=${PROJECT_ID}&q=${Q}&page=${PAGE - 1}">Previous</a></c:if>
        <c:if test="${PAGE < PAGES}"><a class="btn light small" href="MainController?action=ex.List&projectId=${PROJECT_ID}&q=${Q}&page=${PAGE + 1}">Next</a></c:if>
    </p>
</div>
</div>
</body></html>
