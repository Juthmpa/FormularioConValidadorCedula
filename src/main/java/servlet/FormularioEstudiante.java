// Define el paquete donde se encuentra la clase
package servlet;

/*
 * Autor: Judith Piedra
 * Fecha: 01/11/2025
 * Descripción: Esta clase denominada ValidadorCedula modela una aplicación web
 * donde el usuario mediante un formulario ingrese sus datos.
 * Es una clase hija de HttpServlet con los siguientes atributos propios:
 * Nombre -> Tipo String
 * Apellido -> Tipo String
 * Número de cédula -> Tipo String y tamaño de 10
 * Carrera -> select con las opciones: Desarrollo de software, Marketing, Multimedia, Veterinaria
 * Fecha de nacimiento -> LocalDate
 *
 * Procesa los datos con doPost y cumple:
 * 1. Validar cédula
 * 2. Calcular edad (años, meses, días)
 * 3. Mostrar resultados en HTML
 */

// Importa la clase ServletException para manejar errores de ejecución del servlet
import jakarta.servlet.ServletException;

// Importa la anotación WebServlet para mapear la URL del servlet
import jakarta.servlet.annotation.WebServlet;

// Importa la clase base HttpServlet que permite crear servlets HTTP
import jakarta.servlet.http.HttpServlet;

// Importa la interfaz HttpServletRequest para manejar las solicitudes enviadas por el cliente
import jakarta.servlet.http.HttpServletRequest;

// Importa la interfaz HttpServletResponse para manejar las respuestas enviadas al cliente
import jakarta.servlet.http.HttpServletResponse;

// Importa la clase IOException para manejar errores de entrada/salida (I/O)
import java.io.IOException;

// Importa la clase PrintWriter que permite enviar texto al navegador como respuesta
import java.io.PrintWriter;

// Importa clases para trabajar con fechas modernas (Java Time API)
import java.time.LocalDate;
// Importa clases para trabajar con periodos de tiempo (diferencia entre fechas)
import java.time.Period;

// Anotación que mapea este servlet a la URL "/servletValidadorCedula"
@WebServlet("/servletValidadorCedula")
// Define la clase principal del servlet que extiende de HttpServlet
public class FormularioEstudiante extends HttpServlet {

    // Sobrescribe el métodos doPost para manejar solicitudes tipo POST
    @Override
    // Define el métodos que se ejecuta cuando el cliente envía datos por POST
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
    // Lanza excepciones de Servlet o I/O si algo sale mal
            throws ServletException, IOException {

        // Establece el tipo de contenido de la respuesta como HTML con codificación UTF-8
        resp.setContentType("text/html;charset=UTF-8");

        // Obtiene los parámetros enviados desde el formulario
        // Obtiene el valor del campo 'nombre'
        String nombre = req.getParameter("nombre");
        // Obtiene el valor del campo 'apellido'
        String apellido = req.getParameter("apellido");
        // Obtiene el valor del campo 'cedula'
        String cedula = req.getParameter("cedula");
        // Obtiene el valor del campo 'carrera' (de la lista select)
        String carrera = req.getParameter("carrera");
        // Obtiene el valor del campo 'fechaNacimiento' como String
        String fechaNacimientoStr = req.getParameter("fechaNacimiento");

        // Crea el flujo de salida para escribir la respuesta HTML
        PrintWriter out = resp.getWriter();

        // Llama al métodos para validar la cédula y guarda el resultado booleano
        boolean cedulaValida = validarCedula(cedula);

        // Convierte la fecha recibida en LocalDate
        LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr);
        // Obtiene la fecha actual del sistema
        LocalDate hoy = LocalDate.now();

        // Calcula la edad en años, meses y días
        Period periodo = Period.between(fechaNacimiento, hoy);

        // Genera la estructura HTML de respuesta
        // Imprime la declaración del tipo de documento
        out.println("<!DOCTYPE html>");
        // Imprime la etiqueta de inicio HTML con idioma español
        out.println("<html lang='es'>");
        // Imprime la etiqueta de inicio del head
        out.println("<head>");
        // Imprime la configuración de codificación de caracteres
        out.println("<meta charset='UTF-8'>");
        // Imprime el título de la página de resultados
        out.println("<title>Resultado</title>");
        // Imprime la etiqueta de cierre del head
        out.println("</head>");
        // Imprime la etiqueta de inicio del body
        out.println("<body>");
        // Imprime el encabezado principal con un estilo de fuente
        out.println("<h1 'font-style:italic';>Resultado de la validación de cédula</h1>");

