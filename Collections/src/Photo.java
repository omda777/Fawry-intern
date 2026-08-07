import java.time.LocalDate;
import java.util.Date;
import java.util.Set;

public class Photo {
    private String id ;
    private String url;
    private LocalDate date ;
    private Location location ;
    private Set<String> tags ;

    public Photo(String id, String url, LocalDate date , Location location, Set<String> tags) {
        this.url = url;
        this.id = id;
        this.date = date;
        this.location = location;
        this.tags = tags ;
    }

    public String getUrl() {
        return url;
    }
    public String getId() {
        return id;
    }

    public Location getLocation() {
        return location;
    }

    public LocalDate getDate() {
        return date;
    }

    public Set<String> getTags() {
        return tags;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("ID       : " + this.id + "\n");
        sb.append("Url      : " + this.url + "\n");
        sb.append("Date     : " + this.date + "\n");
        sb.append("Location : " + this.location + "\n");
        sb.append("Tags     : " + this.tags + "\n");
        sb.append("------------------------------------------");
        return sb.toString();
    }
}
