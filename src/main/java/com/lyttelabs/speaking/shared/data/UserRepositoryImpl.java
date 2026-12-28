package com.lyttelabs.speaking.shared.data;

import com.lyttelabs.speaking.shared.domain.UserRepository;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final UserJpaRepository jpaRepository;

    public UserRepositoryImpl(UserJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public boolean existsById(long userId) {
        return jpaRepository.existsById(userId);
    }
}
