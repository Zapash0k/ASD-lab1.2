import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть розмір хеш-таблиці: ");
        int size = scanner.nextInt();

        // ======================================
        // ПЕРШИЙ РІВЕНЬ
        // ======================================

        HashTableLevel1 table1 =
                new HashTableLevel1(size);

        System.out.println(
                "\n=== ДОДАВАННЯ БЕЗ КОЛІЗІЙ ==="
        );

        for (int i = 0; i < size; i++) {

            Trapezoid trapezoid =
                    new Trapezoid();

            boolean inserted =
                    table1.insert(trapezoid);

            if (inserted) {
                System.out.println(
                        "Елемент додано"
                );
            }
            else {
                System.out.println(
                        "Колізія! Елемент не додано"
                );
            }
        }

        table1.printTable();


        // ======================================
        // ДРУГИЙ РІВЕНЬ
        // ======================================

        HashTableLevel2 table2 =
                new HashTableLevel2(size);

        System.out.println(
                "\n=== ДОДАВАННЯ З ПОДВІЙНИМ ХЕШУВАННЯМ ==="
        );

        for (int i = 0; i < size; i++) {

            Trapezoid trapezoid =
                    new Trapezoid();

            boolean inserted =
                    table2.insert(trapezoid);

            if (inserted) {
                System.out.println(
                        "Елемент додано"
                );
            }
            else {
                System.out.println(
                        "Не вдалося розв’язати колізію"
                );
            }
        }

        table2.printTable();

        scanner.close();
    }
}