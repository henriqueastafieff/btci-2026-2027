import java.util.Scanner;
public class Main {
    //Variável global, privada, constante e estática
    private final static String WELCOME_MESSAGE  = "Ola, informe seu nome: ";
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ola, informe seu nome");
        String name = sc.next();
        System.out.println(name);
        System.out.println("Informe sua idade ");
        int idade = sc.nextInt();
        System.out.println(idade);
        sc.close();
}
}
