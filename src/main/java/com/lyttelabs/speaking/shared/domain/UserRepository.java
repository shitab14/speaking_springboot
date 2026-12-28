package com.lyttelabs.speaking.shared.domain;

public interface UserRepository {

    boolean existsById(long userId);
}
