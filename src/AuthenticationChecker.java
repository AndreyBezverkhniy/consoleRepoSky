import exception.WrongLoginException;
import exception.WrongPasswordException;

public class AuthenticationChecker {
    private static boolean isEnglishChar(char ch) {
        if (Character.toLowerCase(ch) >= 'a' && Character.toLowerCase(ch) <= 'z') {
            return true;
        }
        return false;
    }

    private static boolean checkSpelling(String string) {
        if (string == null || string.isEmpty() || string.length() > 20) {
            return false;
        }
        for (int i = 0; i < string.length(); i++) {
            char character = string.charAt(i);
            if (Character.isDigit(character) || isEnglishChar(character) || character == '_') {
                continue;
            }
            return false;
        }
        return true;
    }

    public static void checkAuth(String login, String password, String confirmPassword) {
        if (!checkSpelling(login)) {
            throw new WrongLoginException("login must be from 1 to 20 characters of _, digits or english letters");
        }
        if (!checkSpelling(password)) {
            throw new WrongPasswordException("password must be from 1 to 20 characters of _, digits or english letters");
        }
        if (!password.equals(confirmPassword)) {
            throw new WrongLoginException("confirmPassword must be equal to password");
        }
    }
}
