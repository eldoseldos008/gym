public class Main {
    public static void main(String[] args) {
        System.out.println("=== СИСТЕМА УПРАВЛЕНИЯ ТРЕНАЖЕРНЫМ ЗАЛОМ ===\n");

        Gym gym1 = new Gym("PowerHouse Gym", "ул. Спортивная, 15", 100);
        gym1.setOpen24Hours(true);

        Gym gym2 = new Gym("Fitness Life", "пр. Здоровья, 42", 60);

        Member member1 = new Member("Иван Петров", 101, "Премиум");
        Member member2 = new Member("Мария Иванова", 102, "Стандарт");
        Member member3 = new Member();
        member3.setFullName("Алексей Смирнов");
        member3.setMemberId(103);
        member3.setMembershipType("Эконом");

        Trainer trainer1 = new Trainer("Анна Сидорова", "Силовые тренировки", 6);
        Trainer trainer2 = new Trainer("Дмитрий Козлов", "Кардио и функциональный тренинг", 2);

        System.out.println("\n--- ИНФОРМАЦИЯ О ЗАЛАХ ---");
        gym1.displayGymInfo();
        gym2.displayGymInfo();

        System.out.println("\n--- ПРОВЕРКА ЗАПОЛНЕННОСТИ ЗАЛА ---");
        int currentMembers = 85;
        gym1.canAcceptNewMember(currentMembers);
        System.out.println("Заполненность зала: " + String.format("%.1f", gym1.calculateOccupancyPercentage(currentMembers)) + "%");

        System.out.println("\n--- ИНФОРМАЦИЯ О КЛИЕНТАХ ---");
        member1.displayMemberInfo();
        member2.displayMemberInfo();
        member3.displayMemberInfo();

        System.out.println("\n--- ПРОДЛЕНИЕ АБОНЕМЕНТОВ ---");
        member1.extendMembership(6);
        member2.extendMembership(3);

        System.out.println("\n--- РАСЧЕТ ОПЛАТЫ ---");
        System.out.println(member1.getFullName() + " общая оплата: " + member1.calculateTotalPayment() + " руб.");
        System.out.println(member2.getFullName() + " общая оплата: " + member2.calculateTotalPayment() + " руб.");

        System.out.println("\n--- ИНФОРМАЦИЯ О ТРЕНЕРАХ ---");
        trainer1.displayTrainerInfo();
        trainer2.displayTrainerInfo();

        System.out.println("\n--- РАСЧЕТ СТОИМОСТИ ТРЕНИРОВОК ---");
        trainer1.calculateSessionCost(2);
        trainer2.calculateSessionCost(1);

        System.out.println("\n--- КВАЛИФИКАЦИЯ ТРЕНЕРОВ ---");
        System.out.println(trainer1.getName() + ": " + trainer1.getQualificationLevel());
        System.out.println(trainer2.getName() + ": " + trainer2.getQualificationLevel());

        System.out.println("\n=== ИТОГИ ===");
        System.out.println("1. Создано тренажерных залов: 2");
        System.out.println("2. Зарегистрировано клиентов: 3");
        System.out.println("3. Работает тренеров: 2");
        System.out.println("4. Самый дорогой абонемент: Премиум (" + member1.calculateMonthlyPayment() + " руб./мес)");
        System.out.println("5. Самый опытный тренер: " + trainer1.getName() + " (" + trainer1.getYearsOfExperience() + " лет опыта)");

        System.out.println("\n=== ПРОГРАММА ЗАВЕРШЕНА ===");
    }
}