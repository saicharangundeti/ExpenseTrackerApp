package com.springBootApp.expenseTrackApp.Service;

import com.springBootApp.expenseTrackApp.DTO.Item;
import com.springBootApp.expenseTrackApp.DTO.User;
import com.springBootApp.expenseTrackApp.Entity.UserEntity;
import com.springBootApp.expenseTrackApp.Repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository){
        this.expenseRepository = expenseRepository;
    }

    public List<User> getAllUser(){
        List<User> users = new ArrayList<>();
        List<UserEntity> userEntities = expenseRepository.getUsers();
        for(UserEntity u : userEntities){
            users.add(new User(u.getName()));
        }
        return users;
    }

    public List<Item> getItemsOfUser(int id){
        return expenseRepository.getItemsOfUser(id);
    }

    public boolean addUser(User user){
        boolean isAdded = expenseRepository.addUser(user);
        return  isAdded;
    }

    public boolean addItem(Item item){
        boolean isItemAdded = expenseRepository.addItem(item);
        return  isItemAdded;
    }
}
