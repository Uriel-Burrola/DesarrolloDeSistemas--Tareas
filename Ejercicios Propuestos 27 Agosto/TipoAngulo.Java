import java.util.Scanner;

class TipoAngulo{

    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        int op = 1;

        do {
            System.out.print("Ingrese el angulo en grados: ");
            int angulo = sc.nextInt();
            sc.nextLine();
            System.out.println(" ");
            
            if (angulo < 90){
                System.out.println("El angulo es una angulo Obtuso. \n");
            } else if (angulo == 90) {
                System.out.println("El angulo es un angulo Recto. \n");
            } else {
                System.out.println("El angulo es un angulo Agudo. \n");
            }

            System.out.println("Continuar ¿?  1.Si  2.NO");
            op = sc.nextInt();
            sc.nextLine();

        } while (op == 1);
        
    }
}