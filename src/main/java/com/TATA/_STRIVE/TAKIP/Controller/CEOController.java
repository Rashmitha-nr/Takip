package com.TATA._STRIVE.TAKIP.Controller;

import com.TATA._STRIVE.TAKIP.Entity.CEO;
import com.TATA._STRIVE.TAKIP.Repository.CEORepository;
import com.TATA._STRIVE.TAKIP.Service.CEOService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Ceo")
public class CEOController {
    @Autowired
    private CEOService ceoService;
    @GetMapping("/Cfetch")
    public ResponseEntity<List<CEO>> getalldetails(){
        return ResponseEntity.ok(ceoService.getalldetails());
    }
    @PostMapping
    public ResponseEntity<CEO> insert(@RequestBody CEO ceo){
        return ResponseEntity.ok(ceoService.insert(ceo));
    }
    @PutMapping("{id}")
    public ResponseEntity<CEO> update(@PathVariable Integer id ,@RequestBody CEO ceo1){
        return ResponseEntity.ok(ceoService.update(id,ceo1));
    }
    @DeleteMapping("{id}")
    public ResponseEntity<CEO> delete(@PathVariable Integer id){
        return ResponseEntity.ok(ceoService.delete(id));
    }
}
