package vector_matrices;
import java.util.Scanner;
public class Vector_matrices {
    public static void main(String[] args) {
        // Crear un vector
        Scanner sc=new Scanner(System.in);
        int [] cali = new int [10];
        int n, noM=0;
        double s=0,p;
        String pre;
        // Ingrese 10 calificacion 
            System.out.println("Ingrese calificacion");
        for(int i=0;i<10;i++){
            cali[i]=sc.nextInt();
            
        }
            System.out.println("El quinto valor es "+cali[4]);
            System.out.println("El ultimo valor es "+cali[9]);
            System.out.println("El octavo valor es "+cali[7]);    
        for(int i=9;i>=0;i--){
             System.out.println(cali[i]);
        }
        do{
        System.out.println("¿Que nota quiere ver?");
        n=sc.nextInt();
        System.out.println("La nota el posicion " + n +" es " +cali[n-1]);
        s=s+cali[n-1];
            System.out.println("¿Desea seguir viendo calificaciones?");
            pre=sc.next().toUpperCase(); 
        noM++;
    }while(pre.equals("SI"));      
        p=s/noM;
        System.out.println("La suma es "+s);
        System.out.println("Se mostraron "+noM);
        System.out.println("El promedio es "+p);
    }
}
