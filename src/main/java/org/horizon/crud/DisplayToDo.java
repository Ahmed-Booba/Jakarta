package org.horizon.crud;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DisplayTodo")
public class DisplayToDo extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {


        HttpSession session = request.getSession();


        @SuppressWarnings("unchecked")
        List<String> todoList = (List<String>) session.getAttribute("todoList");

        // Set up the response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Your TODO List</h2>");

        if (todoList == null || todoList.isEmpty()) {
            out.println("<p>Your list is empty.</p>");
            out.println("<p>Number of tasks: 0</p>");
        } else {

            out.println("<p>Number of tasks: " + todoList.size() + "</p>");


            out.println("<ul>");
            for (int i = 0; i < todoList.size(); i++) {
                String task = todoList.get(i);


                out.print("<li>" + task + " ");

                out.println("<a href='DeleteTODO?order=" + i + "'>Delete</a></li>");
            }
            out.println("</ul>");
        }

        out.println("<br><a href='index.jsp'>Back to Home</a>");
        out.println("</body></html>");
    }
}