        // Muestra los resultados según la validez de la cédula
        // Si la cédula es válida
        if (cedulaValida) {
            // Imprime un saludo con nombre y apellido en color azul
            out.println("<h2 style='color:blue;'>Bienvenido, " + nombre + " " + apellido + "</h2>");
            // Imprime un mensaje de éxito en la validación en color verde
            out.println("<p style ='color:green;'><strong>Su Cédula ha sido VALIDADA </strong> " + "</p>");
            // Imprime una línea horizontal de separación
            out.println("<hr>");
            // Muestra la cédula ingresada
            out.println("<p><strong>Cédula:</strong> " + cedula + "</p>");
            // Muestra la carrera seleccionada
            out.println("<p><strong>Carrera:</strong> " + carrera + "</p>");
            // Muestra la fecha de nacimiento
            out.println("<p><strong>Fecha de nacimiento:</strong> " + fechaNacimiento + "</p>");
            // Muestra la edad calculada en años, meses y días
            out.println("<p><strong>Edad:</strong> " + periodo.getYears() + " años, " +
                    periodo.getMonths() + " meses y " +
                    periodo.getDays() + " días.</p>");
            // Si la cédula no es válida
        } else {
            // Imprime un mensaje de error en la validación en color rojo
            out.println("<p style='color:red;'>La cédula ingresada es incorrecta</p>");
            out.println("<p style='color:red;'>No ha sido validada</p>");
            out.println("<p style='color:red;'>Ingrese un número de cédula correcta</p>");
        }
        // Imprime una línea horizontal de separación
        out.println("<hr>");
        // Imprime un mensaje de despedida
        out.println("<p style='font-style:italic;'>Gracias por usar nuestro sistema de validación de cédulas. ¡Te deseamos éxito en tus estudios!</p>");
        // Imprime la etiqueta de cierre del body
        out.println("</body>");
        // Imprime la etiqueta de cierre del HTML
        out.println("</html>");
        // Cierra la definición del métodos doPost
    }

    // Métodos para validar una cédula ecuatoriana
    // Define un métodos privado que devuelve un booleano y acepta un String (la cédula)
    private boolean validarCedula(String cedula) {
        // Validación básica: comprueba si la cédula es nula o no tiene exactamente 10 dígitos
        if (cedula == null || cedula.length() != 10) return false;

        // Extrae los dos primeros dígitos para verificar la provincia
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        // Comprueba si el código de provincia está dentro del rango válido (1 a 24)
        if (provincia < 1 || provincia > 24) return false;

        // Extrae el tercer dígito
        int tercerDigito = Integer.parseInt(cedula.substring(2, 3));
        // Comprueba que el tercer dígito sea menor a 6 (para personas naturales)
        if (tercerDigito >= 6) return false;

        // Arreglo de coeficientes a multiplicar por los primeros 9 dígitos
        int[] coef = {2, 1, 2, 1, 2, 1, 2, 1, 2};
        // Variable para acumular la suma de los resultados de las multiplicaciones
        int suma = 0;

        // Ciclo para iterar sobre los primeros 9 dígitos de la cédula
        for (int i = 0; i < 9; i++) {
            // Obtiene el dígito actual, lo multiplica por su coeficiente
            int valor = Character.getNumericValue(cedula.charAt(i)) * coef[i];
            // Si el resultado es mayor o igual a 10, le resta 9 (regla de la cédula ecuatoriana)
            if (valor >= 10) valor -= 9;
            // Acumula el valor al total de la suma
            suma += valor;
        }

        // Calcula el dígito verificador. Es 10 menos el residuo de la división por 10. Si el residuo es 0, el dígito es 0
        int digitoVerificador = (10 - (suma % 10)) % 10;
        // Obtiene el décimo dígito (el dígito de control) de la cédula como un número
        int ultimoDigito = Character.getNumericValue(cedula.charAt(9));

        // Compara el dígito verificador calculado con el último dígito de la cédula
        return digitoVerificador == ultimoDigito;

    }
}