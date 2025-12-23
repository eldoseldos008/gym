public class Member {
    private String fullName;
    private int memberId;
    private String membershipType;
    private int monthsSubscribed;

    public Member() {
        this.fullName = "Неизвестный клиент";
        this.memberId = 0;
        this.membershipType = "Стандарт";
        this.monthsSubscribed = 1;
    }

    public Member(String fullName, int memberId, String membershipType) {
        this.fullName = fullName;
        this.memberId = memberId;
        this.membershipType = membershipType;
        this.monthsSubscribed = 1;
    }

    public String getFullName() {
        return fullName;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMembershipType() {
        return membershipType;
    }

    public int getMonthsSubscribed() {
        return monthsSubscribed;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setMemberId(int memberId) {
        if (memberId > 0) {
            this.memberId = memberId;
        }
    }

    public void setMembershipType(String membershipType) {
        this.membershipType = membershipType;
    }

    public void setMonthsSubscribed(int monthsSubscribed) {
        if (monthsSubscribed > 0) {
            this.monthsSubscribed = monthsSubscribed;
        }
    }

    public void displayMemberInfo() {
        System.out.println("=== Информация о клиенте ===");
        System.out.println("ФИО: " + fullName);
        System.out.println("ID клиента: " + memberId);
        System.out.println("Тип абонемента: " + membershipType);
        System.out.println("Активен месяцев: " + monthsSubscribed);
        System.out.println("Ежемесячный платеж: " + calculateMonthlyPayment() + " руб.");
        System.out.println("==========================");
    }

    public void extendMembership(int months) {
        if (months > 0) {
            this.monthsSubscribed += months;
            System.out.println(fullName + " продлил(а) абонемент на " + months + " месяц(ев).");
            System.out.println("Общая продолжительность: " + monthsSubscribed + " месяц(ев).");
        } else {
            System.out.println("Ошибка: количество месяцев должно быть положительным!");
        }
    }

    public double calculateMonthlyPayment() {
        switch (membershipType.toLowerCase()) {
            case "премиум":
                return 3000.0;
            case "стандарт":
                return 2000.0;
            case "эконом":
                return 1500.0;
            case "дневной":
                return 1000.0;
            default:
                return 2000.0;
        }
    }

    public double calculateTotalPayment() {
        return calculateMonthlyPayment() * monthsSubscribed;
    }
}