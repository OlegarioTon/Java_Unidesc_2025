public class Aula001 {
    public static void main(String[] args) {
        int a= 5;
        int b= 10;
        int c= 0;

        System.out.println("valor de A:"+a+"valor de B:"+b);

        c=a;
        b=c;
        a=c;

        System.out.println("valor de A:"+a+"valor de B:"+b);
    }
}
