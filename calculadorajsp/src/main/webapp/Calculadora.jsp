<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-BR">
<head>
    <meta charset="UTF-8">
    <title>Calculadora - Somar</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #f4f6f8;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .container {
            background-color: #ffffff;
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
            text-align: center;
            width: 350px;
        }
        h1 {
            color: #333;
            margin-bottom: 25px;
        }
        input[type="text"] {
            width: 80%;
            padding: 10px;
            margin: 10px 0;
            border-radius: 6px;
            border: 1px solid #ccc;
            font-size: 16px;
        }
        input[type="submit"], input[type="reset"] {
            padding: 10px 20px;
            margin: 10px 5px;
            border: none;
            border-radius: 6px;
            background-color: #007bff;
            color: white;
            font-size: 16px;
            cursor: pointer;
        }
        input[type="reset"] {
            background-color: #6c757d;
        }
        input[type="submit"]:hover {
            background-color: #0056b3;
        }
        input[type="reset"]:hover {
            background-color: #5a6268;
        }
        .resultado {
            margin-top: 20px;
            font-size: 20px;
            color: #007bff;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Calculadora de Soma</h1>
        <form method="post" action="Calculadora.jsp">
            <input type="text" name="val1" placeholder="Digite o primeiro valor" required> <br>
            <input type="text" name="val2" placeholder="Digite o segundo valor" required> <br>
            <input type="submit" value="Somar">
            <input type="reset" value="Limpar">
        </form>

        <%
            String v1 = request.getParameter("val1");
            String v2 = request.getParameter("val2");
            if(v1 != null && v2 != null) {
                try {
                    int val1 = Integer.parseInt(v1);
                    int val2 = Integer.parseInt(v2);
                    int resultado = val1 + val2;
        %>
                    <div class="resultado">Resultado: <%= resultado %></div>
        <%
                } catch(NumberFormatException e) {
        %>
                    <div class="resultado" style="color:red;">Por favor, digite apenas números válidos!</div>
        <%
                }
            }
        %>
    </div>
</body>
</html>
