package com.portfolio.back.Controller;

import com.portfolio.back.Dto.dtoExperiencia;
import com.portfolio.back.Entity.Experiencia;
import com.portfolio.back.Security.Controller.Mensaje;
import com.portfolio.back.Service.ServicioExperiencia;
import java.util.List;
import java.util.Optional;
import javax.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/experiencia")
@CrossOrigin(origins = {"https://arprofront.web.app", "http://localhost:4200"})
public class CExperiencia {

    @Autowired
    ServicioExperiencia sExperiencia;

    @GetMapping("/lista")
    public ResponseEntity<List<Experiencia>> list() {
        return ResponseEntity.ok(sExperiencia.list());
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") int idExperiencia) {
        Optional<Experiencia> opt = sExperiencia.getOne(idExperiencia);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La experiencia solicitada no existe"));
        }
        return ResponseEntity.ok(opt.get());
    }

    @PostMapping("/create")
    public ResponseEntity<Mensaje> create(@Valid @RequestBody dtoExperiencia dtoexp) {
        String nombre = dtoexp.getNombreExperiencia().trim();
        if (sExperiencia.existsByNombreExperiencia(nombre)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("La experiencia ya existe"));
        }
        Experiencia experiencia = new Experiencia(nombre, dtoexp.getDescripcionExperiencia().trim());
        sExperiencia.save(experiencia);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new Mensaje("Experiencia guardada"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Mensaje> update(@PathVariable("id") int idExperiencia, @Valid @RequestBody dtoExperiencia dtoexp) {
        Optional<Experiencia> opt = sExperiencia.getOne(idExperiencia);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La experiencia solicitada no existe"));
        }
        String nombre = dtoexp.getNombreExperiencia().trim();
        Optional<Experiencia> existente = sExperiencia.getByNombreExperiencia(nombre);
        if (existente.isPresent() && existente.get().getIdExperiencia() != idExperiencia) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("Esa experiencia ya existe"));
        }
        Experiencia experiencia = opt.get();
        experiencia.setNombreExperiencia(nombre);
        experiencia.setDescripcionExperiencia(dtoexp.getDescripcionExperiencia().trim());
        sExperiencia.save(experiencia);
        return ResponseEntity.ok(new Mensaje("Experiencia actualizada"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Mensaje> delete(@PathVariable("id") int idExperiencia) {
        if (!sExperiencia.existsById(idExperiencia)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La experiencia solicitada no existe"));
        }
        sExperiencia.delete(idExperiencia);
        return ResponseEntity.ok(new Mensaje("Experiencia eliminada"));
    }
}
