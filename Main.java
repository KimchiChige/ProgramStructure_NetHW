import java.util.Scanner;

class Main{

    public static int calcDuty(int price, int weight){
        int calcResult = ((price/100)+weight*100);
        return calcResult;
    }
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Здравствуйте! Введите цену товара (в руб.): ");
        int price = scanner.nextInt();
        System.out.print("Введите вес товара (в кг): ");
        int weight = scanner.nextInt();
  
        int result = calcDuty(price, weight);
        System.out.println("Размер пошлины в рублях составит: " + result);


    }
}
