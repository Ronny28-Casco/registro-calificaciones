package com.example.registro.dao;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {

    // URI completa proporcionada por MongoDB Atlas
    private static final String URI = "mongodb+srv://rscasco:Ya1wJ3rTQRmC5rV8@cluster0.elejfpy.mongodb.net/?retryWrites=true&w=majority&appName=Cluster0";
    
    // Nombre de la base de datos que usarás
    private static final String DB_NAME = "registro";

    public static MongoDatabase conectar() {
        MongoClient cliente = MongoClients.create(URI);
        return cliente.getDatabase(DB_NAME);
    }
}
