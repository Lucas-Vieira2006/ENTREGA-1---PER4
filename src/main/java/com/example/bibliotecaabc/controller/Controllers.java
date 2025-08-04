package com.example.bibliotecaabc.controller;

import com.example.bibliotecaabc.model.*;
import com.example.bibliotecaabc.repository.BaseRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/bibliotecas")
public class Controllers {
    private BaseRepository<Biblioteca> repo = new BaseRepository<>();

    @GetMapping
    public List<Biblioteca> listAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Biblioteca findById(@PathVariable int id) {
        return repo.findById(id);
    }

    @PostMapping
    public Biblioteca save(@RequestBody Biblioteca b) {
        return repo.save(b);
    }

    @PutMapping("/{id}")
    public Biblioteca update(@PathVariable int id, @RequestBody Biblioteca b) {
        return repo.update(id, b);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return repo.delete(id) ? "Deletado" : "Nao encontrado";
    }
}

@RestController
@RequestMapping("/livros")
class LivroController {
    private BaseRepository<Livro> repo = new BaseRepository<>();

    @GetMapping
    public List<Livro> listAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Livro findById(@PathVariable int id) {
        return repo.findById(id);
    }

    @PostMapping
    public Livro save(@RequestBody Livro l) {
        return repo.save(l);
    }

    @PutMapping("/{id}")
    public Livro update(@PathVariable int id, @RequestBody Livro l) {
        return repo.update(id, l);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return repo.delete(id) ? "Deletado" : "Nao encontrado";
    }
}

@RestController
@RequestMapping("/autores")
class AutorController {
    private BaseRepository<Autor> repo = new BaseRepository<>();

    @GetMapping
    public List<Autor> listAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Autor findById(@PathVariable int id) {
        return repo.findById(id);
    }

    @PostMapping
    public Autor save(@RequestBody Autor a) {
        return repo.save(a);
    }

    @PutMapping("/{id}")
    public Autor update(@PathVariable int id, @RequestBody Autor a) {
        return repo.update(id, a);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return repo.delete(id) ? "Deletado" : "Nao encontrado";
    }
}

@RestController
@RequestMapping("/editoras")
class EditoraController {
    private BaseRepository<Editora> repo = new BaseRepository<>();

    @GetMapping
    public List<Editora> listAll() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Editora findById(@PathVariable int id) {
        return repo.findById(id);
    }

    @PostMapping
    public Editora save(@RequestBody Editora e) {
        return repo.save(e);
    }

    @PutMapping("/{id}")
    public Editora update(@PathVariable int id, @RequestBody Editora e) {
        return repo.update(id, e);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return repo.delete(id) ? "Deletado" : "Nao encontrado";
    }
}
