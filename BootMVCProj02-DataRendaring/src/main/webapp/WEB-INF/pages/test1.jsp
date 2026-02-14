<%@ page isELIgnored="false" %>

<h1 style="color:green;text-align:center">Show_data.jsp</h1>
<br><b>Modal attributes are::<%=request.getAttribute("sysDate") %> , <%=request.getAttribute("age") %></b></br>
<br><b>Modal attributes are::${requestScope.sysDate} , ${requestScope.age}<b/></br>
<br><b>Modal attributes are::${sysDate}  ,  ${age}<b/></br>