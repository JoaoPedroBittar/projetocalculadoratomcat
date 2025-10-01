import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/calculadora")
public class Calculadora extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {

            // Início do HTML
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Calculadora - Somar</title>");

            // CSS embutido
            out.println("<style>");
            out.println("body { font-family: Arial, sans-serif; background-color: #f4f4f9; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }");
            out.println(".container { background-color: #fff; padding: 30px 40px; border-radius: 10px; box-shadow: 0 4px 10px rgba(0,0,0,0.1); text-align: center; width: 300px; }");
            out.println("h1 { color: #007BFF; margin-bottom: 20px; }");
            out.println("input[type=text] { padding: 8px; width: 80%; margin: 10px 0; border-radius: 5px; border: 1px solid #ccc; text-align: center; }");
            out.println("input[type=submit], input[type=reset] { padding: 8px 16px; margin: 10px 5px; border-radius: 5px; border: none; cursor: pointer; font-weight: bold; }");
            out.println("input[type=submit] { background-color: #007BFF; color: white; }");
            out.println("input[type=reset] { background-color: #6c757d; color: white; }");
            out.println("input[type=submit]:hover { background-color: #0056b3; }");
            out.println("input[type=reset]:hover { background-color: #5a6268; }");
            out.println(".resultado { margin-top: 20px; font-size: 18px; color: #333; font-weight: bold; }");
            out.println("</style>");

            out.println("</head>");
            out.println("<body>");
            out.println("<div class='container'>");
            out.println("<h1>Calculadora - Somar</h1>");

            // Formulário
            out.println("<form method='post' action='calculadora'>");
            out.println("Valor 1: <br><input type='text' name='val1'><br>");
            out.println("Valor 2: <br><input type='text' name='val2'><br>");
            out.println("<input type='reset' value='Limpar'>");
            out.println("<input type='submit' value='Somar'>");
            out.println("</form>");

            // Mostrar resultado se o usuário enviou valores
            String sVal1 = request.getParameter("val1");
            String sVal2 = request.getParameter("val2");
            if (sVal1 != null && sVal2 != null && !sVal1.isEmpty() && !sVal2.isEmpty()) {
                try {
                    int val1 = Integer.parseInt(sVal1);
                    int val2 = Integer.parseInt(sVal2);
                    int resultado = val1 + val2;
                    out.println("<div class='resultado'>Resultado: " + resultado + "</div>");
                } catch (NumberFormatException e) {
                    out.println("<div class='resultado' style='color:red;'>Digite apenas números válidos!</div>");
                }
            }

            out.println("</div>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}
