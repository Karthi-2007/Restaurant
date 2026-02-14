package com.restaurant.servlet;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.restaurant.dao.*;
import com.restaurant.model.Order;

@WebServlet("/UpdateOrderServlet")
public class UpdateOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("orderId"));
        String name = req.getParameter("customerName");
        int table = Integer.parseInt(req.getParameter("tableNumber"));
        String items = req.getParameter("items");
        double bill = Double.parseDouble(req.getParameter("totalBill"));

        Order o = new Order();
        o.setOrderId(id);
        o.setCustomerName(name);
        o.setTableNumber(table);
        o.setItems(items);
        o.setTotalBill(bill);

        OrderDAO dao = new OrderDAOImpl();
        dao.updateOrder(o);

        res.sendRedirect("ViewOrderServlet");
    }
}
