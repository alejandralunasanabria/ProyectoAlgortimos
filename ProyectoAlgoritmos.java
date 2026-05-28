import java.util.Scanner;

public class ProyectoAlgoritmos{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Primero creamos las listas que asignan un numero para cada producto que cree el usuario, 
        //es decir el producto 1 tendra en la primera fila de cada lista sus caracteristicas...
        String[] listaProductos = new String[50];
        double[] listaPrecios = new double[50];
        int[] listaStock = new int[50];
        int[] listaVendidos = new int[50];

        // 1.INVENTARIO: 
        //En este Do-While asignamos con ayuda del usuario el nombre y precio a cada produtco en una fila correspondiente,
        //sumando la fila en cada ciclo con ayuda de "i++"
        //El ciclo se cierra cuando el usuario digite "no" agregar otro producto
        int i = 0; 
        char respuesta; //Preferimos usar char para evitar errores de digitación del usuario
        do {
            System.out.print("Ingrese nombre del producto: ");
            String nombreProducto = sc.nextLine();

            System.out.print("Ingrese precio del producto: ");
            double precioProducto = sc.nextDouble();
            sc.nextLine();//queda un espacio despues del double

            // Guardar usando [i] y luego aumentar i
            listaProductos[i] = nombreProducto;
            listaPrecios[i] = precioProducto;
            listaStock[i] = 100;     // le asignamos un stock inicial a cada producto que cree el usuario
            listaVendidos[i] = 0;    // vendidos inicial sera 0, luego se registraran las ventas en esta lista
            i++;

            System.out.print("¿Desea agregar otro producto? Digite S para si y N para no (S/N): ");
            respuesta = sc.next().charAt(0); // lee solo el primer carácter que coloque el usuario
            sc.nextLine();
        } while (respuesta != 'n' && respuesta != 'N');
        
        // Mostrar inventario
        System.out.println("INVENTARIO: ");
        for (int j = 0; j < i; j++) {
            System.out.println(listaProductos[j] + " - $" + listaPrecios[j]);
        }

        // 2. REGISTRO DE VENTAS
        char otraVenta;
        int numero;
        int cantidadVendida;

        do {
            // En la siguiente linea le mostramos al usuario los productos con un numero asignado por la fila en que se ubican en la lista
            System.out.println("Productos disponibles:");
            for (int j = 0; j < i; j++) {
                System.out.println((j + 1) + ". " + listaProductos[j]);
            } 

            //Una vez reconocido el numero del producto podemos ubicar en que fila vamos a descontar las unidades vendidas
            System.out.print("Ingrese el número del producto a vender: ");
            numero = sc.nextInt();

            int posicion = numero - 1; // como le mostramos al usuario numeros para cada producto iniciando por 1, pero las listas inician en 0

            if (posicion >= 0 && posicion < i) { //el numero debe corresponder a una fila creada
                System.out.println("Precio: $" + listaPrecios[posicion]); // Mostramos el precio del producto escogido por el usuario

                System.out.print("Cantidad a vender: ");
                cantidadVendida = sc.nextInt();//numero de unidades a restar
                if (listaStock[posicion] >= cantidadVendida) {
                    listaStock[posicion] -= cantidadVendida; // restamos la venta en stock
                    listaVendidos[posicion] += cantidadVendida; // sumamos la venta en lista de productos vendidos

                    System.out.println("Venta realizada por valor de: $" + (listaPrecios[posicion]*cantidadVendida));
                    System.out.println("Nuevo stock: " + listaStock[posicion]);
                } else {
                    System.out.println("Stock insuficiente."); // Nos aseguramos que haya stock antes de restar para evitar numeros negativos
                }

            } else {
                System.out.println("Número de producto inválido.");
            }

            System.out.print("¿Desea realizar otra venta? (S/N): "); // Esta variable determina si hay iteración
            otraVenta =sc.next().charAt(0); // lee solo el primer carácter que coloque el usuario
            sc.nextLine();
        } while (otraVenta != 'n' && otraVenta != 'N');
        
        // 3. Reportes
        System.out.println("REPORTE DE VENTAS: ");
        // El siguiente for repite la impresion de todas las listas que creamos para cada producto, pasando por todos los numeros de filas creadas
        for (int j = 0; j < i; j++) {
            System.out.println("Producto: " + listaProductos[j]);
            System.out.println("Precio: $" + listaPrecios[j]);
            System.out.println("Cantidad vendida: " + listaVendidos[j]);
            System.out.println("Stock restante: " + listaStock[j]);
            System.out.println("                         "); //espacio entre productos
        }

        sc.close();
    }
}