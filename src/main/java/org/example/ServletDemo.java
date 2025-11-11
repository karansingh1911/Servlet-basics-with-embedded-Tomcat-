package org.example;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class ServletDemo extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res) {
        System.out.println("In doGet...");
        try {
            res.setContentType("text/html");
            PrintWriter out = res.getWriter();
            out.println("<h2>Welcome to the Home Page (GET Request)</h2>");
            out.println("<p>This page is served using <b>doGet()</b>.</p>");
            out.println("<hr>");
            out.println("<form action='/home' method='POST'>");
            out.println("Enter your name: <input type='text' name='username'/>"); // input field name is the parameter name
            out.println("<input type='submit' value='Submit via POST'/>");
            out.println("</form>");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void doPost(HttpServletRequest req, HttpServletResponse res) {
        System.out.println("In doPost...");
        try {
            res.setContentType("text/html");
            PrintWriter out = res.getWriter();

            // Retrieve data sent in the POST request
            String username = req.getParameter("username");

            // Respond to the client
            out.println("<h2>POST Request Received</h2>");
            if (username != null && !username.trim().isEmpty()) {
                out.println("<p>Hello, <b>" + username + "</b>! 👋</p>");
            } else {
                out.println("<p>No name provided 😅</p>");
            }
            out.println("<a href='/home'>Go Back</a>");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}