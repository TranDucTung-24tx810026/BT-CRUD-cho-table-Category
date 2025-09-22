package vn.iotstar.services.impl;

import org.mindrot.jbcrypt.BCrypt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import vn.iotstar.daos.UserDao;
import vn.iotstar.models.UserModel;
import vn.iotstar.services.UserService;

public class UserServiceImpl implements UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        if (userDao == null) {
            throw new IllegalArgumentException("UserDao không thể null");
        }
        this.userDao = userDao;
    }

    @Override
    public UserModel login(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            logger.warn("Đăng nhập thất bại: Username hoặc password rỗng");
            return null;
        }

        try {
            UserModel user = userDao.findByUserName(username);
            if (user != null && BCrypt.checkpw(password, user.getPassword())) {
                logger.info("Đăng nhập thành công cho username: {}", username);
                return user;
            }
            logger.warn("Đăng nhập thất bại: Username {} không tồn tại hoặc mật khẩu sai", username);
            return null;
        } catch (Exception e) {
            logger.error("Lỗi khi đăng nhập cho username: {}", username, e);
            return null;
        }
    }

    @Override
    public boolean register(String email, String password, String username, String fullname, String phone) {
        if (email == null || email.trim().isEmpty() || 
            password == null || password.trim().isEmpty() || 
            username == null || username.trim().isEmpty() || 
            fullname == null || fullname.trim().isEmpty() || 
            phone == null || phone.trim().isEmpty()) {
            logger.warn("Đăng ký thất bại: Một hoặc nhiều trường đầu vào rỗng");
            return false;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            logger.warn("Đăng ký thất bại: Email {} không hợp lệ", email);
            return false;
        }

        if (password.length() < 8) {
            logger.warn("Đăng ký thất bại: Mật khẩu phải có ít nhất 8 ký tự");
            return false;
        }

        try {
            if (userDao.checkExistUsername(username)) {
                logger.warn("Đăng ký thất bại: Username {} đã tồn tại", username);
                return false;
            }
            if (userDao.checkExistEmail(email)) {
                logger.warn("Đăng ký thất bại: Email {} đã tồn tại", email);
                return false;
            }
            if (userDao.checkExistPhone(phone)) {
                logger.warn("Đăng ký thất bại: Số điện thoại {} đã tồn tại", phone);
                return false;
            }

            long millis = System.currentTimeMillis();
            java.sql.Date date = new java.sql.Date(millis);
            String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
            UserModel newUser = new UserModel(0, email, username, fullname, hashedPassword, null, 5, phone, date);
            userDao.insert(newUser);
            logger.info("Đăng ký thành công cho username: {}", username);
            return true;
        } catch (Exception e) {
            logger.error("Lỗi khi đăng ký người dùng: {}", username, e);
            return false;
        }
    }

    @Override
    public UserModel findByUserName(String username) {
        return userDao.findByUserName(username);
    }

    @Override
    public void insert(UserModel user) {
        userDao.insert(user);
    }

    @Override
    public boolean checkExistEmail(String email) {
        return userDao.checkExistEmail(email);
    }

    @Override
    public boolean checkExistUsername(String username) {
        return userDao.checkExistUsername(username);
    }

    @Override
    public boolean checkExistPhone(String phone) {
        return userDao.checkExistPhone(phone);
    }
}