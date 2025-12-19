package com.muneesh.service;

import com.muneesh.Repository.StationRepository;
import com.muneesh.entity.Stations;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j

public class Stations_service {
    @Autowired
    private StationRepository stationRepository;

    public Stations addStations(Stations station) {
        try {
            log.info("station is saved successfully");
            return stationRepository.save(station);
        } catch (Exception e) {
            log.error("station is not saved: {}", e.getMessage());
            throw new RuntimeException("Not Saved" + e.getMessage());
        }

    }

    public List<Stations> getAllStations() {
        log.info("fetching all stations");
        return stationRepository.findAll();

    }

    @Transactional
    public Stations UpdateStation(Long id, Stations update) {
        Stations Existing = stationRepository.findById(id).orElseThrow(null);
        if (Existing == null) return null;

        if (update.getId() != 0) {
            Existing.setId(update.getId());
        }
        if (update.getName() != null) {
            Existing.setName(update.getName());
        }
        if (update.getCode() != null) {
            Existing.setCode(update.getCode());
        }
        return stationRepository.save(Existing);
    }

    public Stations Delete(Long id) {
        Optional<Stations> station = stationRepository.findById(id);
        if (station.isPresent()) {
            Stations s = station.get();
            stationRepository.deleteById(id);
            log.info("station deleted successfully with id: {}", id);
            return s;
        } else {
            throw new RuntimeException("Not Deleted");
        }
    }
}
