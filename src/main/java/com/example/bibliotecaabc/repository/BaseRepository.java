package com.example.bibliotecaabc.repository;

import java.util.*;

public class BaseRepository<T> {
    private List<T> lista = new ArrayList<>();
    private int currentId = 1;

    public List<T> findAll() {
        return lista;
    }

    public T findById(int id) {
        return lista.stream()
                .filter(obj -> {
                    try {
                        return (int) obj.getClass().getMethod("getId").invoke(obj) == id;
                    } catch (Exception e) {
                        return false;
                    }
                })
                .findFirst().orElse(null);
    }

    public T save(T obj) {
        try {
            obj.getClass().getMethod("setId", int.class).invoke(obj, currentId++);
        } catch (Exception e) {
            e.printStackTrace();
        }
        lista.add(obj);
        return obj;
    }

    public boolean delete(int id) {
        return lista.removeIf(obj -> {
            try {
                return (int) obj.getClass().getMethod("getId").invoke(obj) == id;
            } catch (Exception e) {
                return false;
            }
        });
    }

    public T update(int id, T novoObj) {
        T antigo = findById(id);
        if (antigo != null) {
            delete(id);
            try {
                novoObj.getClass().getMethod("setId", int.class).invoke(novoObj, id);
            } catch (Exception e) {
                e.printStackTrace();
            }
            lista.add(novoObj);
            return novoObj;
        }
        return null;
    }
}
