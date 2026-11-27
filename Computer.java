import java.io.IOException;
import java.util.Scanner;

public class Computer {
    static double result = 0;
    public static String name = "";
    public static String user = "Hello";

    public static void main(String[] args) throws Exception {
        System.setOut(new java.io.PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        try (Scanner sc = new Scanner(System.in)) {

            System.out.println("Hello, please type your name in:");

            name = sc.nextLine();
            if (name.contains("/stop")) {
                System.exit(0);
            }
            int number = (int) (Math.random() * 10000000) + 1;
            System.out.println(name + ", hello! Would You like a password for this?");
            if (number == 23416352) {
                System.out.println(
                        "An interesting tip! You can actually type <<no>> in diferent languages! Try it out! just avoid using words which have \nnein\n아니요\nnon\nнет\n不\nno soy\nno sono\nhayır\nいいえ\nno eu\nbəli\nʻaʻole.");
            }
            String response = sc.nextLine().toLowerCase();
            String password = "0";
            if (response.contains("yes")) {
                System.out.println("Please, type Your password in:");
                password = sc.nextLine();

                while (password.equals("0")) {
                    System.out.println("You can't do that, sorry! Try again.");
                    password = sc.nextLine();
                }

            } else if (response.contains("nein")) {

                System.out.println("Oh? Sind Sie Deutscher/Deutsche?");
            } else if (response.contains("아니요")) {
                System.err.println("어머, 한국인이세요?");
            } else if (response.contains("non")) {
                System.out.println("Oh? Vous êtes français?");
            } else if (response.contains("нет")) {
                System.out.println("О, вы русский?");
            } else if (response.contains("不")) {
                System.out.println("哦，你是中国人吗？");
            } else if (response.contains("no") && response.contains("soy")) {
                System.out.println("Oh? Eres español?");
            } else if (response.contains("no") && response.contains("sono")) {
                System.out.println("Oh? Sei italiano?");
            } else if (response.contains("hayır")) {
                System.out.println("Oh? Siz Türk müsünüz?");
            } else if (response.contains("いいえ")) {
                System.out.println("あ、あなたは日本人ですか？");
            } else if (response.contains("no") && response.contains("eu")) {
                System.out.println("Oh? Você é português ou brasileiro?");
            } else if (response.contains("bəli")) {
                System.out.println("Siz də azərbaycanlısınız?");
            } else if (response.contains("ʻaʻole")) {
                System.out.println("ʻĀ, he Hawaiʻi anei ʻoe?");
            }

            System.out.println("Okay then. Shutting down...");
            Thread.sleep(1000);

            if (!password.equals("0")) {

                System.out.println("Hello again! Please, type Your password in:");
                String justChecking = sc.nextLine();

                while (!justChecking.equals(password)) {
                    System.out.println("Oh no! It's not correct! Please, try again...");
                    justChecking = sc.nextLine();
                }
            }

            System.out.println("Nice to see You.");
            Thread.sleep(500);

            System.out.println("Which app would You like to use?");
            Thread.sleep(500);
            System.out.println("\n>>> Calculator\n>>> Unicode\n>>> Paint\n>>> Others will be added soon...");
            String App = sc.nextLine().toLowerCase();

            if (App.contains("calculator")) {

                System.out.println(
                        "Which one? (Addition, Subtraction, Division, Multiplication, Remainder, Sine, Cosine, Tangent, Cotangent, Absolute, Power, Root)");
                String Symbol = sc.nextLine().toLowerCase();

                System.out.println("First number:");
                double first = sc.nextDouble();

                System.out.println("Second number:");
                double second = sc.nextDouble();
                sc.nextLine();

                System.out.println("Please, wait...");
                Thread.sleep(100);

                if (Symbol.contains("addition")) {

                    result = first + second;

                } else if (Symbol.contains("subtraction")) {

                    result = first - second;

                } else if (Symbol.contains("multiplication")) {

                    result = first * second;

                } else if (Symbol.contains("division")) {

                    result = first / second;

                } else if (Symbol.contains("remainder")) {

                    result = first % second;

                } else if (Symbol.contains("cosine") || Symbol.contains("sine") || Symbol.contains("tangent")
                        || Symbol.contains("cotangent")) {

                    double first_ = Math.toRadians(first);

                    if (Symbol.contains("sine")) {
                        result = Math.sin(first_);
                    }

                    if (Symbol.contains("cosine")) {
                        result = Math.cos(first_);
                    }

                    if (Symbol.contains("tangent")) {
                        result = Math.tan(first_);
                    }

                    if (Symbol.contains("cotangent")) {
                        result = Math.cos(first_) / Math.sin(first_);
                    }

                } else if (Symbol.contains("absolute")) {

                    result = Math.abs(first);

                } else if (Symbol.contains("power")) {

                    result = Math.pow(first, second);

                } else if (Symbol.contains("root")) {

                    result = Math.sqrt(first);

                }
                try {
                    System.out.println("The result is:");
                    Thread.sleep(100);
                    if (result % 1 == 0) {
                        System.out.println((int) result);
                    } else {
                        System.out.println(result);
                    }
                } catch (ArithmeticException | NumberFormatException e) {
                    System.out.println("Oh, You want something that even maths doesn't allow! Sorry!");
                }

            }
            if (App.contains("unicode")) {
                System.out.println(
                        "Please, input numbers or symbols when You press Tab and these to get the Unicode symbol:");
                String unicode = sc.nextLine();
                char ch = (char) Character.toChars(Integer.parseInt(unicode, 16))[0];
                System.out.println(ch);
            }
            if (App.contains("paint")) {
                try {

                    ProcessBuilder pb = new ProcessBuilder(
                            "python",
                            "C:\\Users\\use\\Downloads\\Coding folder\\drawing.py");

                    pb.inheritIO();

                    Process process = pb.start();

                    int exitCode = process.waitFor();
                    System.out.printf("In a few seconds, please!\n%s", exitCode);

                } catch (IOException | InterruptedException e) {
                    System.err.println("Error running paint application: " + e.getMessage());
                }
            }
            if (App.contains("cool game")) {
                ProcessBuilder compile = new ProcessBuilder(
                        "g++",
                        "code.cpp",
                        "-o",
                        "main");

                compile.inheritIO();
                Process c = compile.start();
                c.waitFor();

                ProcessBuilder run = new ProcessBuilder(
                        "main.exe");

                run.inheritIO();
                Process r = run.start();
                r.waitFor();
                System.out.printf("Hello, %s.\n", name);
            }
            if (App.contains("run a cmd command")) {
                System.out.println("Type Your command, please: ");
                String command = sc.nextLine();
                ProcessBuilder pb = new ProcessBuilder();
                pb.command("cmd", "/c", command);
                try {
                    Process process = pb.start();
                    process.waitFor();
                } catch (IOException | InterruptedException e) {
                    e.printStackTrace();
                    System.err.println(
                            "Oh! Looks like CMD (short for command prompt) doesn't like to work for now! Sorry!");
                }

            }

        }
    }
}