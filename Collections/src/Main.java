import java.time.LocalDate;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        PhotoManager manager = new PhotoManager();

        // Upload some Egyptian photos
        manager.uploadPhoto(new Photo("1", "pyramids.jpg",
                LocalDate.of(2023, 3, 10),
                new Location("Giza" , 123.344 , 123.3434),
                Set.of("pyramids", "history", "egypt", "tourism")));

        manager.uploadPhoto(new Photo("2", "nile.jpg",
                LocalDate.of(2023, 4, 22),
                new Location("Cairo" , 100 , 90),
                Set.of("nile", "river", "sunset", "egypt")));

        manager.uploadPhoto(new Photo("3", "mosque.jpg",
                LocalDate.of(2023, 4, 22),
                new Location("Cairo" , 100 , 90),
                Set.of("mosque", "islamic", "architecture", "egypt")));

        manager.uploadPhoto(new Photo("4", "museum.jpg",
                LocalDate.of(2023, 5, 15),
                new Location("Cairo" , 100 , 90),
                Set.of("museum", "antiquities", "egypt", "pharaohs")));



        // Search by single tag
        System.out.println("===========================");
        System.out.println("Photos with tag 'egypt':");
        System.out.println("===========================");
        manager.searchByTag("egypt").forEach(System.out::println);

        // Search by date
        System.out.println("===========================");
        System.out.println("Photos taken on 2023-04-22:");
        System.out.println("===========================");
        manager.searchByDate(LocalDate.of(2023, 4, 22)).forEach(System.out::println);

        // Search by location
        System.out.println("===========================");
        System.out.println("Photos taken in Cairo:");
        System.out.println("===========================");
        manager.searchByLocation("Cairo").forEach(System.out::println);

        // Search by multiple tags
        System.out.println("===========================");
        System.out.println("Photos with tags [egypt, museum]:");
        System.out.println("===========================");
        manager.searchByMultipleTags(Set.of("egypt", "museum")).forEach(System.out::println);

        // Search by location Zone use latitude and longitude
        System.out.println("===========================");
        System.out.println("Photos taken [latitude = 120  , longitude = 120 , radius = 10 ]");
        System.out.println("===========================");
        manager.searchByLocation(120.0 , 120.0 , 10.0).forEach(System.out::println);
    }
}
     