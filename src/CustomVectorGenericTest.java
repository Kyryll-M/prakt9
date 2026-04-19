public class CustomVectorGenericTest {

    public static void main(String[] args) {
        System.out.println("=== Тестування CustomVector з Generics ===\n");


        System.out.println("1. Тестування з типом String:");
        try {
            CustomVector<String> stringVector = new CustomVector<>(5);
            stringVector.add("Яблуко");
            stringVector.add("Банан");
            stringVector.add("Вишня");
            System.out.println("   Вектор рядків: " + stringVector);
            System.out.println("   Перший елемент: " + stringVector.getFirst());
            System.out.println("   Останній елемент: " + stringVector.getLast());
            System.out.println("   Розмір: " + stringVector.size());
            System.out.println("   Ємність: " + stringVector.capacity());
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();

        System.out.println("2. Тестування з типом Integer:");
        try {
            CustomVector<Integer> intVector = new CustomVector<>(10);
            for (int i = 1; i <= 5; i++) {
                intVector.add(i * 10);
            }
            System.out.println("   Вектор чисел: " + intVector);
            System.out.println("   Сума елементів: " + sumVector(intVector));
            System.out.println("   Елемент за індексом 2: " + intVector.get(2));
            System.out.println("   Розмір: " + intVector.size());
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();


        System.out.println("3. Тестування з типом Double:");
        try {
            CustomVector<Double> doubleVector = new CustomVector<>(5);
            doubleVector.add(3.14);
            doubleVector.add(2.718);
            doubleVector.add(1.414);
            System.out.println("   Вектор дробових чисел: " + doubleVector);
            System.out.println("   Середнє значення: " + averageVector(doubleVector));
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();


        System.out.println("4. Тестування з типом Boolean:");
        try {
            CustomVector<Boolean> boolVector = new CustomVector<>(3);
            boolVector.add(true);
            boolVector.add(false);
            boolVector.add(true);
            System.out.println("   Вектор булевих значень: " + boolVector);
            System.out.println("   Кількість true: " + countTrue(boolVector));
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();


        System.out.println("5. Тестування з власним класом Person:");
        try {
            CustomVector<Person> personVector = new CustomVector<>(5);
            personVector.add(new Person("Іван", 25));
            personVector.add(new Person("Марія", 30));
            personVector.add(new Person("Петро", 35));
            System.out.println("   Вектор осіб: " + personVector);
            System.out.println("   Ім'я першої особи: " + personVector.getFirst().getName());
            System.out.println("   Вік останньої особи: " + personVector.getLast().getAge());
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();


        System.out.println("6. Тестування з різними типами (Object):");
        try {
            CustomVector<Object> mixedVector = new CustomVector<>(5);
            mixedVector.add("Рядок");
            mixedVector.add(42);
            mixedVector.add(3.14);
            mixedVector.add(true);
            mixedVector.add(new Person("Олег", 28));
            System.out.println("   Змішаний вектор: " + mixedVector);
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();


        System.out.println("7. Демонстрація типобезпеки:");
        try {
            CustomVector<String> safeVector = new CustomVector<>(3);
            safeVector.add("Тільки");
            safeVector.add("рядки");
            safeVector.add("тут");
            // safeVector.add(42); // Помилка компіляції!
            System.out.println("   Типобезпечний вектор: " + safeVector);
            System.out.println("   Довжина першого рядка: " + safeVector.get(0).length());
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();


        System.out.println("8. Тестування з null значеннями:");
        try {
            CustomVector<String> nullVector = new CustomVector<>(3);
            nullVector.add("Перший");
            nullVector.add(null);
            nullVector.add("Останній");
            System.out.println("   Вектор з null: " + nullVector);
            System.out.println("   Індекс null: " + nullVector.indexOf(null));
        } catch (InvalidCapacityException | VectorFullException | ElementNotFoundException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();


        System.out.println("9. Тестування видалення та заміни:");
        try {
            CustomVector<String> testVector = new CustomVector<>(5);
            testVector.add("A");
            testVector.add("B");
            testVector.add("C");
            testVector.add("D");
            System.out.println("   Початковий вектор: " + testVector);

            String removed = testVector.remove(2);
            System.out.println("   Видалено елемент за індексом 2: " + removed);
            System.out.println("   Після видалення: " + testVector);

            String old = testVector.set(1, "Z");
            System.out.println("   Замінено елемент " + old + " на Z");
            System.out.println("   Після заміни: " + testVector);
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();


        System.out.println("10. Тестування очищення:");
        try {
            CustomVector<String> clearVector = new CustomVector<>(5);
            clearVector.add("X");
            clearVector.add("Y");
            clearVector.add("Z");
            System.out.println("   До очищення: " + clearVector);
            clearVector.clear();
            System.out.println("   Після очищення: " + clearVector);
            System.out.println("   Чи порожній? " + clearVector.isEmpty());
        } catch (InvalidCapacityException | VectorFullException e) {
            System.out.println("   Помилка: " + e.getMessage());
        }
        System.out.println();

        System.out.println("=== Тестування завершено ===");
    }

    private static int sumVector(CustomVector<Integer> vector) {
        int sum = 0;
        for (int i = 0; i < vector.size(); i++) {
            sum += vector.get(i);
        }
        return sum;
    }

    private static double averageVector(CustomVector<Double> vector) {
        double sum = 0;
        for (int i = 0; i < vector.size(); i++) {
            sum += vector.get(i);
        }
        return sum / vector.size();
    }

    private static int countTrue(CustomVector<Boolean> vector) {
        int count = 0;
        for (int i = 0; i < vector.size(); i++) {
            if (vector.get(i)) {
                count++;
            }
        }
        return count;
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }

    @Override
    public String toString() {
        return name + "(" + age + ")";
    }
}