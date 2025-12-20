package com.muneesh.service;

import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;
import com.muneesh.Repository.TrainRepository;
 import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.muneesh.entity.Trains;

 import java.util.*;


@Service
public class Train_Service {
    @Autowired
    private TrainRepository repository;

    public Trains AddTrain(Trains train) {
 try{
     return repository.save(train);
 }
 catch (Exception e) {

     throw new RuntimeException("error saving train" + e.getMessage());
 }
    }
    public List<Trains> getAllTrains(String source, String destination){
        List<Trains> trains;  // declare outside try
        try{
            trains = repository.searchBySourceAndDestination(source.trim(), destination.trim());
            if(trains.isEmpty()){
                throw new RuntimeException("No trains found from " + source + " to " + destination);
            }
        }
        catch(Exception e){
            throw new RuntimeException("Failed to get trains: " + e.getMessage());
        }
        return trains;  // now accessible
    }


    public Trains UpdateTrain(Long id,Trains update){
        Trains existing = repository.findById(id).orElse(null);
        if(existing == null) return null;

        if(update.getTrain_id()!=0){
            existing.setTrain_id(update.getTrain_id());
        }
        if(update.getName() != null){
            existing.setName(update.getName());
        }
        if (update.getDeparture_time() != null) {
            existing.setDeparture_time(update.getDeparture_time());
        }
        if (update.getArrival_time() != null) {
            existing.setArrival_time(update.getArrival_time());
        }
        if (update.getSourceStation() != null) {
            existing.setSourceStation(update.getSourceStation());
        }
        if (update.getDestinationStation() != null) {
            existing.setDestinationStation(update.getDestinationStation());
        }
        if (update.getTotal_seats() != 0) {
            existing.setTotal_seats(update.getTotal_seats());
        }
        if (update.getAvailable_seats() != 0) {
            existing.setAvailable_seats(update.getAvailable_seats());
        }
        if (update.getTicket_fare() != 0) {
            existing.setTicket_fare(update.getTicket_fare());
        }

        return repository.save(existing);
    }



    public  Trains deleteTrain(Long id){
        Optional<Trains> deleteTrain = repository.findById(id);
        if(deleteTrain.isPresent()){
            Trains t = deleteTrain.get();
            repository.deleteById(id);
            return t;
        }
        else{
            throw new RuntimeException("Train Not Found with ID: " + id);
        }
    }

    public List<Trains>  deleteAll(){
        List<Trains> trains = repository.findAll();
        repository.deleteAll();
        return trains;
    }
}
