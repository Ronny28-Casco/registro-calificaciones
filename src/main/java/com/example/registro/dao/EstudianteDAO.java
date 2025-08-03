package com.example.registro.dao;

import com.example.registro.model.Estudiante;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class EstudianteDAO {

    private MongoCollection<Document> coleccion;

    public EstudianteDAO() {
        MongoDatabase db = ConexionMongo.conectar();
        this.coleccion = db.getCollection("estudiantes");
    }

    public void insertar(Estudiante est) {
        Document doc = new Document("id", est.getId())
                .append("nombre", est.getNombre())
                .append("apellido", est.getApellido());
        coleccion.insertOne(doc);
        System.out.println("✅ Estudiante insertado en MongoDB");
    }
}
