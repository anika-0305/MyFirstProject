package tbcTest;


//    public class JavaTest {

//        public static void main(String[] args) {
//            System.out.println("Hello World");
//        }

        //A.1 result is: 50(because 10 is more than 5 and first condition is true)
//        public static void main(String[] args) {
//            int x = 10;
//            int y = 5;
//            int result = 0;
//            if (x > y) {
//                result = x * y;
//            } else {
//                result = x + y;
//            }
//            System.out.println(result);
//        }

//        A.2 result is: 1, 2, 3, 4 (The loop will run as long as the condition count <= 4 is true)

//        public static void main(String[] args) {
//            int count = 1;
//            while (count <= 4) {
//                System.out.println(count);
//                count++;
//            }

//            A.3 result is: The loop executes 4 times.
//            word.length() is 4. i = 0 to i = 3 (because i < 4).
            //i = 0: word.charAt(0) is 'J', so 'J' is printed.
            //i = 1: word.charAt(1) is 'a', so 'a' is printed.
            //i = 2: word.charAt(2) is 'v', so 'v' is printed.
            //i = 3: word.charAt(3) is 'a', so 'a' is printed.
//            public static void main(String[] args) {
//            String word = "Java";
//            for (int i = 0; i < word.length(); i++) {
//                System.out.println(word.charAt(i));
//            }
//
//        }


import java.util.Scanner;

public class LoginSimulation {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String username;
        String password;
        int attempts = 3;

        int attemptNumber = 1;

        while (attempts > 0) {
            System.out.println("enter username");
            username = scanner.nextLine();

            System.out.println("enter password");
            password = scanner.nextLine();

            if (username.equals("admin") && password.equals("1234")) {
                System.out.println("Login successful");
                break;
            } else {
                System.out.println("Attempt " + attemptNumber + ": Login failed");
                attempts--;
                attemptNumber++;
            }

            if (attempts == 0) {
                System.out.println("Account locked");
            }
        }
    }
}










