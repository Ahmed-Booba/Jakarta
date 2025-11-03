package org.horizon.crud;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/AddTodo")
public class AddToDo extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        String taskName = request.getParameter("taskName");


        HttpSession session = request.getSession();

        @SuppressWarnings("unchecked")
        List<String> todoList = (List<String>) session.getAttribute("todoList");


        if (todoList == null) {
            todoList = new ArrayList<>();
        }


        if (taskName != null && !taskName.trim().isEmpty()) {
            todoList.add(taskName);
        }


        session.setAttribute("todoList", todoList);


        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h3>The task has been added to the list.</h3>");

        out.println("<a href='index.jsp'>Back to Home</a>");
        out.println("</body></html>");
    }
}