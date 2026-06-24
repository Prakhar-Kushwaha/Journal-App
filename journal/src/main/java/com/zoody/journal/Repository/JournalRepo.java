package com.zoody.journal.Repository;


import com.zoody.journal.Model.Journal;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface JournalRepo extends MongoRepository<Journal, String> {
    public List<Journal> findByUser(String user);

    public Optional<Journal> findByTitleIgnoreCase(String title);


}
