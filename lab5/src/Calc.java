package lab5.src;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Calc
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("--- Калькулятор с обработкой исключений ---");

        while (running)
        {
            try
            {
                System.out.print("Введите первое число: ");
                double a = scanner.nextDouble();

                System.out.print("Введите второе число: ");
                double b = scanner.nextDouble();

                System.out.print("Введите операцию (+ - * /): ");
                String op = scanner.next();

                double result;

                switch (op)
                {
                    case "+":
                        result = a + b;
                        break;
                    case "-":
                        result = a - b;
                        break;
                    case "*":
                        result = a * b;
                        break;
                    case "/":
                        if (b == 0)
                            throw new ArithmeticException("Деление на 0");
                        result = a / b;
                        break;
                    default:
                        System.out.println("Неизвестная операция: " + op);
                        continue;
                }

                System.out.println("Результат: " + result);

            }
            catch (InputMismatchException ime)
            {
                System.out.println("Ошибка формата: необходимо число!");
                scanner.nextLine();

            }
            catch (ArithmeticException ae)
            {
                System.out.println("Арифметическая ошибка: " + ae.getMessage());

            }
            finally
            {
                System.out.println("--- Итерация завершена ---\n");
            }

            System.out.print("Продолжить? (y/n): ");
            String answer = scanner.next();
            if (answer.equalsIgnoreCase("n"))
                running = false;
        }

        scanner.close();
        System.out.println("Выход...");
    }
}
