package com.zoody.journal.service;





import com.zoody.journal.Model.User;
import com.zoody.journal.Model.Journal;
import com.zoody.journal.Repository.JournalRepo;
import com.zoody.journal.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.*;

@Service
public class UserService {

    @Autowired
    UserRepo service ;
    @Autowired
    JournalRepo journalService;


    @Autowired
    PasswordEncoder encode;





    public List<User> getAllUser(){
        return service.findAll();
    }
    public User getUserByUsername(String username){
        Optional<User>  user = service.findByUsername(username);
        return user.orElse(null);
    }

    @Transactional
    public boolean save(User user){
        user.setPassword(encode.encode(user.getPassword()));
        //user.setRoles(Arrays.asList("user","guest"));
        service.save(user);
        return true;
    }

    @Transactional
    //Not going to use this
    public boolean updateUser(User user) {
        Optional<User> existingUserOpt = service.findByUsername(user.getUsername());

        if (existingUserOpt.isPresent()) {
            User existingUser = existingUserOpt.get();
            if(existingUser.getJournals() == null){
                existingUser.setJournals(new ArrayList<>());
            }
             //Preserve existing journals and add new ones (without duplicates)
            if (user.getJournals() != null) {

                for (Journal newJournal : user.getJournals()) {

                        boolean isDuplicate = existingUser.getJournals().stream().filter(Objects::nonNull)
                                .anyMatch(journal -> journal.getTitle().equals(newJournal.getTitle())); // Compare based on title

                        if (!isDuplicate) {
                            existingUser.getJournals().add(newJournal);
                        }
                }
            }

            // Update only non-null fields
            if (user.getUsername() != null) {
                existingUser.setUsername(user.getUsername());
            }
            if (user.getEmail() != null) {
                existingUser.setEmail(user.getEmail());
            }
            //Add  bio feild if necessary
            // Add other fields as necessary...

            service.save(existingUser); // ✅ Save merged object
            return true;
        }
        return false;
    }


    public boolean createUser(User user){
        user.setJournals(new ArrayList<>());
        service.save(user);
        return true;
    }
@Transactional
    public ResponseEntity<User> deleteUser(String u){
        Optional<User> user1 = service.findById(u);
        //deleting all journals of the user , if user getting deleted
        if(user1.isPresent()){
            for(Journal j : user1.get().getJournals()){
                journalService.delete(j);
            }
            service.delete(user1.get());
            return ResponseEntity.ok(user1.get());
        }else {
            return ResponseEntity.badRequest().build();
        }

    }
}
