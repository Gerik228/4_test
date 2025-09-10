import static com.sun.tools.javac.util.StringUtils.toLowerCase;

public class Validator {


    public static Boolean test4MainMenu(Integer menu){

        boolean val;
          if(menu > 2){
              val = true;
          }
          if (menu < 0 ){
              val = true;
          }else {
              val = false;
          }

        /*  Думал валидатор по тексту сделать
        if(menu.equals("авто")){

            menu = "авто";

        }
        if(menu.equals("тест-авто")){

            menu = "тест-авто";

        }
        else{

            menu = "true";

        }*/



        return val;
    }
}
