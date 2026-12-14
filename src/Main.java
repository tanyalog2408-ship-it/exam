public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel();

        Room r1 = new Room(101, "Standard", 2, 500000, true);
        Room r2 = new Room(102, "Standard", 3, 700000, false);
        Room r3 = new Room(201, "Lux", 2, 1500000, true);
        Room r4 = new Room(202, "Lux", 4, 2000000, true);
        Room r5 = new Room(301, "Suite", 6, 3500000, true);
        Room r6 = new Room(103, "Standard", 1, 400000, true);

        hotel.add(r1);
        hotel.add(r2);
        hotel.add(r3);
        hotel.add(r4);
        hotel.add(r5);
        hotel.add(r6);

        System.out.println("Все номера:");
        hotel.getAll().forEach(System.out::println);

        System.out.println("\nПоиск номера 201:");
        hotel.findByNumber(201).ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Не найден")
        );

        System.out.println("\nСвободные номера для 2 гостей (по цене):");
        System.out.println(hotel.freeNumbersFor(2));

        System.out.println("\nГруппировка по типу:");
        hotel.groupByType().forEach((type, list) -> {
            System.out.println(type + ":");
            list.forEach(r -> System.out.println("  " + r));
        });

        System.out.println("\nУдаление номера 103: " + hotel.remove(103));
        System.out.println("Удаление несуществующего 999: " + hotel.remove(999));

        try {
            new Room(-5, "Standard", 2, 500000, true);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка конструктора: " + e.getMessage());
        }

        try {
            hotel.add(new Room(101, "Lux", 3, 900000, true));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }
    }
}