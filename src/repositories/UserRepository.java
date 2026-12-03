package repositories;

import models.User;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * OWNER: Member 2
 * PURPOSE: Stores users in memory (ArrayList/HashMap). Shared by Auth + Customer services.
 *
 * TODO:
 *  - save, findByUsername, findById, findAll, delete
 *
 * RULES: keep fields private. Agree on signatures in docs/Class-Design.md BEFORE coding.
 */
public class UserRepository {
    private final Map<Integer, User> users = new HashMap<>();
    private int nextId = 1;

    public User save(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }
        if (user.getId() <= 0) {
            user.setId(nextId++);
        } else if (user.getId() >= nextId) {
            nextId = user.getId() + 1;
        }
        users.put(user.getId(), user);
        return user;
    }

    public User findById(int id) {
        return users.get(id);
    }

    public User findByUsername(String username) {
        if (username == null || username.trim().isEmpty()) {
            return null;
        }
        for (User user : users.values()) {
            if (user.getUsername().equalsIgnoreCase(username.trim())) {
                return user;
            }
        }
        return null;
    }

    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public boolean delete(int id) {
        return users.remove(id) != null;
    }

    public boolean existsByUsername(String username) {
        return findByUsername(username) != null;
    }
}
