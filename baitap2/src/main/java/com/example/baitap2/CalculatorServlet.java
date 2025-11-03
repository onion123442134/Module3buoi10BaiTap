package com.example.baitap2;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet(name = "CalculatorServlet", urlPatterns = "/calculate")
public class CalculatorServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            double first = Double.parseDouble(request.getParameter("firstOperand"));
            double second = Double.parseDouble(request.getParameter("secondOperand"));
            String operator = request.getParameter("operator");

            double result = Calculator.calculate(first, second, operator);

            request.setAttribute("first", first);
            request.setAttribute("second", second);
            request.setAttribute("operator", operator);
            request.setAttribute("result", result);

            RequestDispatcher dispatcher = request.getRequestDispatcher("result.jsp");
            dispatcher.forward(request, response);

        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
            RequestDispatcher dispatcher = request.getRequestDispatcher("result.jsp");
            dispatcher.forward(request, response);
        }
    }
}