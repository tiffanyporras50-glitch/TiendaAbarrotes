/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tiendaabarrotes;
import java.util.Random;
/**
 *
 * @author tiffanyporrasmarin
 */
public class Tienda {
    //Dias de la semana
    private String[] dias = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};

    //Vector con los productos
    private String[] productos;

    //Matriz de ventas: filas=7 columnas=(N)
    private int[][] ventas;

    //Numero de productos
    private int numProductos;

    //Constructor de la tienda
    //Genera  las ventas de forma aleatoria y pregunta al cliente el nombre de los productos
    public Tienda() {
        numProductos = 3;
        productos = new String[numProductos];
        ventas = new int[7][numProductos];

        //nombre de los productos
        productos[0] = "Arroz";
        productos[1] = "Azucar";
        productos[2] = "Leche";

        //Genera ventas aleatorias del 1 al 9
        Random random = new Random();
        for (int dia = 0; dia < 7; dia++) {
            for (int prod = 0; prod < numProductos; prod++) {
                ventas[dia][prod] = random.nextInt(10);
            }

        }

    }

    //Mostrar la matriz modo tabla
    public void mostrarMatrizVentas() {
        System.out.println("Matriz de ventas semanales");
        System.out.printf("%-12s", "Dia");
        for (int p = 0; p < numProductos; p++) {
            System.out.printf("%-12s", productos[p]);
        }
        System.out.println();
        for (int dia = 0; dia < 7; dia++) {
            System.out.printf("%-12s", dias[dia]);
            for (int prod = 0; prod < numProductos; prod++) {
                System.out.printf("%-12d", ventas[dia][prod]);
                
                
            }
            System.out.println();
        }
    }

    //Calcula e imprime el ttoal de ventas por producto
    public void mostrarTotalVentasPorProducto() {
        System.out.println("Total de ventas por producto");
        for (int prod = 0; prod < numProductos; prod++) {
            int total = 0;
            for (int dia = 0; dia < 7; dia++) {
                total += ventas[dia][prod];
            }
            System.out.println(productos[prod] + " : " + total);
        }
    }
//dia con mayores ventas totales

    public void mostrarDiaConMayorVenta() {
        int indiceMayor = 0;
        int totalMayor = 0;

        for (int dia = 0; dia < 7; dia++) {
            int totalDia = 0;
            for (int prod = 0; prod < numProductos; prod++) {
                totalDia += ventas[dia][prod];
            }
            if (totalDia > totalMayor) {
                totalMayor = totalDia;
                indiceMayor = dia;
            }
        }
        System.out.println("DIA CON MAYORES VENTAS");
        System.out.println("El dia con mayores ventas es:" + dias[indiceMayor] + "(total:" + totalMayor + "ventas)");
    }
    //Muestra el producto mas vendido de la semana

    public void mostrarProductoMasVendido() {
        int indiceMayor = 0;
        int totalMayor = 0;

        for (int prod = 0; prod < numProductos; prod++) {
            int totalProducto = 0;
            for (int dia = 0; dia < 7; dia++) {
                totalProducto += ventas[dia][prod];
            }
            if (totalProducto > totalMayor) {
                totalMayor = totalProducto;
                indiceMayor = prod;

            }

        }
        System.out.println("PRODUCTO MÁS VENDIDO");
        System.out.println("El producto mas vendido es:" + productos[indiceMayor] + "con" + totalMayor + "unidades");

    }

}
