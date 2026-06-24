package com.zoody.journal.Repository;

import com.zoody.journal.Model.Journal;
import com.zoody.journal.Model.User;
import com.zoody.journal.UtilityClasses.Email;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;


@Repository
public interface UserRepo extends MongoRepository<User, String> {

    Optional<User> findByUsername(String username);

    User findByEmail(Email email);

    List<Journal> findByJournals(String id);
}
