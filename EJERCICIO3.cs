using System;
using System.Collections.Generic;

class EjercicioP03
{
    static void Main()
    {
        var productos = new Dictionary<string, double>()
        {
            { "Manzana", 1500.0 },
            { "Leche", 4200.0 },
            { "Pan", 2000.0 }
        };

        bool salir = false;

        while (!salir)
        {
            Console.WriteLine("\n=== GESTIÓN DE PRODUCTOS ===");
            Console.WriteLine("1. Agregar producto");
            Console.WriteLine("2. Consultar precio");
            Console.WriteLine("3. Actualizar precio");
            Console.WriteLine("4. Eliminar producto");
            Console.WriteLine("5. Salir");
            Console.Write("Seleccione una opción: ");
            
            string opcion = Console.ReadLine()?.Trim() ?? "";

            switch (opcion)
            {
                case "1":
                    Console.Write("Nombre del producto: ");
                    string np = Console.ReadLine()?.Trim() ?? "";
                    Console.Write("Precio ($): ");
                    if (double.TryParse(Console.ReadLine(), out double pp))
                    {
                        productos[np] = pp; // Agrega o reemplaza
                        Console.WriteLine("Producto agregado exitosamente.");
                    }
                    break;

                case "2":
                    Console.Write("Nombre a consultar: ");
                    string nc = Console.ReadLine()?.Trim() ?? "";
                    if (productos.TryGetValue(nc, out double precio))
                    {
                        Console.WriteLine($"El precio de '{nc}' es: ${precio:N2}");
                    }
                    else
                    {
                        Console.WriteLine("El producto no existe.");
                    }
                    break;

                case "3":
                    Console.Write("Nombre a actualizar: ");
                    string na = Console.ReadLine()?.Trim() ?? "";
                    if (productos.ContainsKey(na))
                    {
                        Console.Write("Nuevo precio ($): ");
                        if (double.TryParse(Console.ReadLine(), out double npp))
                        {
                            productos[na] = npp;
                            Console.WriteLine("Precio actualizado exitosamente.");
                        }
                    }
                    else
                    {
                        Console.WriteLine("El producto no existe.");
                    }
                    break;

                case "4":
                    Console.Write("Nombre a eliminar: ");
                    string ne = Console.ReadLine()?.Trim() ?? "";
                    if (productos.Remove(ne))
                    {
                        Console.WriteLine("Producto eliminado.");
                    }
                    else
                    {
                        Console.WriteLine("El producto no existe.");
                    }
                    break;

                case "5":
                    salir = true;
                    break;

                default:
                    Console.WriteLine("Opción no válida.");
                    break;
            }
        }
    }
}