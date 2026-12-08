<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>

<head>

<title>My Profile</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/styles.css">

</head>

<body>

	<div class="auth-container">

		<div class="auth-card">

			<h1>My Profile</h1>

			<div class="profile-avatar">
				<c:out value="${student.fullname.substring(0,1)}" />
			</div>

			<h2>
				<c:out value="${student.fullname}" />
			</h2>

			<div class="profile-info">

				<p>
					<strong>Student ID:</strong>
					<c:out value="${student.id}" />
				</p>

				<p>
					<strong>Email:</strong>
					<c:out value="${student.email}" />
				</p>

				<p>
					<strong>Contact:</strong>
					<c:out value="${student.contact}" />
				</p>

				<p>
					<strong>Role:</strong>
					<c:out value="${student.role}" />
				</p>

			</div>

			<form action="${pageContext.request.contextPath}/logout"
				method="post">

				<button type="submit">Logout</button>

			</form>

		</div>

	</div>

</body>
</html>