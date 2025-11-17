package com.springBootApp.expenseTrackApp.Controller;

import com.springBootApp.expenseTrackApp.DTO.Item;
import com.springBootApp.expenseTrackApp.DTO.User;
import com.springBootApp.expenseTrackApp.Service.ExpenseService;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class
ExpenseController {
    private final ExpenseService expenseService;
    private User user;

    public ExpenseController(ExpenseService expenseService){
        this.expenseService= expenseService;
    }

    @GetMapping("/users")
    List<User> getAllUsers() {
        return expenseService.getAllUser();
    }
    @GetMapping("/users/{id}")
    List<Item> getAllExpensesByUserId(@PathVariable int id){
        List<Item> expenses = expenseService.getItemsOfUser(id);
        return expenses;
    }

    @PostMapping("/addUsers")
    public boolean postUser(@RequestBody User user){
        boolean isAdded = expenseService.addUser(user);
        return isAdded;
    }

    @PostMapping("/users/{id}/items")

    public boolean addItem(@RequestBody Item item){
        boolean addItem = expenseService.addItem(item);
    }




}
