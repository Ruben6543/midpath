package com.management.notes.data.repository;

import com.management.notes.domain.entity.User;

public interface UserRepository extends GenericRepository<User, Integer> {
    boolean existsByEmail(String email);
}
