package org.example.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.model.User;
import org.example.service.UserService;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService = new UserService();

    public void doPost(HttpServletRequest req , HttpServletResponse res) throws IOException {
        if(req.getParameter("id")==null || req.getParameter("name")==null || req.getParameter("age") == null){
            res.setStatus(404);
            res.setContentType("application/json");
            res.getWriter().write(
                    "{\n" +
                            "    \"message\" : \"SOME PARAMETER IS MISSING\"\n" +
                            "}"
            );
            return;
        }
        Integer id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        Integer age = Integer.parseInt(req.getParameter("age"));

        User user = new User(name,id,age);
        userService.save(user);
        res.setStatus(200);
        res.setContentType("application/json");
        res.getWriter().write(
                "{\n" +
                        "    \"message\" : \"USER ADDED\"\n" +
                        "}"
        );

    }

    public void doGet(HttpServletRequest req , HttpServletResponse res) throws IOException {

        if(req.getParameter("id")==null){
            List<User> users = userService.findAll();
            res.setStatus(200);
            res.setContentType("application/json");
            res.getWriter().write(allUsersJson(users));
            return;
        }
        Integer id = Integer.parseInt(req.getParameter("id"));

        User user = userService.findById(id);
        if(user==null){
            res.setStatus(404);
            res.setContentType("application/json");
            res.getWriter().write(
                    "{\n" +
                            "    \"message\" : \"USER NOT FOUND\"\n" +
                            "}"
            );
            return;
        }
        res.setStatus(200);
        res.setContentType("application/json");
        res.getWriter().write(userJson(user));
    }

    public void doPut(HttpServletRequest req , HttpServletResponse res) throws IOException {
        Integer id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        Integer age = Integer.parseInt(req.getParameter("age"));
        User user = new User(name,id,age);
        boolean updated = userService.update(user);
        if(!updated){
            res.setStatus(404);
            res.setContentType("application/json");
            res.getWriter().write(
                    "{\n" +
                            "    \"message\" : \"USER NOT FOUND\"\n" +
                            "}"
            );
            return;
        }
        res.setStatus(200);
        res.setContentType("application/json");
        res.getWriter().write(
                "{\n" +
                        "    \"message\" : \"USER UPDATED\"\n" +
                        "}"
        );


    }

    public void doDelete(HttpServletRequest req , HttpServletResponse res) throws IOException {
        Integer id = Integer.parseInt(req.getParameter("id"));
        boolean deleted = userService.delete(id);
        if(!deleted){
            res.setStatus(404);
            res.setContentType("application/json");
            res.getWriter().write(
                    "{\n" +
                            "    \"message\" : \"USER NOT FOUND\"\n" +
                            "}"
            );
            return;
        }
        res.setStatus(200);
        res.setContentType("application/json");
        res.getWriter().write(
                "{\n" +
                        "    \"message\" : \"USER DELETED\"\n" +
                        "}"
        );
    }

    public String allUsersJson(List<User> users){
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");

        for(int i = 0; i<users.size(); i++) {
            stringBuilder.append(userJson(users.get(i)));

            if(i < users.size() - 1) {
                stringBuilder.append(",");
            }
        }

        stringBuilder.append("]");

        return stringBuilder.toString();


    }

    public String userJson(User user){
        return "{\n" +
                "    \"id\" : " + user.getId() + " ,\n" +
                "    \"name\" :"  + user.getName() +",\n" +
                "    \"age\" :" + user.getAge() +"\n" +
                "}";
    }


}
