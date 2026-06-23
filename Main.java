import java.util.Scanner;

class Main{

    public static int calcDuty(int a, int b){
        int calcRes = ((a/100)+b*100);
        return calcRes;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Здравствуйте! Введите цену товара (в руб.): ");
        int price = scanner.nextInt();
        System.out.print("Введите вес товара (в кг): ");
        int weight = scanner.nextInt();
  
        int res = calcDuty(price, weight);
        System.out.println("Размер пошлины в рублях составит: " + res);


    }
}