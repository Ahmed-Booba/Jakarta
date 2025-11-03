package org.horizon.crud;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/DeleteTODO")
public class DeleteToDo extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String orderStr = request.getParameter("order");
        int order = -1;

        try {
            order = Integer.parseInt(orderStr);
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid task order.");
            return;
        }

        HttpSession session = request.getSession();
        @SuppressWarnings("unchecked")
        List<String> todoList = (List<String>) session.getAttribute("todoList");

        if (todoList != null && order >= 0 && order < todoList.size()) {
            todoList.remove(order);
        }

        response.sendRedirect("DisplayTodo");
    }
}