package org.example.tp2;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "infoServlet", value = "/info")
public class InfoServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Informations du serveur</title>");
        out.println("<style>");
        out.println("body { min-height: 100vh; margin: 0; display: flex; justify-content: center; align-items: center; text-align: center; font-family: Arial, sans-serif; }");
        out.println(".container { display: flex; flex-direction: column; align-items: center; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<main class='container'>");
        out.println("<h1>Informations du serveur</h1>");
        out.println("<p>ServerInfo : " + getServletContext().getServerInfo() + "</p>");
        out.println("<p>Version Java : " + System.getProperty("java.version") + "</p>");
        out.println("<a href='index.jsp'>Retour à la page d'accueil</a>");
        out.println("</main>");
        out.println("</body>");
        out.println("</html>");
    }
}
