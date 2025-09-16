package com.sajid.personal_finance_tracker.repositories;

import com.sajid.personal_finance_tracker.modal.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<UserEntity, String> {
    UserEntity findByUserName(String username);
}
