package BANCARIO;

import java.util.Scanner;
//import base.titular.Cliente;
//import base.Cuenta;


public class OperacionesBanco {
    private Banco banco;

    public OperacionesBanco(){
    this.banco = new Banco();
    }
    public void opcionesMenu(){
        Scanner scDelMenu = new Scanner(System.in);
            int opcion= 0;
       
            
         while (opcion != 3) {
            System.out.println("--------------------------------------------------");
            System.out.println("-Bienvenido este es el menú del banco ");
            System.out.println("--------------------------------------------------");
            System.out.println("1. si desea crear una cuenta");
            System.out.println("2. si desea consultar su saldo");
            System.out.println("3. salir");
            System.out.print("Seleccione una opción: ");
            
        opcion = scDelMenu.nextInt();
            scDelMenu.nextLine();

        
           
        switch (opcion) {
                case 1:
                 
                    System.out.println("para crear una cuenta nueva debe de ingresar los siguientes datos en el siguiente orden");
                    System.out.println(" nombrecompleto "); 
                    scDelMenu.nextInt();
                    System.out.println( "tipo de identificacion"); 
                    scDelMenu.nextInt();
                    System.out.println( "telefono de contcto");
                    scDelMenu.nextInt();
                    System.out.println( "saldo inicial ");
                    scDelMenu.nextInt();                 
                    System.out.println("cuenta creada exitosamente");
                    break;

                  
                case 2:
                   System.out.println("para consultar su saldo porfavor ingrese los siguientes datos:");
                   System.out.println("numero de cuentaa:");
                   scDelMenu.nextInt();
                   System.out.println("Contraseña");
                   scDelMenu.nextInt();
                   break;


                case 3:
                    System.out.println("esta saliendo del programa");
                    break;
                default:
                    System.out.println("esa opcion no existe");
     
                }
           
                scDelMenu.close();
            } 

     



         
             
         }
        public Banco getBanco() {
        return banco;
    }
        public void setBanco(Banco banco) {
        this.banco = banco;
 }

        
}




    

