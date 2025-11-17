package com.springBootApp.expenseTrackApp.Repository;
//
import com.springBootApp.expenseTrackApp.DTO.Item;
import com.springBootApp.expenseTrackApp.DTO.User;
import com.springBootApp.expenseTrackApp.Entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ExpenseRepository {

    int usersCount = 0,;
    List<UserEntity> users = new ArrayList<>();

    List<Item> items = new ArrayList<>();

    Map<Integer,List<Item>> userItems = new HashMap<>();


    public boolean addUser(User user){
        usersCount++;
        UserEntity uE = new UserEntity(usersCount,user.getName());
        users.add(uE);
        return true;
    }

    public List<UserEntity> getUsers(){
        List<UserEntity> users1 = users;
        return  users1;
    }

    public List<Item> getItemsOfUser(int id){
        for(Integer ids : userItems.keySet()){
            if(ids == id){
                return userItems.get(id);
            }
        }
        return null;
    }
}
