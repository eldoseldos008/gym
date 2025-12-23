public class Trainer {
    private String name;
    private String specialization;
    private int yearsOfExperience;
    private double hourlyRate;

    public Trainer() {
        this.name = "Тренер не назначен";
        this.specialization = "Общая подготовка";
        this.yearsOfExperience = 1;
        this.hourlyRate = 1000.0;
    }

    public Trainer(String name, String specialization, int yearsOfExperience) {
        this.name = name;
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;

        if (yearsOfExperience >= 5) {
            this.hourlyRate = 2500.0;
        } else if (yearsOfExperience >= 3) {
            this.hourlyRate = 1800.0;
        } else {
            this.hourlyRate = 1200.0;
        }
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience >= 0) {
            this.yearsOfExperience = yearsOfExperience;
        }
    }

    public void setHourlyRate(double hourlyRate) {
        if (hourlyRate > 0) {
            this.hourlyRate = hourlyRate;
        }
    }

    public void displayTrainerInfo() {
        System.out.println("=== Информация о тренере ===");
        System.out.println("Имя: " + name);
        System.out.println("Специализация: " + specialization);
        System.out.println("Опыт работы: " + yearsOfExperience + " лет");
        System.out.println("Ставка в час: " + hourlyRate + " руб.");
        System.out.println("========================");
    }

    public double calculateSessionCost(int hours) {
        if (hours > 0) {
            double totalCost = hourlyRate * hours;
            System.out.println("Стоимость тренировки с " + name + " на " + hours + " час(ов): " + totalCost + " руб.");
            return totalCost;
        } else {
            System.out.println("Ошибка: количество часов должно быть положительным!");
            return 0.0;
        }
    }

    public String getQualificationLevel() {
        if (yearsOfExperience >= 5) {
            return "Старший тренер";
        } else if (yearsOfExperience >= 3) {
            return "Тренер";
        } else {
            return "Помощник тренера";
        }
    }
}