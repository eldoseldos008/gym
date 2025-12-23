public class Gym {
    private String name;
    private String address;
    private int maxCapacity;
    private boolean isOpen24Hours;

    public Gym() {
        this.name = "Неизвестный зал";
        this.address = "Адрес не указан";
        this.maxCapacity = 50;
        this.isOpen24Hours = false;
    }

    public Gym(String name, String address, int maxCapacity) {
        this.name = name;
        this.address = address;
        this.maxCapacity = maxCapacity;
        this.isOpen24Hours = false;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public boolean isOpen24Hours() {
        return isOpen24Hours;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setMaxCapacity(int maxCapacity) {
        if (maxCapacity > 0) {
            this.maxCapacity = maxCapacity;
        }
    }

    public void setOpen24Hours(boolean open24Hours) {
        this.isOpen24Hours = open24Hours;
    }

    public void displayGymInfo() {
        System.out.println("=== Информация о тренажерном зале ===");
        System.out.println("Название: " + name);
        System.out.println("Адрес: " + address);
        System.out.println("Максимальная вместимость: " + maxCapacity + " человек");
        System.out.println("Круглосуточный: " + (isOpen24Hours ? "Да" : "Нет"));
        System.out.println("================================");
    }

    public boolean canAcceptNewMember(int currentMembers) {
        if (currentMembers < maxCapacity) {
            System.out.println("Можно принять нового клиента. Свободных мест: " + (maxCapacity - currentMembers));
            return true;
        } else {
            System.out.println("Зал переполнен! Невозможно принять нового клиента.");
            return false;
        }
    }

    public double calculateOccupancyPercentage(int currentMembers) {
        if (maxCapacity > 0) {
            return (currentMembers * 100.0) / maxCapacity;
        }
        return 0.0;
    }
}