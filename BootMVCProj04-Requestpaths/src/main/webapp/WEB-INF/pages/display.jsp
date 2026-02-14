<%@page isELIgnored="false" import="java.util.*"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1 style="color:blue;text-align:center">Result page</h1>

<b>Result is :: ${resultmsg}</b><br>
<br> <a href="./">home<img src="https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRtras4fgoqMPo0WFS2xTxqsvzS6Zln_hEDzfxUwkZ9HpOEbWHKFoK6-Gk&s" width="100"height="100"></a>

</b>
<hr>



<br>MOdal Attributes:: ${name},${age}</b>

<hr>
<b>Modal Attributes::${nickNames},<br><%=Arrays.toString(((String[])request.getAttribute("nickNames"))) %>
   <br> ${friends}</b> <br>
  <br> ${phones}</b> <br>
  <br> ${idDetails}</b> <br>

</b>
<hr>

<br>
<br> model attributes :: <br>
 <c:if test="${!empty nickName}">
 <c:forEach var="nn" items="${nickNames}">
 ${nn}<br>
 </c:forEach>
 </c:if><br>
 
 <c:if test="${!empty friends}">
 <c:forEach var="ff" items="${friends}">
 ${ff}<br>
 </c:forEach>
 </c:if><br>
 
 
 <c:if test="${!empty phones}">
 <c:forEach var="ph" items="${phones}">
 ${ph}<br>
 </c:forEach>
 </c:if><br>
 
 
 <c:if test="${!empty idDetails}">
 <c:forEach var="id" items="${idDetails}">
 <br>{id.key}= ${id.value}
 </c:forEach>
 </c:if>
 
 
 

