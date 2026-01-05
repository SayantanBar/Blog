package com.project.bolg.services;


import com.project.bolg.domain.entity.User;

import java.util.UUID;

public interface UserService {
    User getUserById(UUID id);
}
