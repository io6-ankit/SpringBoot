package com.example.fourth.controler;

import com.example.fourth.entity.JournalEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/journal")
public class JournalEnteryController {


    private Map<Long,JournalEntity> journalEntries=new HashMap<>();

   @GetMapping//getall
    public List<JournalEntity> getAll(){
return  new ArrayList<>(journalEntries.values());
    }
    @PostMapping//Post create
    public boolean createEntery(@RequestBody JournalEntity myEntery){
journalEntries.put(myEntery.getId(), myEntery);
return true;
    }
    @GetMapping("id/{myId}")//get by id
    public JournalEntity getJournalEntityById(@PathVariable Long myId){
       return journalEntries.get(myId);
    }
@DeleteMapping("/id/{myId}")
public JournalEntity deleteJournalEntityById(@PathVariable Long myId){
       return journalEntries.remove(myId);
}
@PutMapping("id/{id}")
public JournalEntity updateJournalEntriesById(@PathVariable Long id, @RequestBody JournalEntity myEntery){
       return journalEntries.put(id,myEntery);
}
}
