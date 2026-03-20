import java.util.Scanner;

public class examen {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int niño = 0, niña = 0, joven_hombre = 0, joven_mujer = 0, adultojoven_mujer = 0, adultojoven_hombre = 0, adulto_mujer = 0, adulto_hombre = 0, adultomayor_mujer = 0, adultomayor_hombre = 0;
        int acumulado = 0, total = 0;
        char sexo;

        char continua = 's';

        while (continua != 'n') {


            System.out.println("ingresa tu edad");
            int edad = sc.nextInt();

            System.out.println("ingresa Sexo de la persona (H para Hombre, M para Mujer)");
            char genero = sc.next().charAt(0);


            total++;


            switch (genero) {
                case 'M':
                case 'm':

                    if (edad >= 1 && edad <= 15) {
                        niño++;

                    } else if (edad >= 16 && edad <= 21) {
                        joven_hombre++;

                    } else if (edad >= 21 && edad <= 30) {
                        adultojoven_hombre++;

                    } else if (edad >= 31 && edad <= 60) {
                        adulto_hombre++;

                    } else {
                        adultomayor_hombre++;
                    }
                    break;

                case 'F':
                case 'f':
                    if (edad >= 1 && edad <= 15) {
                        niña++;

                    } else if (edad >= 16 && edad <= 21) {
                        joven_mujer++;

                    } else if (edad >= 21 && edad <= 30) {
                        adultojoven_mujer++;

                    } else if (edad >= 31 && edad <= 60) {
                        adulto_mujer++;
                    } else {
                        adultomayor_mujer++;
                    }
                    break;


                default:
                    System.out.println("dato invalido repitaopciones");

            }

            System.out.println("selecciona s para seguir agregando o n para finalizar");
            continua = sc.next().charAt(0);
        }

        System.out.println("el total de Niños es :" + niño);
        System.out.println("el total de minños es :" + niña);
        System.out.println("el total de jovenes hombres es :" + joven_hombre);
        System.out.println("el total de jovenes hombres es :" + joven_mujer);
        System.out.println("el total de adultos jovenes hombres es:" + adultojoven_hombre);
        System.out.println("el total de adultos jovenes hombres es:" + adultojoven_mujer);
        System.out.println("el total de adultos hombres:" + adulto_hombre);
        System.out.println("el total de adultos hombres:" + adulto_mujer);
        System.out.println("el total de adultos mayores hombre:" + adultomayor_hombre);
        System.out.println("el total de adultos mayores mujer :" + adultomayor_mujer);
        System.out.println("el total de personas encuestadas :" + total);

    }


}





 
     

