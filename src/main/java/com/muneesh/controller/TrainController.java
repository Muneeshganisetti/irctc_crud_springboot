package com.muneesh.controller;

import com.muneesh.entity.Trains;
import com.muneesh.service.Train_Service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
 import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trains")
public class TrainController {
    @Autowired
    private Train_Service trainservice;

    @PostMapping("/add")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> AddTrain(@RequestBody Trains train){
        try{
            System.out.println("token is correct");
            Trains newtrain = trainservice.AddTrain(train) ;
            if(newtrain != null){
                return ResponseEntity.ok().body("Train Added Successfully");
            }
            else{
                return ResponseEntity.status(400).body("Failed to Save Train");
            }
            } catch (Exception e) {
            return  ResponseEntity.status(500).body("Error to save Train" + e.getMessage());
        }
        }

    @GetMapping("/search")
    public ResponseEntity<?>getAllTrains(@RequestParam String source, @RequestParam String destination){
        try {
            List<Trains> trains = trainservice.getAllTrains(source, destination);

            return ResponseEntity.ok(trains);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("No Trains found" + e.getMessage());
        }


    }
    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> UpdateTrain(@PathVariable long id,@RequestBody Trains train){
        Trains updatedTrain = trainservice.UpdateTrain(id,train);
        if(updatedTrain==null){
            return ResponseEntity.status(404).body("Train not found with ID: " + id);
        }
        else{
            return ResponseEntity.ok().body("Train updated successfully with ID: " + id);
        }
    }
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteTrain(@PathVariable Long id){
        Trains deleteTrain = trainservice.deleteTrain(id);
        if(deleteTrain == null){
            return ResponseEntity.status(404).body("Train not found with ID: " + id);
        }
        else{
            return ResponseEntity.ok().body("Train deleted successfully with ID: " + id);
        }


    }

}
