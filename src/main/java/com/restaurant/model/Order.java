package com.restaurant.model;

public class Order {

    private int orderId;
    private String customerName;
    private int tableNumber;
    private String items;
    private double totalBill;

    public Order() {}

    public Order(String customerName, int tableNumber, String items, double totalBill) {
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.items = items;
        this.totalBill = totalBill;
    }

    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getTableNumber() {
        return tableNumber;
    }
    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public String getItems() {
        return items;
    }
    public void setItems(String items) {
        this.items = items;
    }

    public double getTotalBill() {
        return totalBill;
    }
    public void setTotalBill(double totalBill) {
        this.totalBill = totalBill;
    }
}
