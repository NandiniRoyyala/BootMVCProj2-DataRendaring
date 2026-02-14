<%@ page isELIgnored="false"%>

<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1 style="color:red;text-align:center">report page</h1>

<c:choose>
<c:when test="${!empty listVO}">
<table border="1" bgcolor="cyan" align="center">
<tr bgcolor="gerren">
<th>empno</th>
<th>name</th>
<th>addrs</th>
<th>sal</th>
<th>Operations</th>
</tr>
<c:forEach  var="vo" items="${listVO}">
<tr>
<td>${vo.empno}</td>
<td>${vo.name}</td>
<td>${vo.addrs}</td>
<td>${vo.sal}</td>
<td><a href="emp_edit?no=${vo.empno}"></a><img src="images/flower.jpeg"width="30" height="30">
                   &nbsp;&nbsp;&nbsp;&nbsp;
                   <a href="emp_remove?no=${vo.empno}"></a><img src="images/siva.jpeg"width="30" height="30">
                   </a></td>
</tr>
</c:forEach>
<c:otherwise>
        <h1 style="color:red;text-align:center">record not found</h1>
</c:otherwise>
</table>
</c:when>
</c:choose>