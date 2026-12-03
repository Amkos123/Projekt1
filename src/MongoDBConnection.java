
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
public class MongoDBConnection {
    private static final String CONNECTION_STRING =
         System.getenv("konekcija");
    private static MongoClient mongoClient;
    public static MongoDatabase connect() {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            MongoDatabase database =
                    mongoClient.getDatabase("PawPal");
            // Stvarna provjera komunikacije sa serverom
            database.runCommand(new Document("ping", 1));
            System.out.println("Uspjesno povezivanje na MongoDB!");
            System.out.println("Baza: " + database.getName());
            return database;
        } catch (Exception e) {
            System.out.println("Greska prilikom povezivanja!");
            e.printStackTrace();
            return null;
        }
    }
    public static void disconnect() {
        if (mongoClient != null) {
            mongoClient.close();
            mongoClient = null;
            System.out.println("MongoDB konekcija zatvorena.");
        }
    }
}