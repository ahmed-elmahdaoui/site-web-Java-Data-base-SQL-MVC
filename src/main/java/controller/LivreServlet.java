package controller;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import dao.UserService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Posts;
import model.User;

@WebServlet("/livreDor")
public class LivreServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public LivreServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if (action == null) {
            System.err.println("Aucune action spécifiée.");
            return;
        }

        try {
            if (action.equals("login")) {
                LoginHandler(request, response);
            } else if (action.equals("insert")) {
                insertPost(request, response);
            } else if (action.equals("update")) {
                updatePost(request, response);
            } else if (action.equals("logout")) {
                logout(request, response);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void insertPost(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/views/Authentification.jsp");
            return;
        }

        User currentUser = (User) session.getAttribute("user");
        String auteur = currentUser.getNom();
        String titre = request.getParameter("titre");
        String contenu = request.getParameter("contenu");

        if (titre != null && !titre.trim().isEmpty() && contenu != null && !contenu.trim().isEmpty()) {
            PostsController postController = new PostsController();
            postController.addPost(titre, contenu, auteur);
            response.sendRedirect(request.getContextPath() + "/livreDor?action=list");
        } else {
            request.setAttribute("error", "Veuillez remplir tous les champs.");
            request.getRequestDispatcher("/views/Form.jsp").forward(request, response);
        }
    }

    private void updatePost(HttpServletRequest request, HttpServletResponse response) throws SQLException, IOException, ServletException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/views/Authentification.jsp");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));
        User currentUser = (User) session.getAttribute("user");
        String auteur = currentUser.getNom();
        String titre = request.getParameter("titre");
        String contenu = request.getParameter("contenu");

        if (auteur != null && titre != null && contenu != null) {
            PostsController post = new PostsController();
            post.updatePost(id, titre, contenu, auteur);
            response.sendRedirect(request.getContextPath() + "/livreDor?action=list");
        } else {
            request.setAttribute("error", "Veuillez remplir tous les champs.");
            request.getRequestDispatcher("/views/Form.jsp").forward(request, response);
        }
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(password.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                hexString.append(String.format("%02x", b));
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void LoginHandler(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        String username = request.getParameter("username");
        String pwd = request.getParameter("pwd");
        String newAut = request.getParameter("newAut");
        String saveAut = request.getParameter("saveAut");
        String error = "";

        if (username != null && !username.trim().isEmpty() && pwd != null && !pwd.trim().isEmpty()) {
            String hashedPwd = hashPassword(pwd);
            User u = UserService.getUser(username);

            if (newAut != null) {
                if (u == null) {
                    User user = new User(username, hashedPwd, Date.valueOf(LocalDate.now()));
                    UserService.addUser(user);
                    if (saveAut != null) {
                        Cookie cookie = new Cookie("user", username);
                        cookie.setMaxAge(24 * 60 * 60); // 1 day
                        response.addCookie(cookie);
                    }
                    HttpSession session = request.getSession();
                    session.setAttribute("user", user);
                    response.sendRedirect(request.getContextPath() + "/livreDor?action=list");
                } else {
                    error = "Le nom d'utilisateur existe déjà.";
                    request.setAttribute("error", error);
                    request.getRequestDispatcher("/views/Authentification.jsp").forward(request, response);
                }
            } else {
                if (u != null && u.getPwd().equals(hashedPwd)) {
                    if (saveAut != null) {
                        Cookie cookie = new Cookie("user", username);
                        cookie.setMaxAge(24 * 60 * 60); // 1 day
                        response.addCookie(cookie);
                    }
                    HttpSession session = request.getSession();
                    session.setAttribute("user", u);
                    response.sendRedirect(request.getContextPath() + "/livreDor?action=list");
                } else {
                    error = "Nom d'utilisateur ou mot de passe incorrect.";
                    request.setAttribute("error", error);
                    request.getRequestDispatcher("/views/Authentification.jsp").forward(request, response);
                }
            }
        } else {
            error = "Veuillez remplir correctement le formulaire.";
            request.setAttribute("error", error);
            request.getRequestDispatcher("/views/Authentification.jsp").forward(request, response);
        }
    }

    private void logout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("user")) {
                    cookie.setMaxAge(0);
                    response.addCookie(cookie);
                }
            }
        }
        response.sendRedirect(request.getContextPath() + "/views/Authentification.jsp");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // Vérifier les cookies pour une connexion automatique
            Cookie[] cookies = request.getCookies();
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals("user")) {
                        String username = cookie.getValue();
                        User user;
						try {
							user = UserService.getUser(username);
							if (user != null) {
								session = request.getSession();
								session.setAttribute("user", user);
								response.sendRedirect(request.getContextPath() + "/livreDor?action=list");
								return;
							}
						} catch (SQLException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
                    }
                }
            }
            response.sendRedirect(request.getContextPath() + "/views/Authentification.jsp");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) {
            response.getWriter().print("Action non spécifiée.");
            return;
        }

        switch (action) {
            case "list":
                listPosts(request, response);
                break;
            case "delete":
                deletePost(request, response);
                break;
            case "edit":
                editPosts(request, response);
                break;
            case "new":
                request.getRequestDispatcher("/views/Form.jsp").forward(request, response);
                break;
            case "logout":
                logout(request, response);
                break;
            default:
                doPost(request, response);
        }
    }
    private void editPosts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        PostsController posts = new PostsController();
        Posts appreciation = posts.getPostById(id);
        request.setAttribute("appreciation", appreciation);
        request.getRequestDispatcher("/views/Form.jsp").forward(request, response);
    }

    private void deletePost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        PostsController posts = new PostsController();
        posts.deletePost(id);
        response.sendRedirect(request.getContextPath() + "/livreDor?action=list");
    }

    private void listPosts(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/views/Authentification.jsp");
            return;
        }

        PostsController posts = new PostsController();
        List<Posts> appreciations = posts.getAllPosts();
        request.setAttribute("appreciations", appreciations);
        request.getRequestDispatcher("/views/Posts.jsp").forward(request, response);
    }
}