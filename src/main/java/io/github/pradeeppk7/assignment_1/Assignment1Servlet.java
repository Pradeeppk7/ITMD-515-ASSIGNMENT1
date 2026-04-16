
package io.github.pradeeppk7.assignment_1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@WebServlet("/Assignment1")
public class Assignment1Servlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String nameParam = request.getParameter("name");
        String safeName = escapeHtml(nameParam == null ? "" : nameParam.trim());
        if (safeName.isBlank()) safeName = "(name not provided)";

        String now = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><title>Assignment 1</title></head><body>");
        out.println("<h1>Assignment 1 - Servlet Demo</h1>");
        out.println("<p><b>Student Name:</b> " + safeName + "</p>");
        out.println("<p><b>Current Server Time:</b> " + now + "</p>");
        out.println("<p>Refresh the page to see the time update.</p>");
        out.println("</body></html>");
    }

    private static String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
