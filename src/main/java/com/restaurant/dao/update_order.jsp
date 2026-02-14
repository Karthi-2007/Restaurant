<%@ page import="com.restaurant.dao.*,com.restaurant.model.Order" %>

<%
int id = Integer.parseInt(request.getParameter("id"));
OrderDAO dao = new OrderDAOImpl();
Order o = dao.getOrderById(id);
%>

<h2>Update Order</h2>

<form action="UpdateOrderServlet" method="post">

<input type="hidden" name="orderId" value="<%=o.getOrderId()%>">

Customer Name:
<input type="text" name="customerName" value="<%=o.getCustomerName()%>"><br>

Table Number:
<input type="number" name="tableNumber" value="<%=o.getTableNumber()%>"><br>

Items:
<textarea name="items"><%=o.getItems()%></textarea><br>

Total Bill:
<input type="text" name="totalBill" value="<%=o.getTotalBill()%>"><br>

<input type="submit" value="Update">

</form>
