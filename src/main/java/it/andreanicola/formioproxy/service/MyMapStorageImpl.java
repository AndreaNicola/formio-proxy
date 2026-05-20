package it.andreanicola.formioproxy.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class MyMapStorageImpl implements MyStorage {

    private final Map<String, byte[]> map = new HashMap<String, byte[]>();

    @Override
    public byte[] get(String filename) {
        return map.get(filename);
    }

    @Override
    public void save(String filename, byte[] data) {
        map.put(filename, data);
    }
}
