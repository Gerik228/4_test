import java.util.ArrayList;
import java.util.List;

public class Car {
    Integer price;
    Integer person;
    String  marka;
    String  color;
    Boolean engin_start = false;
    static List<Car> cars = new ArrayList<>();

    public Car (int price,int person,String  marka, String  color){
        this.price = price;
        this.person = person;
        this.marka = marka;
        this.color = color;


    }



    public static void main(String[] args) {
        cars.add(new Car(2900, 4, "Honda", "Black"));
        cars.add(new Car(2500, 3, "Suzuki", "Black"));
        cars.add(new Car(50, 20, "BMW", "White"));


    }






    public void engin_start(){
            engin_start = true;
            System.out.println("Заводим двигатель");
    }

    public void engin_stop(){
        engin_start = false;
        System.out.println("Глушим двигатель" );
    }
    public void stats(){
        System.out.println("Марка - " + marka);
        System.out.println("Стоимость - " + price);
        System.out.println("Вместимость - " + person);
        System.out.println("Цвет - " + color);
    }



    public void Showcars(){
        for (Car car : cars){
            System.out.println("Марка - " + marka);
            System.out.println("Стоимость - " + price);
            System.out.println("Вместимость - " + person);
            System.out.println("Цвет - " + color);
        }
    }










    public void engin_status(){
        if(engin_start){
            System.out.println("Двигатель запущен");
        }
        else {
            System.out.println("Двигатель не работает");
        }


    }









}

