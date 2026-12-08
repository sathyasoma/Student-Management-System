<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

      <div class="auth-container">
      
         <div class="auth-card">
              <h2>Create account</h2>
              <p class="subtitle">join our Student Management Portal</p>
              
              <c:if test="${not empty error }">
                  <div class="error">
                     <c:out value="${error}"></c:out>
                  </div>
                </c:if>
                
                <form action="${pageContext.request.contextPath}/register" method="post">
                
                <label>Full Name</label>
                <input
                type="text"
                name="fullname"
                placeholder="Enter Full Name"
                minlength="3"
                maxlength="100"
                required
                >
                <label>Email</label>
                <input
                type="email"
                name="email"
                placeholder="Enter Email"
                maxlength="50"
                required
                >
                <label>Password</label>
                <input
                type="password"
                name="password"
                placeholder="Enter Password"
                minlength="8"
                required
                >
                <label>Contact</label>
                <input
                type="tel"
                name="contact"
                placeholder="enter contact number"
                pattern="[6-9][0-9]{9}"
                required
                >
                
               
               <button type="submit" class="btn-primary">REGISTER</button> 
                
                </form>
                <p class="auth-footer">
                Alredy Registered?
                <a href="${pageContext.request.contextPath}/login.jsp">Login</a>
                </p>
         </div>
      </div>

</body>
</html>