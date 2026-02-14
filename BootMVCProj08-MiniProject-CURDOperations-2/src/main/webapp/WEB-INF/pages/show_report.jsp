<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1 style="color:red; text-align:center;">Report Page</h1>

<c:choose>
  <c:when test="${!empty listVO}">
    <table border="1" bgcolor="cyan" align="center">
      <tr bgcolor="green">
        <th>Emp No</th>
        <th>Name</th>
        <th>Address</th>
        <th>Salary</th>
        <th>Operations</th>
      </tr>
      <c:forEach var="vo" items="${listVO}">
        <tr>
          <td>${vo.empno}</td>
          <td>${vo.name}</td>
          <td>${vo.addrs}</td>
          <td>${vo.sal}</td>
          <td>
            <a href="emp_edit?no=${vo.empno}">
              <img src="images/flower.jpeg" width="30" height="30" alt="Edit">
            </a>
            &nbsp;&nbsp;&nbsp;&nbsp;
            <a href="emp_remove?no=${vo.empno}">
              <img src="images/siva.jpeg" width="30" height="30" alt="Delete">
            </a>
          </td>
        </tr>
      </c:forEach>
    </table>
  </c:when>
  <c:otherwise>
    <h1 style="color:red; text-align:center;">Record Not Found</h1>
  </c:otherwise>
</c:choose>
