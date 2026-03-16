/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author emgallego
 */
import java.util.Scanner;
public class Vista {
    private Scanner scanner;
    
    public Vista(){
    scanner = new Scanner(System.in);
    }
    
    //metodo para  pedir  los numeros
    
    public int pedirNumero(String orden){
    System.out.println("Escribe el "+orden+" numero: ");
    return scanner.nextInt();
    
    }
    
    //metodo mostrarResultado
    public void mostrarResultado(int mayor, String mensajeIguales){
        System.out.println("<...........................>");
        System.out.println("<El número mayor de los tres números es: >"+ mayor);
        System.out.println(mensajeIguales);
        System.out.println("<...........................>");
    
    
    }
    
}
