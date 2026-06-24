package com.zoody.journal.Controller;

import com.zoody.journal.Model.Journal;
import com.zoody.journal.service.JournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;



import java.net.URISyntaxException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalController {
    @Autowired
    JournalService ser;
    //Fetch All
    @GetMapping
    public ResponseEntity<List<Journal>> getJournal(){
        return ser.getAllJournal();
    }

    @GetMapping("/{title}")
    public ResponseEntity<Journal> getJournalByTitle(@PathVariable("title") String title){
        return ser.getJournalByTitle(title);
    }

    @PostMapping
    public ResponseEntity<Journal> createJournal(@RequestBody Journal j, Authentication auth) throws URISyntaxException {
         j.setDatetime(LocalDateTime.now());
        return ser.createJournal(j);
    }

    @PutMapping
    public ResponseEntity<Journal> updateJournal(@RequestBody Journal j, Authentication auth) throws URISyntaxException {
        return ser.putJournal(j);
    }

    @DeleteMapping
    public ResponseEntity<Journal> deleteJournal(@RequestBody Journal j, Authentication auth){
        return ser.deleteJournal(j);
    }

    @GetMapping("/journalList/{username}")
    public List<Journal> getJournalsList(@PathVariable("username") String username){
        return ser.getJournalListUser(username);
    }


}
