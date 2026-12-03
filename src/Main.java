import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import java.time.LocalDate;
public class Main {

    public static void main(String[] args) {
        if (MongoDBConnection.connect() != null) {
            System.out.println("dobro je");
        } else {
            System.out.println("nije dobro");
        }
        MongoCollection <Document> collection = MongoDBConnection.connect().getCollection("dogs");
        Dog ker = new Dog("Buddy", LocalDate.of(2021, 3, 15), "Mješanac",
                "M", 18.0, true, true);
        ker.setNotes("Miran, voli djecu");
        ker.setId(Dog.findNextId(collection));

        collection.insertOne(ker.toDocument());
        System.out.println("Pas dodan, id: " + ker.getId());
        MongoDBConnection.disconnect();
    }
}

