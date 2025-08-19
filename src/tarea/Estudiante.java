/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tarea;

/**
 *
 * @author chemo
 */
public class Estudiante implements Runnable
{

    private String nombre;
    private String[] accesorios =
    {
        "Tarjeta grafica RTX4060",
        "RAM 16GB XPE",
        "Gabinete",
        "Disco SSD",
        "Monitor curvo"
    };

    public Estudiante(String nombre)
    {
        this.nombre = nombre;
    }

    @Override
    public void run()
    {
        // Simular compra de accesorios
        for (String accesorio : accesorios)
        {
            System.out.println(nombre + " esta comprando: " + accesorio);
            try
            {
                Thread.sleep(1000); // Simular tiempo de compra
            } catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }

        // Una vez que termine de comprar, arma la computadora
        System.out.println(nombre + " ha comprado todos los accesorios.");
        System.out.println(nombre + " comienza a armar la computadora...");
        try
        {
            Thread.sleep(2000); // Simular tiempo de armado
        } catch (InterruptedException e)
        {
            e.printStackTrace();
        }
        System.out.println(nombre + " termino de armar la computadora.");
    }
}
