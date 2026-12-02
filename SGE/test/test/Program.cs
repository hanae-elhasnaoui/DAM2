using System;
namespace test // declaración del espacio de

 {
        class Programa 
            {
            static string saludo = "Hola"; // atributo (campo)
            static void Main(string[] args) // punto de entrada
            {
                /* Comentario
                de varias líneas */
                Console.WriteLine($"{saludo}, mundo!"); // sentencia
                Console.ReadKey(); // esperar una tecla

                Console.Write("Tu nombre: "); // sin salto de línea
                string? nombre = Console.ReadLine(); // leer texto
                Console.WriteLine("Hola, " + nombre); // concatenación
                Console.WriteLine("Hola, {0}", nombre); // formato antiguo
                Console.WriteLine($"Hola, {nombre}!"); // interpolación
              
                double precio = 12.5;
                Console.WriteLine($"Precio: {precio:F2} €"); // 2 decimales
                Console.ReadKey(); // esperar hasta pulsar una tecla
        }
    }
}