<%@ page isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h1 style="color:red;text-align:center">Report Page</h1>

<c:choose>
  <c:when test="${!empty listVO}">
    <table border="1" bgcolor="cyan" align="center">
      <tr>
        <th>id</th>
        <th>name</th>
        <th>addrs</th>
        <th>category</th>
        <th>fee</th>
        <th>operations</th>
      </tr>

      <c:forEach var="vo" items="${listVO}">
        <tr>
          <td>${vo.id}</td>
          <td>${vo.name}</td>
          <td>${vo.addrs}</td>
          <td>${vo.category}</td>
          <td>${vo.fee}</td>
          <td>
            <a href="edit?no=${vo.id}"><img src="images/edit.jpeg" alt="Edit" width="30" height="30"></a>
            <a href="remove?no=${vo.id}"><img src="images/delete.jpeg" alt="Delete" width="30" height="30"></a>
          </td>
        </tr>
      </c:forEach>

    </table>
  </c:when>

  <c:otherwise>
    <h1 style="color:red;text-align:center">Actor not found</h1>
  </c:otherwise>
</c:choose>


<br>
<h1 style="color:green;text-align:center;text-decoration:blink;">${resultMsg}</h1>

<br><br>

<h1 style="text-align:center"><a href="register"><img src="images/addactor.jpeg">Add actor</a></h1>

<br><br>

<h1 style="text-align:center"><a href="./"><img src="images/home.jpeg"></a></h1>/