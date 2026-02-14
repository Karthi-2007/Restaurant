package com.restaurant.servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.restaurant.dao.*;
import com.restaurant.model.Order;

@WebServlet("/AddOrderServlet")
public class AddOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String name = req.getParameter("customerName");
        int table = Integer.parseInt(req.getParameter("tableNumber"));
        String items = req.getParameter("items");
        double bill = Double.parseDouble(req.getParameter("totalBill"));

        Order order = new Order(name, table, items, bill);
        OrderDAO dao = new OrderDAOImpl();
        dao.addOrder(order);

        res.sendRedirect("ViewOrderServlet");
    }
}
