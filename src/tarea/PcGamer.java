/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea;

/**
 *
 * @author chemo
 */
public class PcGamer
{
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)
    {
        Thread uriel = new Thread(new Estudiante("Uriel"));
        Thread emmanuel = new Thread(new Estudiante("Emmanuel"));

        uriel.start();
        emmanuel.start();

        try
        {
            uriel.join();
            emmanuel.join();
        } catch (InterruptedException e)
        {
            e.printStackTrace();
        }
        System.out.println("La PC Gamer ha sido armada exitosamente");
    }
}

