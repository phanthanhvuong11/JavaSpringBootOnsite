package com.example;

import com.example.mapper.UserMapper;
import com.example.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
public class UserMapperDynamicSqlTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testSelectAll() {
        // Test selectAll method
        List<User> users = userMapper.selectAll();
        assertThat(users).isNotNull();
    }

    @Test
    public void testFindByEmail() {
        // Create a test user first
        User testUser = new User();
        testUser.setName("Test User");
        testUser.setEmail("test@example.com");
        testUser.setPassword("password123");
        testUser.setDepartment("IT");
        testUser.setRole("USER");
        
        userMapper.insert(testUser);
        
        // Test findByEmail
        Optional<User> found = userMapper.findByEmail("test@example.com");
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("test@example.com");
    }

    @Test
    public void testFindById() {
        // Create a test user first
        User testUser = new User();
        testUser.setName("Test User");
        testUser.setEmail("test@example.com");
        testUser.setPassword("password123");
        testUser.setDepartment("IT");
        testUser.setRole("USER");
        
        userMapper.insert(testUser);
        
        // Get the inserted user ID (assuming auto-increment)
        List<User> users = userMapper.selectAll();
        User insertedUser = users.stream()
            .filter(u -> "test@example.com".equals(u.getEmail()))
            .findFirst()
            .orElse(null);
        
        assertThat(insertedUser).isNotNull();
        
        // Test findById
        Optional<User> found = userMapper.findById(insertedUser.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getId()).isEqualTo(insertedUser.getId());
    }

    @Test
    public void testInsert() {
        User newUser = new User();
        newUser.setName("New User");
        newUser.setEmail("newuser@example.com");
        newUser.setPassword("password123");
        newUser.setDepartment("HR");
        newUser.setRole("USER");
        
        int result = userMapper.insert(newUser);
        assertThat(result).isEqualTo(1);
        
        // Verify the user was inserted
        Optional<User> found = userMapper.findByEmail("newuser@example.com");
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("New User");
    }

    @Test
    public void testUpdate() {
        // Create a test user first
        User testUser = new User();
        testUser.setName("Test User");
        testUser.setEmail("test@example.com");
        testUser.setPassword("password123");
        testUser.setDepartment("IT");
        testUser.setRole("USER");
        
        userMapper.insert(testUser);
        
        // Get the inserted user
        List<User> users = userMapper.selectAll();
        User insertedUser = users.stream()
            .filter(u -> "test@example.com".equals(u.getEmail()))
            .findFirst()
            .orElse(null);
        
        assertThat(insertedUser).isNotNull();
        
        // Update the user
        insertedUser.setName("Updated User");
        insertedUser.setDepartment("Finance");
        
        int result = userMapper.update(insertedUser);
        assertThat(result).isEqualTo(1);
        
        // Verify the update
        Optional<User> updated = userMapper.findById(insertedUser.getId());
        assertThat(updated).isPresent();
        assertThat(updated.get().getName()).isEqualTo("Updated User");
        assertThat(updated.get().getDepartment()).isEqualTo("Finance");
    }

    @Test
    public void testDelete() {
        // Create a test user first
        User testUser = new User();
        testUser.setName("Test User");
        testUser.setEmail("test@example.com");
        testUser.setPassword("password123");
        testUser.setDepartment("IT");
        testUser.setRole("USER");
        
        userMapper.insert(testUser);
        
        // Get the inserted user
        List<User> users = userMapper.selectAll();
        User insertedUser = users.stream()
            .filter(u -> "test@example.com".equals(u.getEmail()))
            .findFirst()
            .orElse(null);
        
        assertThat(insertedUser).isNotNull();
        Long userId = insertedUser.getId();
        
        // Delete the user
        int result = userMapper.delete(userId);
        assertThat(result).isEqualTo(1);
        
        // Verify the user was deleted
        Optional<User> deleted = userMapper.findById(userId);
        assertThat(deleted).isEmpty();
    }
}
