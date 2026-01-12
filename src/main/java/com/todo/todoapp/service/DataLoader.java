package com.todo.todoapp.service;

import com.todo.todoapp.entity.Task;
import com.todo.todoapp.entity.User;
import com.todo.todoapp.repository.TaskRepository;
import com.todo.todoapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository; // Αυτή είναι η μεταβλητή που χρησιμοποιούμε

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public void run(String... args) throws Exception {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // ΕΛΕΓΧΟΣ: Χρησιμοποιούμε το userRepository (με μικρό u)
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            // Κρυπτογράφηση του κωδικού "1234"
            admin.setPassword(encoder.encode("1234"));
            admin.setRole("ROLE_ADMIN");

            userRepository.save(admin);
            System.out.println("--------------------------------------");
            System.out.println("Ο χρήστης 'admin' δημιουργήθηκε επιτυχώς!");
            System.out.println("Username: admin | Password: 1234");
            System.out.println("--------------------------------------");
        }

        // Προσθήκη δοκιμαστικών tasks αν η βάση είναι άδεια
        if (taskRepository.count() == 0) {
            Task t1 = new Task();
            t1.setDescription("Ολοκλήρωση Εργασίας Java");
            t1.setCompleted(false);
            t1.setDueDate(LocalDate.now().plusDays(3));
            taskRepository.save(t1);

            Task t2 = new Task();
            t2.setDescription("Σύνδεση με WampServer");
            t2.setCompleted(true);
            t2.setDueDate(LocalDate.now());
            taskRepository.save(t2);
        }
    }
}
