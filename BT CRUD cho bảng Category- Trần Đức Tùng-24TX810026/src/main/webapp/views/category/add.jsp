<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Thêm danh mục</title></head>
<body>
    <h1>Thêm danh mục mới</h1>
    <form action="${pageContext.request.contextPath}/category/add" method="post">
        <label>Tên:</label><input type="text" name="name" required><br>
        <label>Mô tả:</label><input type="text" name="description"><br>
        <input type="submit" value="Thêm">
    </form>
    <a href="${pageContext.request.contextPath}/category">Quay lại</a>
</body>
</html>