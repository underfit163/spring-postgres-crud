package ru.t1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.t1.config.DatabaseConfig;
import ru.t1.model.User;
import ru.t1.service.UserService;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext("ru.t1");

        UserService userService = ctx.getBean(UserService.class);

        // Создание пользователей
        User user1 = userService.createUser("alice");
        User user2 = userService.createUser("bob");
        System.out.println("Созданы: " + user1 + ", " + user2);

        // Получение по ID
        System.out.println("Пользователь с ID 1: " + userService.getUserById(1L));

        // Получение всех
        List<User> allUsers = userService.getAllUsers();
        System.out.println("Все пользователи: " + allUsers);

        // Обновление
        user1.setUsername("Test");
        userService.updateUser(user1);
        System.out.println("Обновлен: " + userService.getUserById(1L).orElse(new User()));

        // Удаление
        boolean deleted = userService.deleteUser(2L);
        System.out.println("Удален пользователь с ID 2: " + deleted);

        System.out.println("Все пользователи после удаления: " + userService.getAllUsers());
    }

}