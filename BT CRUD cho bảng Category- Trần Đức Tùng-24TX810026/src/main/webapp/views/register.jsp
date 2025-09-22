<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<form action="register" method="post">
    <h2>Tạo tài khoản mới</h2>
    <c:if test="${alert != null}">
        <h3 class="alert alert-danger">${alert}</h3>
    </c:if>
    <section>
        <label class="input login-input">
            <div class="input-group">
                <span class="input-group-addon"><i class="fa fa-user"></i></span>
                <input type="text" placeholder="Tài khoản" name="username" class="form-control">
            </div>
        </label>
    </section>
    <section>
        <label class="input login-input">
            <div class="input-group">
                <span class="input-group-addon"><i class="fa fa-user"></i></span>
                <input type="text" placeholder="Họ và tên" name="fullname" class="form-control">
            </div>
        </label>
    </section>
    <section>
        <label class="input login-input">
            <div class="input-group">
                <span class="input-group-addon"><i class="fa fa-envelope"></i></span>
                <input type="email" placeholder="Nhập Email" name="email" class="form-control">
            </div>
        </label>
    </section>
    <section>
        <label class="input login-input">
            <div class="input-group">
                <span class="input-group-addon"><i class="fa fa-phone"></i></span>
                DESKTOP-2F6BH1O\DATA<input type="text" placeholder="Số điện thoại" name="phone" class="form-control">
            </div>
        </label>
    </section>
    <section>
        <label class="input login-input">
            <div class="input-group">
                <span class="input-group-addon"><i class="fa fa-lock"></i></span>
                <input type="password" placeholder="Mật khẩu" name="password" class="form-control">
            </div>
        </label>
    </section>
    <section>
        <label class="input login-input">
            <div class="input-group">
                <span class="input-group-addon"><i class="fa fa-lock"></i></span>
                <input type="password" placeholder="Nhập lại mật khẩu" name="confirmPassword" class="form-control">
            </div>
        </label>
    </section>
    <section>
        <button type="submit" class="btn btn-primary">Tạo tài khoản</button>
    </section>
    <section>
        <a href="${pageContext.request.contextPath}/login">Nếu bạn đã có tài khoản? Đăng nhập</a>
    </section>
</form>