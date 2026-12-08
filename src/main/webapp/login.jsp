<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
	<div class="auth-container">
		<div class="auth-card">
			<h2>Student Login Port</h2>
			<p class="subtitle">Welcome back! please login</p>

			<c:if test="${param.registered=='1'}">
				<div class="success">Registration suucfully Completed</div>
			</c:if>

			<c:if test="${not empty error}">
				<div class="error">
					<c:out value="${error}"></c:out>
				</div>
			</c:if>

			<form action="${pageContext.request.contextPath}/login" method="post">
				<label>Enter Email Address</label> <input type="email" name="email"
					placeholder="ENter Email Address" required> <label>Enter
					Password</label> <input type="password" name="password"
					placeholder="ENter password" required>
				<button type="submit" class="btn-primary">Login</button>
			</form>

			<p class="auth-footer">
				Dont Have an Account ? <a
					href="${pageContext.request.contextPath}/register.jsp">Register
					Here</a>
			</p>
		</div>

	</div>
</body>
</html>