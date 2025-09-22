package vn.iotstar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.daos.impl.UserDaoImpl;
import vn.iotstar.services.UserService;
import vn.iotstar.services.impl.UserServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@SuppressWarnings("serial")
@WebServlet("/register")
public class RegisterController extends HttpServlet {
    private static final Logger logger = LoggerFactory.getLogger(RegisterController.class);
    private UserService userService;

    @Override
    public void init() throws ServletException {
        try {
            userService = new UserServiceImpl(new UserDaoImpl());
            logger.info("Khởi tạo UserService thành công");
        } catch (Exception e) {
            logger.error("Lỗi khi khởi tạo UserService", e);
            throw new ServletException("Không thể khởi tạo UserService", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String username = req.getParameter("username");
        String fullname = req.getParameter("fullname");
        String phone = req.getParameter("phone");
        String confirmPassword = req.getParameter("confirmPassword");

        if (!password.equals(confirmPassword)) {
            req.setAttribute("alert", "Mật khẩu và xác nhận mật khẩu không khớp!");
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            return;
        }

        try {
            boolean success = userService.register(email, password, username, fullname, phone);
            if (success) {
                req.setAttribute("alert", "Đăng ký thành công! Vui lòng đăng nhập.");
                resp.sendRedirect(req.getContextPath() + "/login");
            } else {
                req.setAttribute("alert", "Đăng ký thất bại! Vui lòng kiểm tra lại thông tin.");
                req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            logger.error("Lỗi khi xử lý đăng ký cho username: {}", username, e);
            req.setAttribute("alert", "Đã xảy ra lỗi khi đăng ký. Vui lòng thử lại!");
            req.getRequestDispatcher("/views/register.jsp").forward(req, resp);
        }
    }
}