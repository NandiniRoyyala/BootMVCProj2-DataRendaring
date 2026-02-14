<%@ page isELIgnored="false" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<c:choose>
<c:when test="${!empty empsList}">
<h1 style="color:red;text-align:center">Employee Report</h1>
<table border="1"align="center"bgcolor="cyan">

<te style="color:red"><th>empno</th><th>ename</th><th>job</th><th>sal</th><th>deptno</th>
<c:forEach var="emp"items="${empsList}">
<tr style="color:blue">
<td>${emp.empno}</td>
<td>${emp.ename}</td>
<td>${emp.job}</td>
<td>${emp.sal}</td>
<td>${emp.deptno}</td>
<td><a href="emp_edit?no=${emp.empno}"><img src="image/edit.png" width="30" height="30"></a>
<a href="emp_delete?no=${emp.empno}"><img src="images/delete.png"width="30" height="30"></a></td>
</tr>


</c:forEach>
</table>
</c:when>
<c:otherwise>
<h1 style="color:red;text-align:center">Employee Not Found</h1>

</c:otherwise>
</c:choose>
<center>
<a href="emp_add"><img src="images/add.png"width="40"height="50px">Add Employee</a>&nbsp;&nbsp;&nbsp;
<a href="./"><img src="images/home.png"width="40px"height="50px">Home</a>

</center>