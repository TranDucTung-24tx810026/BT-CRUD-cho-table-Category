package vn.iotstar.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import vn.iotstar.models.UserModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

@WebServlet({"/home"})
public class HomeController extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        UserModel user = (session != null) ? (UserModel) session.getAttribute("account") : null;

        if (user != null) {
            req.setAttribute("account", user);
            logger.info("Hiển thị trang home cho username: {}", user.getUsername());
            req.getRequestDispatcher("/views/home.jsp").forward(req, resp);
        } else {
            logger.warn("Truy cập home mà không đăng nhập, chuyển hướng tới login");
            resp.sendRedirect(req.getContextPath() + "/login");
        }
    }
}