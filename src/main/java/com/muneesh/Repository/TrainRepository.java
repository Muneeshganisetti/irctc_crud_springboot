package com.muneesh.Repository;

import com.muneesh.entity.Trains;
import org.apache.el.stream.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TrainRepository extends JpaRepository<Trains,Long> {
    @Query("SELECT t FROM Trains t " +
            "WHERE t.sourceStation.code = :source " +
            "AND t.destinationStation.code = :destination")
    List<Trains>searchBySourceAndDestination(@Param("source")String sourceStation,  @Param("destination") String destinationStation);



}
