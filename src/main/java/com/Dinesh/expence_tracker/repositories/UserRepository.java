package com.Dinesh.expence_tracker.repositories;

import com.Dinesh.expence_tracker.entities.UserInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserInfo,Long> {

    UserInfo findByUsername(String username);

}
