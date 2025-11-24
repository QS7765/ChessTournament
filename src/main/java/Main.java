import commands.Commands;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {



        Scanner scanner = new Scanner(System.in);

        Commands commands = new Commands();

        while (true) {
            System.out.println("Вітаємо вас на змаганнях по шахмату!\n" +
                               "Оберіть дію:\n" +
                               "     1. Подивитися список участників\n" +
                               "     2. Знайти гравця\n" +
                               "     3. Записатися на змагання\n" +
                               "     4. Вийти");
            int i = scanner.nextInt();
            scanner.nextLine();
            if (i == 4) {
                scanner.close();
                break;
            }
            switch (i) {
                case 1:
                    commands.select();
                    System.out.println("Натисніть ENTER, щоб повернутися в меню!");
                    scanner.nextLine();
                    break;
                case 2:
                    System.out.println("Введіть номер гравця!");
                    commands.findMemmber(scanner.nextInt());
                    System.out.println("Натисніть ENTER, щоб повернутися в меню!");
                    scanner.nextLine();
                    scanner.nextLine();
                    break;
                case 3:
                    System.out.println("Введіть ваше імя!");
                    String name = scanner.nextLine();
                    System.out.println("Введіть ваше прізвище !");
                    String surname=scanner.nextLine();
                    System.out.println("Введіть вашу ел. пошту!");
                    String email = scanner.nextLine();
                    int number = commands.addMember(name,surname,email);

                    System.out.println("Вітаю в грі!\n" +
                                       "Ви гравець за номером "+ number);
                    System.out.println("Натисніть ENTER, щоб повернутися в меню!");

                    scanner.nextLine();
                    break;
                default:
                    System.out.println("Невірна команда!");
                    break;
            }
        }


    }
}
