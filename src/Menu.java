import java.util.List;

public class Menu {
    private static String catalogAvto = "Ты можешь ознакомиться с нашим авто, напиши 'авто'";
    private static String testDrive = "Можешь устроить тест-драйв, напиши 'тест-авто'";
    public static void main(String[] args) {



    }

    public static void Showmenu(){
        System.out.println(catalogAvto);
        System.out.println(testDrive);
    }

    public static void Showcars(){
        for (Car car : Car.cars){
            System.out.println("Марка - " + Car.cars);
            System.out.println("Стоимость - " + Car.cars);
            System.out.println("Вместимость - " + Car.cars);
            System.out.println("Цвет - " + Car.cars);
        }
    }



}
