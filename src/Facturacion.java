import java.util.Scanner;

public class Facturacion {
    public static void main(String[] args){


        String nombreProducto;
        double precio;
        int cantidadComprar;
        final double impuesto = 0.21;
        double dineroCliente;
        boolean compraAprobada;




        Scanner scanner = new Scanner(System.in);


        System.out.println("Ingrea el nombre del producto: ");
        nombreProducto = scanner.nextLine();
        System.out.println("Producto: " + nombreProducto);


        System.out.println("Ingresa el precio: ");
        precio = scanner.nextDouble();
        System.out.println("Precio: " + precio);


        System.out.println("Ingresa la cantidad a Comprar: ");
        cantidadComprar = scanner.nextInt();
        System.out.println("Cantidad: " + cantidadComprar);


        System.out.println("Dime cuanto dinero traes: ");
        dineroCliente= scanner.nextDouble();
        System.out.println("Dinero: " + dineroCliente);



        // Cerramos el scanner al final, después de todas las lecturas
        scanner.close();


        System.out.println("\n --- Logica de Negocio --- ");

        double subTotal = precio * cantidadComprar;
        System.out.println("Subtotal: " + subTotal);

        double totalPagar = subTotal +  (subTotal* impuesto);
        System.out.println("Total a pagar: " + totalPagar);

        // CASTING


        System.out.println("\n --- Casting Explicito --- ");
        int  totalRedondeado= (int) totalPagar;
        System.out.println("Total promocion sin centavos: " + totalRedondeado);

        boolean puedeComprar = dineroCliente >= totalPagar;


        System.out.println("\n --- Salida --- ");

        System.out.println(" ____TICKET____ ");
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidadComprar);
        System.out.println("Impuesto: " + impuesto);
        System.out.println("Subtotal: " + subTotal);
        System.out.println("Total a pagar: " + totalPagar);
        System.out.println("Total promocion sin centavos: " + totalRedondeado);
        System.out.println("¿Compra aprobada?:: " + puedeComprar);



    }
}


