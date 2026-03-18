import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        tempConverter();
    }
    public static void tempConverter() {
        Scanner sc = new Scanner(System.in);
        boolean isOn = true;
        while (isOn){
        double temp1 = 0;
        double temp2 = 0;
        boolean isCorrectChar1 = false;
        boolean isCorrectChar2 = false;
        boolean isCorrectOn = false;
        char type1 = ' ';
        char type2 = ' ';
            System.out.println("Введите температуру: ");
            temp1 = sc.nextDouble();
            sc.nextLine();
            while (!isCorrectChar1) {
                System.out.println("Выберите шкалу(C-цельсий,F-фаренгейт): ");
                type1 = sc.nextLine().toUpperCase().charAt(0);
                if (type1 != 'C' && type1 != 'F') {
                    System.out.println("Неправильный ввод!Попробуйте ещё раз!");
                    System.out.println();
                } else {
                    isCorrectChar1 = true;
                }
            }
            while (!isCorrectChar2) {
                System.out.println("В какую шкалу конвертировать?C-цельсий,F-фаренгейт: ");
                type2 = sc.nextLine().toUpperCase().charAt(0);
                if (type2 != 'C' && type2 != 'F') {
                    System.out.println("Неверный ввод!Попробуйте ещё раз!");
                    System.out.println();
                } else if (type1 == type2) {
                    System.out.println("Ошибка!Обе выбранные шкалы одинаковые!Попробуйте ещё раз!");
                    System.out.println();
                } else {
                    isCorrectChar2 = true;
                }
            }
            if (type1 == 'C' && type2 == 'F') {
                temp2 = ((temp1 * 9)/ 5) + 32;
                System.out.println(temp1 +" "+type1 + " = " + temp2 +" "+type2);
                System.out.println();
            } else if (type1 == 'F' && type2 == 'C') {
                temp2 = ((temp1 - 32) * 5) / 9;
                System.out.println(temp1 +" "+type1 + " = " + temp2 +" "+type2);
                System.out.println();
            }
            int choice=0;
            while(!isCorrectOn){
                System.out.println("Хотите продолжить?\n 1-да \n 2-нет");
                System.out.println();
                choice=sc.nextInt();
                sc.nextLine();
                if(choice!=1&&choice!=2){
                    System.out.println("Некорректный ввод!Попробуйте ещё раз!");
                    System.out.println();
                }else if(choice==1){
                    isCorrectOn=true;
                }else if(choice==2){
                    isCorrectOn=true;
                    isOn=false;
                    System.out.println("Завершение работы....");
                }
            }
        }
    }
}