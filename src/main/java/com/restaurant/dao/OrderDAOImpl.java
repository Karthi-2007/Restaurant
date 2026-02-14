package com.restaurant.dao;

import java.sql.*;
import java.util.*;
import com.restaurant.model.Order;
import com.restaurant.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    public void addOrder(Order order) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO orders(customername,tablenumber,items,totalbill) VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, order.getCustomerName());
            ps.setInt(2, order.getTableNumber());
            ps.setString(3, order.getItems());
            ps.setDouble(4, order.getTotalBill());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Order> getAllOrders() {
        List<Order> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM orders");
            while (rs.next()) {
                Order o = new Order();
                o.setOrderId(rs.getInt("orderid"));
                o.setCustomerName(rs.getString("customername"));
                o.setTableNumber(rs.getInt("tablenumber"));
                o.setItems(rs.getString("items"));
                o.setTotalBill(rs.getDouble("totalbill"));
                list.add(o);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Order getOrderById(int id) {
        Order o = null;
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM orders WHERE orderid=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                o = new Order();
                o.setOrderId(rs.getInt("orderid"));
                o.setCustomerName(rs.getString("customername"));
                o.setTableNumber(rs.getInt("tablenumber"));
                o.setItems(rs.getString("items"));
                o.setTotalBill(rs.getDouble("totalbill"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return o;
    }

    public void updateOrder(Order order) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "UPDATE orders SET customername=?,tablenumber=?,items=?,totalbill=? WHERE orderid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, order.getCustomerName());
            ps.setInt(2, order.getTableNumber());
            ps.setString(3, order.getItems());
            ps.setDouble(4, order.getTotalBill());
            ps.setInt(5, order.getOrderId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteOrder(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("DELETE FROM orders WHERE orderid=?");
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
