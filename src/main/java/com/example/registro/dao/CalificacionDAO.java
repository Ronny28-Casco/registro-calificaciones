package com.example.registro.dao;

import com.example.registro.model.Calificacion;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class CalificacionDAO {
    private final MongoCollection<Document> coleccion;

    public CalificacionDAO() {
        String uri = "mongodb+srv://rscasco:Ya1wJ3rTQRmC5rV8@cluster0.elejfpy.mongodb.net/?retryWrites=true&w=majority&appName=Cluster0";
        MongoClient cliente = MongoClients.create(uri);
        MongoDatabase baseDatos = cliente.getDatabase("registro_calificaciones");
        coleccion = baseDatos.getCollection("calificaciones");
    }

    public void insertar(Calificacion c) {
        Document doc = new Document("estudiante", c.getEstudiante())
                .append("materia", c.getMateria())
                .append("nota", c.getNota());
        coleccion.insertOne(doc);
    }
}
