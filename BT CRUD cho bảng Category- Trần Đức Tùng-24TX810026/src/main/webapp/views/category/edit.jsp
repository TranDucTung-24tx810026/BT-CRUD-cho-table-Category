<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Sửa danh mục</title></head>
<body>
    <h1>Sửa danh mục</h1>
    <form action="${pageContext.request.contextPath}/category/edit/${category.id}" method="post">
        <label>Tên:</label><input type="text" name="name" value="${category.name}" required><br>
        <label>Mô tả:</label><input type="text" name="description" value="${category.description}"><br>
        <input type="submit" value="Cập nhật">
    </form>
    <a href="${pageContext.request.contextPath}/category">Quay lại</a>
</body>
</html>