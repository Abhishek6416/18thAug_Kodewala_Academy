package service;

import dao.UserDAO;
import util.EmailValidator;
import util.PasswordValidator;

public class UserService {

    UserDAO userDAO = new UserDAO();

    // REGISTER USER
    public void register(String name, String email, String password) {

        try {
            // Step 1: Check email
            if (!EmailValidator.isValid(email)) {
                System.out.println(" Invalid email");
                return;
            }

            // Step 2: Check password
            if (!PasswordValidator.isValid(password)) {
                System.out.println(" Weak password");
                return;
            }

            // Step 3: Save user
            boolean saved = userDAO.register(name, email, password);

            // Step 4: Result
            if (saved) {
                System.out.println(" Registration successful");
            } else {
                System.out.println(" Registration failed");
            }

        } catch (Exception e) {
            System.out.println(" Error during registration");
        }
    }

    // LOGIN USER
    public int login(String email, String password) {

        try {
            return userDAO.login(email, password);
        } catch (Exception e) {
            System.out.println(" Login failed");
            return -1;
        }
    }
}
