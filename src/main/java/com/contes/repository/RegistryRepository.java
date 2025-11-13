package com.contes.repository;

import com.contes.config.MongoConfig;
import com.contes.model.Registry;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;

public class RegistryRepository {

    public RegistryRepository(){
        insert(new Registry("conte", "conte"));
    }

    private final MongoCollection<Registry> collection =
            MongoConfig.db.getCollection("login-page", Registry.class);


    public void insert(Registry e){
        collection.insertOne(e);
    }

    public Registry findByUsername(String username){
        return collection.find(Filters.eq("userName", username)).first();
    }
}
