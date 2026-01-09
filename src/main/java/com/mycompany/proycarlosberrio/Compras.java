
package com.mycompany.proycarlosberrio;

/**
 *
 * @author pc
 */
public class Compras {
    public static void main (String[]args){
        //Datos del cliente 
        String nombreCliente = "Carlos";
        //Compras realizadas
        double Compra1=100.0;
        double Compra2=200.0;
        double Compra3=300.0;
        //Calculos 
        double TotalCompras=Compra1+Compra2+Compra3;
        double PromedioCompras=TotalCompras/3;
        double Cuotas=TotalCompras/12;
        //Resultados
        System.out.println("Nombre  del  Cliente: " + nombreCliente);
        System.out.println("Total Compras: " + TotalCompras);
        System.out.println("promedio de Compras: " + PromedioCompras);
        System.out.println("Pago en 12 Cuotas: " + Cuotas);
        }
}
