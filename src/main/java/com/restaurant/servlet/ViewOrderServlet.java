package com.restaurant.servlet;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

import com.restaurant.dao.*;
import com.restaurant.model.Order;

@WebServlet("/ViewOrderServlet")
public class ViewOrderServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        OrderDAO dao = new OrderDAOImpl();
        List<Order> list = dao.getAllOrders();
        req.setAttribute("orders", list);

        RequestDispatcher rd =
                req.getRequestDispatcher("view_orders.jsp");
        rd.forward(req, res);
    }
}
