public class Main {

    public static void main(String[] args) {
        if (MongoDBConnection.connect() != null) {
            System.out.println("dobro je");
        } else {
            System.out.println("nije dobro");
        }
        MongoDBConnection.disconnect();
    }
}

