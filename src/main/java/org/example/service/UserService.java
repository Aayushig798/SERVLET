package org.example.service;

import org.example.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class UserService {

    private HashMap<Integer, User> map;

    public UserService() {
        map = new HashMap<>();
    }

    public void save(User user){
        map.put(user.getId(),user);
    }

    public User findById(Integer id){
        if(!map.containsKey(id)) return null;
        User user = map.get(id);
        return user;
    }
    public boolean update(User user){
        if(!map.containsKey(user.getId())) return false;
        map.put(user.getId(),user);
        return true;
    }

    public boolean delete(Integer id){
        if(!map.containsKey(id)) return false;
        map.remove(id);
        return true;

    }
    public List<User> findAll(){
        return new ArrayList<>(map.values());
    }
}
