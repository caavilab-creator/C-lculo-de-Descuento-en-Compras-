/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejemplouno;

/**
 *
 * @author ADMINISTRATOR//Carlos Avila B.
 */
public class CalculoDescuento {

    public static void main(String[] args) 
    {
     // Inicializamos los valores para las compras.         
    double valorCompra1 = 300;
    double valorCompra2 = 300;  
     // --- Inicio de la demostración del descuento por defecto ---
        System.out.println("-----Descuento en Compras-----");   
        System.out.println("Descuento por defecto 10% ");
     // Llamamos al método sobrecargado que aplica el 10% por defecto.
        double descuento1 = calcularDescuento(valorCompra1);
     // Calculamos el monto final restando el descuento del valor original.    
        double montoFinall = valorCompra1 - descuento1;
        System.out.println("Valor de la Primera Compra : $ " + valorCompra1); 
     //Utilizamos la plantilla String.format"%.2f" que asegura que el valor se muestre con dos decimales para representar dinero.
        System.out.println("Valor del descuenmto (10%): $ " + String.format("%.2f", descuento1));
        System.out.println("Precio final a Pagar : $ " + String.format("%.2f", montoFinall));
        System.out.println("-----------------------------------------------------------");
     // --- Inicio de la demostración del descuento explícito ---    
        System.out.println("Descuento Explicito (15%)");
     // Definimos una variable para el porcentaje de descuento deseado.    
        double porcentajeElegido = 15.0;
     // Llamamos al método completo, pasándole explícitamente el porcentaje.    
        double descuento2 = calcularDescuento (valorCompra2,porcentajeElegido );
     // Calculamos el monto final de la segunda compra.    
        double montoFinal2 = valorCompra2 - descuento2;
        System.out.println("Valor de la Segunda Compra: $" + valorCompra2);
     // Mostramos el porcentaje para que el usuario sepa qué se está aplicando.
     //utilizamos "%" para indicar al programa que inserte el valor del porcentaje     
        System.out.println("Porcentaje de descuento: " + porcentajeElegido + "%");
     //Utilizamos la plantilla String.format"%.2f" que asegura que el valor se muestre con dos decimales para representar dinero.
        System.out.println("Valor del descuento: $" + String.format("%.2f", descuento2));
        System.out.println("Monto final a pagar: $" + String.format("%.2f", montoFinal2));        
    }
     // Llamamos al método original con el porcentaje por defecto.
    public static double calcularDescuento(double descuentoFijo)
    {
        return calcularDescuento(descuentoFijo, 10.0);
    }
     //Este es el método principal donde se ejecuta la operación matematica. 
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento)
    {
        return montoTotal * (porcentajeDescuento / 100);
    }
    }
    

