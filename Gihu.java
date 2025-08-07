import java.util.Scanner;
public class Gihu{
    private Scanner sc;
    public static void main(String[] args) {


        Gihu run= new Gihu();
        run.init();




    }
    
    public  void init (){

        this.sc=new Scanner(System.in);
        System.out.println("Coloca un umero porfa");
        int a= this.sc.nextInt();
        System.out.println("Coloca un segundo numero porfa");
        int b= this.sc.nextInt();
        int responseSum = sum(a, b);
        int responseMulti = multi(a, b);
        System.out.println("Resultado suma "+responseSum);
        System.out.println("Resultado multi "+responseMulti);
        if (a==b){
            System.out.println("los dos nuermos on igulaes");

        }
        else if (b>a){

            System.out.println("el segundo nuermo es mayor");
        

        }
        else{

            System.out.println("el priemr numero es mayor");
        }        
    }

     
    public int multi(int numeroA, int numeroB) {
        int response = 0;
        response = numeroA * numeroB;
        return response;
    }

    public int sum(int numeroA, int numeroB) {
        int response = 0;
        response = numeroA + numeroB;
        return response;
    }












}

