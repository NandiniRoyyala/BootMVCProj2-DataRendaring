<%@ page isELIgnored="false" %>
<%@taglib uri= "http://www.springframework.org/tags/form" prefix="form"%>




<h1 style="color:red;text-align:center">Student Registration Page</h1>


<frm:form  action="register" method="POST" modalAttribute="stud">
<table align="center" bgcolor="cyan">
<tr>
<td>Student number</td>
<td><frm:input path="sno"/></td>
</tr>

<tr>
<td>Student name</td>
<td><frm:input path="sname"/></td>
</tr>

<tr>
<td>Student Address</td>
<td><form input path="saddrs"/></td>
</tr>

<tr>
<td>Student Avg</td>
<td><frm:input type="text" name="avg"/></td>
</tr>

<tr>
<td colspan="2"><input type="submit" value="Register"></td>
 
</tr>
</table>
</frm:form>