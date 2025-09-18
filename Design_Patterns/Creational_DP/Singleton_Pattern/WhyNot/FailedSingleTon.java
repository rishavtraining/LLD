package Creational_DP.Singleton_Pattern.WhyNot;
public class FailedSingleTon {
    public static void main(String[] args) {
        DbRequestCounter dbRequestCounter1 = new DbRequestCounter();
        dbRequestCounter1.setCount();

        DbRequestCounter dbRequestCounter2 = new DbRequestCounter();
        dbRequestCounter2.setCount();

        System.out.println(dbRequestCounter2.getCount());
    }
}
