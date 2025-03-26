package services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Tables.locations;
import repository.LocationsRepo;

@Service
public class LocationsService {

    @Autowired
    private LocationsRepo locationsRepo;

    public List<locations> getAllLocations() {
        return locationsRepo.findAll();
    }

    public Optional<locations> getLocationById(String id) {
        return locationsRepo.findById(id);
    }

    public locations addLocation(locations location) {
        return locationsRepo.save(location);
    }

    public void deleteLocationById(String id) {
        locationsRepo.deleteById(id);
    }
}