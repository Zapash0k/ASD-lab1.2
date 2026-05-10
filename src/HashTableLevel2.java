public class HashTableLevel2 {

    private Trapezoid[] table;
    private int size;

    public HashTableLevel2(int size) {
        this.size = size;
        table = new Trapezoid[size];
    }

    // Перше хешування
    private int hash1(int key) {
        return key % size;
    }

    // Друге хешування
    private int hash2(int key) {
        return 1 + (key % (size - 1));
    }

    // Вставка з подвійним хешуванням
    public boolean insert(Trapezoid trapezoid) {

        int key = trapezoid.getKey();

        int index = hash1(key);

        if (table[index] == null) {
            table[index] = trapezoid;
            return true;
        }

        int step = hash2(key);

        for (int i = 1; i < size; i++) {

            int newIndex = (index + i * step) % size;

            if (table[newIndex] == null) {
                table[newIndex] = trapezoid;
                return true;
            }
        }

        return false;
    }

    // Виведення
    public void printTable() {

        System.out.println("\nХЕШ-ТАБЛИЦЯ (2 РІВЕНЬ)");

        for (int i = 0; i < size; i++) {

            System.out.printf("%2d : ", i);

            if (table[i] == null) {
                System.out.println("Порожньо");
            }
            else {
                System.out.printf(
                        "Key=%d  %s\n",
                        table[i].getKey(),
                        table[i]
                );
            }
        }
    }
}