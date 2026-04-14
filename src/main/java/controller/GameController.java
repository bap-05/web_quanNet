package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.FoodDAO;
import dao.GameDAO;
import model.Food;
import model.Game;

@WebServlet("/home")
public class GameController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Set character encoding
            request.setCharacterEncoding("UTF-8");
            response.setCharacterEncoding("UTF-8");
            response.setContentType("text/html;charset=UTF-8");

            System.out.println("Starting to fetch games...");
            // Get data
            List<Game> dsGame = GameDAO.getAllGames();
            if (dsGame == null) {
                System.out.println("Game list is null, creating new empty list");
                dsGame = new ArrayList<>();
            }
            System.out.println("Games: " + dsGame.size() + " items");

            System.out.println("Starting to fetch foods...");
            List<Food> dsFood = FoodDAO.getAllFoods();
            if (dsFood == null) {
                System.out.println("Food list is null, creating new empty list");
                dsFood = new ArrayList<>();
            }
            System.out.println("Foods: " + dsFood.size() + " items");

            // Set attributes
            request.setAttribute("dsGame", dsGame);
            request.setAttribute("dsFood", dsFood);

            // Forward to JSP
            String jspPath = "/index.jsp";
            System.out.println("Forwarding to " + jspPath);
            RequestDispatcher dispatcher = getServletContext().getRequestDispatcher(jspPath);
            dispatcher.forward(request, response);

        } catch (Exception e) {
            System.err.println("Error in GameController: " + e.getMessage());
            e.printStackTrace();
            
            // Send a more detailed error message
            String errorMessage = "Internal Server Error: " + e.getMessage();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, errorMessage);
        }
    }
}