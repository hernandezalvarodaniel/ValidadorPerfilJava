import java.util.Scanner;

public class ValidadorPerfilUsuario {
    public static void main(String[] args) {
        //inicializar scanner
        Scanner sc= new Scanner(System.in);
        //Declarar y asignar variables
        System.out.println("Dime tu nombre:");
        String nombreUsuario=sc.nextLine();
        System.out.println("Dime tu edad:");
        int edad=sc.nextInt();
        sc.nextLine();
        System.out.println("Dime el saldo de tu cuenta:");
        double saldoCuenta=sc.nextDouble();
        sc.nextLine();
        System.out.println("¿Eres premium? (true|false)");
        boolean esPremium=sc.nextBoolean();
        sc.nextLine();

        //Acceso exclusivo
        boolean accesoExclusivo= (edad>=18)&& esPremium;
        //califica promoción
        boolean calificaPromocion= (saldoCuenta>1000)||(edad<25);
        //perfil Incompleto
        boolean perfilInCompleto=(saldoCuenta==0)||(!(nombreUsuario.equals("invitado")));
        //perfil ActivoTotal
        boolean perfilActivoTotal= (!perfilInCompleto)&&(accesoExclusivo||calificaPromocion);

        //Salida de datos
        System.out.println("Resultados: ");
        System.out.println("¿tiene acceso exclusivo?\n" +accesoExclusivo);
        System.out.println("¿Calificas a la promoción?\n" +calificaPromocion);
        System.out.println("¿Tu perfil esta incompleto?\n"+perfilInCompleto);
        System.out.println("¿Tu perfil esta activo?\n"+perfilActivoTotal);
        sc.close();
    }
}
