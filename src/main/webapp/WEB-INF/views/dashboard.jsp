<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<title>Admin Dashboard</title>

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/styles.css">
</head>

<body>

	<div class="layout">

		<aside class="sidebar">

			<h2>Student Portal</h2>

			<a href="${pageContext.request.contextPath}/students/dashboard">
				Dashboard </a> <a
				href="${pageContext.request.contextPath}/students/list"> Manage
				Students </a> <a href="${pageContext.request.contextPath}/students/new">
				Add Student </a>
			<form action="${pageContext.request.contextPath}/logout"
				method="post">
				<button type="submit">Logout</button>
			</form>

		</aside>

		<main class="main-content">

			<header class="topbar">
				<h2>Dashboard</h2>
				<span>Welcome, <c:out value="${sessionScope.fullname}" /></span>
			</header>

			<div class="stats-grid">

				<div class="stat-card">
					<h3>Total Students</h3>
					<h1>
						<c:out value="${totalStudents}" />
					</h1>
				</div>

				<div class="stat-card">
					<h3>Portal Status</h3>
					<h1>Active</h1>
				</div>

			</div>

			<div class="content-card">

				<h2>Quick Actions</h2>

				<a class="btn-primary"
					href="${pageContext.request.contextPath}/students/list"> View
					Students </a> <a class="btn-secondary"
					href="${pageContext.request.contextPath}/students/new"> Add
					Student </a>

			</div>

		</main>

	</div>

</body>
</html>