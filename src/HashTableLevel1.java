public class HashTableLevel1 {

    private Trapezoid[] table;
    private int size;

    public HashTableLevel1(int size) {
        this.size = size;
        table = new Trapezoid[size];
    }

    // Хеш-функція (метод ділення)
    private int hash(int key) {
        return key % size;
    }

    // Вставка
    public boolean insert(Trapezoid trapezoid) {

        int index = hash(trapezoid.getKey());

        if (table[index] != null) {
            return false;
        }

        table[index] = trapezoid;

        return true;
    }

    // Виведення
    public void printTable() {

        System.out.println("\nХЕШ-ТАБЛИЦЯ (1 РІВЕНЬ)");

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