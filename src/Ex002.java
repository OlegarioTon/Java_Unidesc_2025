import java.util.Scanner;

public class Ex002 {
    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        System.out.println("Digite a altura do triangulo:");
        float altura = leia.nextFloat();
        System.out.println("Digite a base  do triangulo:");
        float base = leia.nextFloat();
        float area = (altura*base)/2;

        System.out.println("area:"+area);
    }



}
