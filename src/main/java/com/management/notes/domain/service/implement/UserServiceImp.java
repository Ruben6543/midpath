package com.management.notes.domain.service.implement;

import com.management.notes.data.repository.GenericRepository;
import com.management.notes.data.repository.UserRepository;
import com.management.notes.domain.entity.User;
import com.management.notes.domain.service.interfaces.UserService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImp extends GenericServiceImp<User, Integer> implements UserService {
    private UserRepository userRepository;


    @Override
    protected GenericRepository<User, Integer> getRepository() {
        return userRepository;
    }


}
