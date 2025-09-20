/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practico4;

/**
 *
 * @author Pedro
 */
public class Practico4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Empleado emp1 = new Empleado(1, "Esteban Quito", "Desarrollador", 25000.0);
        Empleado emp2 = new Empleado("Maria del mar", "Diseñadora");
        Empleado emp3 = new Empleado("Carlos García", "Analista");
        Empleado emp4 = new Empleado(4, "Ana Duarte", "Gerente", 400000.0);        
        
        System.out.println(emp1.toString());
        System.out.println(emp2.toString());
        System.out.println(emp3.toString());
        System.out.println(emp4.toString());        
        
        System.out.println("\n");        
        
        emp1.actualizarSalario(10.0);
        System.out.println("Salario de " + emp1.getNombre() + " después de 10% de aumento: $" + emp1.getSalario());        
        
        emp2.actualizarSalario(500.0, true);
        System.out.println("Salario de " + emp2.getNombre() + " después de aumento fijo: $" + emp2.getSalario());        
        
        emp3.actualizarSalario(15.0);
        System.out.println("Salario de " + emp3.getNombre() + " después de 15% de aumento: $" + emp3.getSalario());        
        
        System.out.println("\n");
        System.out.println(emp1.toString());
        System.out.println(emp2.toString());
        System.out.println(emp3.toString());
        System.out.println(emp4.toString());        
        
        System.out.println("\n");
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());        
        
        System.out.println("\n");
        System.out.println("Puesto actual de " + emp4.getNombre() + ": " + emp4.getPuesto());
        emp4.setPuesto("Director");
        System.out.println("Nuevo puesto de " + emp4.getNombre() + ": " + emp4.getPuesto());
    }
    
}
