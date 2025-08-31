import taxes.USNIncome;
import taxes.USNIncomeMinusExpenses;

public class Main {
    public static void main(String[] args) {
        // Создаем компании с разными системами налогообложения
        Company company1 = new Company("ООО Ромашка", new USNIncome());
        Company company2 = new Company("ИП Иванов", new USNIncomeMinusExpenses());

        // Тестируем движение денег
        company1.shiftMoney(100000);
        company1.shiftMoney(-30000);
        company1.shiftMoney(50000);

        company2.shiftMoney(200000);
        company2.shiftMoney(-80000);
        company2.shiftMoney(-20000);

        // Выводим текущие состояния
        System.out.println("До уплаты налогов:");
        System.out.println(company1.getTitle() + ": доходы=" + company1.getDebit() + ", расходы=" + company1.getCredit());
        System.out.println(company2.getTitle() + ": доходы=" + company2.getDebit() + ", расходы=" + company2.getCredit());

        // Уплачиваем налоги
        company1.payTaxes();
        company2.payTaxes();

        // Проверяем обнуление счетчиков
        System.out.println("\nПосле уплаты налогов:");
        System.out.println(company1.getTitle() + ": доходы=" + company1.getDebit() + ", расходы=" + company1.getCredit());
        System.out.println(company2.getTitle() + ": доходы=" + company2.getDebit() + ", расходы=" + company2.getCredit());

        // Тестируем смену системы налогообложения
        System.out.println("\nТестируем смену системы налогообложения:");
        company1.setTaxSystem(new USNIncomeMinusExpenses());
        company1.shiftMoney(100000);
        company1.shiftMoney(-40000);
        company1.payTaxes();

        // Тестируем случай с отрицательным налогом
        System.out.println("\nТестируем случай, когда расходы больше доходов:");
        company2.shiftMoney(50000);
        company2.shiftMoney(-100000);
        company2.payTaxes();
    }
}