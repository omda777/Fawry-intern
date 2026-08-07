import java.time.LocalDate;
import java.util.*;

public class PhotoManager {
    private ArrayList<Photo> photos;
    private HashMap<String, HashSet<Photo>> tagsPhoto;
    private HashMap<String, HashSet<Photo>> locationPhoto;
    private HashMap<LocalDate, HashSet<Photo>> datePhoto;

    public PhotoManager() {
        photos = new ArrayList<Photo>();
        tagsPhoto = new HashMap<>();
        locationPhoto = new HashMap<>();
        datePhoto = new HashMap<>();
    }

    public void uploadPhoto(Photo photo){
        photos.add(photo);
        processTags(photo);
        processLocation(photo);
        processDate(photo);
    }

    private void processTags (Photo photo){
        for (String tag : photo.getTags()){
            if(!tagsPhoto.containsKey(tag)){
                tagsPhoto.put(tag, new HashSet<>());
            }
            tagsPhoto.get(tag).add(photo);
        }
    }

    private void processLocation(Photo photo){
        String address = photo.getLocation().getAddress();
        if(!locationPhoto.containsKey(address)){
            locationPhoto.put(address, new HashSet<>());
        }
        locationPhoto.get(address).add(photo);
    }

    private void processDate(Photo photo){
        if(! datePhoto.containsKey(photo.getDate())){
            datePhoto.put(photo.getDate() , new HashSet<>());
        }
        datePhoto.get(photo.getDate()).add(photo);
    }

    public Set<Photo> searchByTag(String tag){
        if(tagsPhoto.containsKey(tag)){
            return tagsPhoto.get(tag);
        }
        return new HashSet<>();
    }

    public Set<Photo> searchByMultipleTags(Collection<String> tags){
        Set<Photo> ph = new HashSet<>();
        for(String tag : tags){
            if(tagsPhoto.containsKey(tag)){
                ph.addAll(tagsPhoto.get(tag));
            }
        }
        return ph;
    }

    public Set<Photo> searchByDate(LocalDate date){
        if(datePhoto.containsKey(date)){
            return datePhoto.get(date) ;
        }
        return new HashSet<>();
    }

    public Set<Photo> searchByLocation(String location){
        if(locationPhoto.containsKey(location)){
            return locationPhoto.get(location);
        }
        return new HashSet<>();
    }


    public Set<Photo> searchByLocation(double lat, double lon , double radius){
        HashSet<Photo> ph = new HashSet<>();
        for(Photo p : photos){
            if(p.getLocation().exists(lat,lon,radius)){
                ph.add(p);
            }
        }
        return ph;
    }
}
