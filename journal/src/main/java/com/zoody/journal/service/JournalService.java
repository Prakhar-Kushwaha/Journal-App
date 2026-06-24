package com.zoody.journal.service;


import com.zoody.journal.Model.Journal;
import com.zoody.journal.Model.User;
import com.zoody.journal.Repository.JournalRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;



import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class JournalService {

    @Autowired
    JournalRepo service;

    @Autowired
    UserService userService;

    public  ResponseEntity<List<Journal>> getAllJournal(){
        List<Journal> list = service.findAll();
        return new ResponseEntity<>(list , HttpStatus.OK);
    }
    public ResponseEntity<Journal> getJournalByTitle(String title){
        Journal j = service.findByTitleIgnoreCase(title).get();
        return new ResponseEntity<>(j, HttpStatus.OK);
    }

@Transactional
    public ResponseEntity<Journal> putJournal(Journal j ) throws URISyntaxException {
        Journal newJ = service.findById(j.getId()).orElse(null);
        if(newJ == null){
            return  ResponseEntity.notFound().build();
        }
        else {
            createJournal(j);
            return ResponseEntity.ok(j);
        }

    }
@Transactional
    public ResponseEntity<Journal> createJournal(Journal j) throws URISyntaxException {
        j.setDatetime(LocalDateTime.now());
        User user = userService.getUserByUsername(j.getUser());
        if(user!= null ){
            Journal entryRef = service.save(j);//Getting id of Journal
            List<Journal> list = user.getJournals();//Fetching list
            if(list == null){
                list = new ArrayList<>();
            }
            list.add(j);//Adding
            userService.save(user);
            return ResponseEntity.created(URI.create("/journal/createJournal" + entryRef.getId())).body(entryRef);
        }
        else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);//Means user is either deleted or never existed
        }
    }
@Transactional
    public ResponseEntity<Journal> deleteJournal(Journal j){
        Optional<Journal> t = service.findById(j.getId());
        User user = userService.getUserByUsername(j.getUser());
        if(user!= null){
            user.getJournals().removeIf(x -> x.getId().equals(j.getId()));
            //userService.updateUser(user);
            userService.save(user);
        }
        if(t.isPresent()){
            service.delete(j);
            return ResponseEntity.ok(t.get());
        }else{
            return ResponseEntity.badRequest().build();
        }
    }


    //Will fetch the list of journals , by username from Journal Collection
    public List<Journal> getJournalListUser(String username){
        return service.findByUser(username);
    }


}
