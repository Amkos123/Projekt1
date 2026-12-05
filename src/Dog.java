
import java.time.LocalDate;

import com.mongodb.client.model.Sorts;
import org.bson.Document;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

//klasa
public class Dog {
    private static int id = 0;
    private String name;
    private LocalDate dateOfBirth;
    private String breed;
    private String state;
    private String gender;
    private double weight;
    private boolean isVaccinated;
    private boolean isNeutered;
    private String notes;
    private LocalDate dateOfArrival;
    private String size;

    //konstruktor
    public Dog(String name, LocalDate dateOfBirth, String breed, String gender,
               double weight, boolean isVaccinated, boolean isNeutered, String size, String state) {
        this.id=findNextId(MongoDBConnection.connect().getCollection("dogs"));
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.breed = breed;
        this.gender = gender;
        this.weight = weight;
        this.state = state;
        this.isVaccinated = isVaccinated;
        this.isNeutered = isNeutered;
        this.size = size;
        this.dateOfArrival = LocalDate.now();
    }



    //setteri i getteri
    public int getId() {
        return id;
    }
    public int setId(int id) {
        return this.id = id;
    }
    public String getName() {
        return name;
    }


    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getBreed() {
        return breed;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public boolean getVaccinated() {
        return isVaccinated;
    }

    public void setVaccinated(boolean isVaccinated) {
        this.isVaccinated = isVaccinated;
    }

    public boolean getNeutered() {
        return isNeutered;
    }

    public void setNeutered(boolean isNeutered) {
        this.isNeutered = isNeutered;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDate getDateOfArrival() {
        return dateOfArrival;
    }


    public void setBreed(String breed) {
        this.breed = breed;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    //Konverzija u  dokument
    public Document toDocument() {
        Document document = new Document("name", name)
                .append("Id", id)
                .append("dateOfBirth", dateOfBirth.toString())
                .append("breed", breed)
                .append("state", state)
                .append("gender", gender)
                .append("weight", weight)
                .append("isVaccinated", isVaccinated)
                .append("isNeutered", isNeutered)
                .append("notes", notes)
                .append("dateOfArrival", dateOfArrival.toString())
                .append("size", size);
        return document;
    }
//metoda za određivanje id-a
    public static int findNextId(MongoCollection<Document> collection) {
        Document zadnji = collection.find()
                .sort(Sorts.descending("Id"))
                .first();
        return zadnji == null ? 1 : zadnji.getInteger("Id") + 1;

    }
}
