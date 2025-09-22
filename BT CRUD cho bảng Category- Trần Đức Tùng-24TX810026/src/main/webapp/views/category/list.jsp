<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head><title>Danh sách danh mục</title></head>
<body>
    <h1>Danh sách danh mục</h1>
    <a href="${pageContext.request.contextPath}/category/add">Thêm mới</a>
    <table border="1">
        <tr>
            <th>ID</th>
            <th>Tên</th>
            <th>Mô tả</th>
            <th>Ngày tạo</th>
            <th>Hành động</th>
        </tr>
        <c:forEach var="category" items="${categories}">
            <tr>
                <td>${category.id}</td>
                <td>${category.name}</td>
                <td>${category.description}</td>
                <td>${category.createddate}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/category/edit/${category.id}">Sửa</a>
                    <a href="${pageContext.request.contextPath}/category/delete/${category.id}" onclick="return confirm('Bạn có chắc?')">Xóa</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>