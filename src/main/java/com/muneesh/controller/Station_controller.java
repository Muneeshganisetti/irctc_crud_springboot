package com.muneesh.controller;

import com.muneesh.entity.Stations;
import com.muneesh.service.Stations_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stations")
public class Station_controller {
    @Autowired
    public Stations_service service;
   @PostMapping("/add")
   @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> addStations(@RequestBody Stations station){
        try{
            Stations stations = service.addStations(station);
            if(stations != null){
                return ResponseEntity.ok().body("Station Added Successfully");
            }
            else {
                return  ResponseEntity.status(400).body("Failed to save stations");
            }
        } catch (Exception e) {
            return ResponseEntity.status(500).body("error to save");
        }
    }
     @GetMapping("/all")
     @PreAuthorize("hasRole('ADMIN') or hasRole('USER')")
     public ResponseEntity<List<Stations>> getAllStations(){
       try{
           List<Stations> stations = service.getAllStations();
           return ResponseEntity.ok(stations);
       } catch (Exception e) {
           return ResponseEntity.status(500).body(null);
       }
    }
    @PutMapping("/update/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> updateStations(@PathVariable Long id,@RequestBody Stations station){
       Stations update = service.UpdateStation(id,station);
       if(update == null){
           return ResponseEntity.status(404).body("Stations not found with id"+id);
       }
       else{
           return ResponseEntity.ok().body("Stations Updated success"+ id);
       }
    }
    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> DeleteStations(@PathVariable Long id){
       Stations delete = service.Delete(id);
       if(delete == null){
           return ResponseEntity.status(400).body("Stations not found with" + id);
       }
       else{
           return ResponseEntity.ok().body("Stations deleted  with" + id);

       }

    }
}
