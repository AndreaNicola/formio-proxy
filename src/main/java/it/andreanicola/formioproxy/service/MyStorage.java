package it.andreanicola.formioproxy.service;

public interface MyStorage {


    byte[] get(String filename);

    void save(String filename, byte[] data);
}
