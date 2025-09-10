import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import static com.sun.tools.javac.util.StringUtils.toLowerCase;
import static java.awt.SystemColor.menu;


public class Main {
    static boolean inputmenu = false;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String searchMarka; /* Переменная для поиска в массиве  */
        int menu;

        System.out.println("Привет! Ты посетил наш магазин");




           do {
                /* Показываем из меню  */
                Menu.Showmenu();
               Car.;
                /* Ввыбор из меню  */
                menu = input.nextInt();
                System.out.println(menu);
                inputmenu = Validator.test4MainMenu(menu);


            } while (inputmenu);



        if (menu == 1){
            Menu.Showcars();

        }
        if (menu == 2){

           Menu.Showcars();
            System.out.println("Необходимо выбрать авто из списка");
            searchMarka = input.nextLine();
            if (searchMarka == null ){
                System.out.println("Необходимо выбрать авто из списка");

            }
        }else {

            System.out.println("Пум-Пум");
        }








    }
}