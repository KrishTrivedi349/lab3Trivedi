/**
 * Project: Lab 3
 * Purpose Details: A Java application that connects to a Mongo database and performs CRUD operations on a customers table
 * Course: IST 242
 * Author: Krish Trivedi
 * Date Developed: 2/26/26
 * Last Date Changed: 3/1/26
 * Rev:
 */

import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.FindIterable;
import org.bson.Document;

class ShopMongo{
    public static void main(String[] args) {
        // Create a MongoClient using the factory method
        try (MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017")) {
            // Access the database and collection
            MongoDatabase database = mongoClient.getDatabase("your_database_name");
            MongoCollection<Document> collection = database.getCollection("customers");


            // Example: Insert a document
            Document newCustomer = new Document("first_name", "John")
                    .append("last_name", "Doe")
                    .append("age", 20)
                    .append("email", "123@hotmail.com")
                    .append("phoneNumber", "(215)792-2434")
                    .append("dateOfBirth", "2006-01-20")
                    .append("gender", "Male")
                    .append("newsletterSubscribed", "true")
                    .append("loyaltyPoints", "11");
            collection.insertOne(newCustomer);

            // Insert customer 2
            Document newCustomer2 = new Document("first_name", "Stuart")
                    .append("last_name", "Little")
                    .append("age", 26)
                    .append("email", "stuart@yahoo.com")
                    .append("phoneNumber", "(484)767-6456")
                    .append("dateOfBirth", "2000-02-14")
                    .append("gender", "Male")
                    .append("newsletterSubscribed", "false")
                    .append("loyaltyPoints", "537");
            collection.insertOne(newCustomer2);

            // Insert customer 3
            Document newCustomer3 = new Document("first_name", "Kate")
                    .append("last_name", "Smith")
                    .append("age", 22)
                    .append("email", "kate@gmail.com")
                    .append("phoneNumber", "(267)646-103")
                    .append("dateOfBirth", "2003-04-24")
                    .append("gender", "Female")
                    .append("newsletterSubscribed", "false")
                    .append("loyaltyPoints", "2344");
            collection.insertOne(newCustomer3);

            // Insert customer 4
            Document newCustomer4 = new Document("first_name", "Johnny")
                    .append("last_name", "Bravo")
                    .append("age", 45)
                    .append("email", "johnny@aol.comm")
                    .append("phoneNumber", "(610)526-6021")
                    .append("dateOfBirth", "1980-04-17")
                    .append("gender", "Male")
                    .append("newsletterSubscribed", "true")
                    .append("loyaltyPoints", "7135");
            collection.insertOne(newCustomer4);

            // Read
            FindIterable<Document> customers = collection.find();
            for (Document customer : customers) {
                System.out.println(customer.toJson());
            }

            // Update
            Document updatedCustomer = new Document("$set", new Document("first_name", "Updated First Name"));
            collection.updateOne(new Document("first_name", "John"), updatedCustomer);

            // Read again
            customers = collection.find();
            for (Document customer : customers) {
                System.out.println(customer.toJson());
            }

            // Delete
            collection.deleteOne(new Document("first_name", "John"));

        }
    }
}
