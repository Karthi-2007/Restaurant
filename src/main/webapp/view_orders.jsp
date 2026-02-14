<%@ page import="java.util.*,com.restaurant.model.Order" %>

<h2>Orders</h2>

<table border="1">
<tr>
<th>ID</th><th>Name</th><th>Table</th><th>Items</th><th>Bill</th><th>Action</th>
</tr>

<%
List<Order> list = (List<Order>)request.getAttribute("orders");
for(Order o : list){
%>

<tr>
<td><%=o.getOrderId()%></td>
<td><%=o.getCustomerName()%></td>
<td><%=o.getTableNumber()%></td>
<td><%=o.getItems()%></td>
<td><%=o.getTotalBill()%></td>
<td>
<a href="update_order.jsp?id=<%=o.getOrderId()%>">Edit</a>
<a href="DeleteOrderServlet?id=<%=o.getOrderId()%>">Delete</a>
</td>
</tr>

<% } %>
</table>
