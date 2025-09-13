import exception.WrongLoginException;
import exception.WrongPasswordException;

public class Main {
    public static void main(String[] args) {
        String authSets[][] = new String[][]{
                {"12345678901234567890123", "q1", "q1"},
                {"", "q1", "q1"},
                {"login_1$%^", "q1", "q1"},
                {"login_1", "12345678901234567890123", "12345678901234567890123"},
                {"login_1", "", ""},
                {"login_1", "password_1%^&", "password_1%^&"},
                {"login_1", "password_1", "qwe"},
                {"login_1", "password_1", "password_1"},
        };
        for (int i = 0; i < authSets.length; i++) {
            try {
                System.out.println("Attempt " + (i + 1));
                System.out.println("login:\t " + authSets[i][0]);
                System.out.println("password:\t " + authSets[i][1]);
                System.out.println("confirmPassword: " + authSets[i][2]);
                AuthenticationChecker.checkAuth(authSets[i][0], authSets[i][1], authSets[i][2]);
                System.out.println("Success");
            } catch (WrongLoginException e) {
                System.out.println("WrongLoginException> " + e.getMessage());
            } catch (WrongPasswordException e) {
                System.out.println("WrongPasswordException> " + e.getMessage());
            } finally {
                System.out.println("Attempt " + (i + 1) + " finished");
                System.out.println();
            }
        }
    }
}
