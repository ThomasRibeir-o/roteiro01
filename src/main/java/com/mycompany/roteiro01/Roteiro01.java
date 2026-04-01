
package com.mycompany.roteiro01;

import classes.Point;
import classes.Triangle;
import java.util.Scanner;

public class Roteiro01 {

    public static void fill(Point p){
        Scanner leitor = new Scanner(System.in);
        System.out.println("preencha os dados do ponto");
        System.out.println("x");
        p.setX(leitor.nextDouble());
        System.out.println("y");
        p.setY(leitor.nextDouble());
    }
    
    public static void main(String[] args) {
        Point p1 = new Point();
        Point p2 = new Point();
        Point p3 = new Point();
        
        fill(p1);
        fill(p2);
        fill(p3);
        
        Triangle t1 = new Triangle(p1, p2, p3);
        /*
        verificar se eles sao colineares, se nao imprimir a area
        */
        if(t1.areCollinar()){
            System.out.println("os pontos sao colineares");
        }else{
            System.out.println("os pontos nao sao colineares, portanto a area do triangulo eh de " + 
                t1.getArea());
        }
        
    }
}
