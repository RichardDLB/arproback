package com.portfolio.back.Controller;

import com.portfolio.back.Dto.dtoEducacion;
import com.portfolio.back.Entity.Educacion;
import com.portfolio.back.Security.Controller.Mensaje;
import com.portfolio.back.Service.ServicioEducacion;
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
@RequestMapping("/educacion")
@CrossOrigin(origins = {"https://arprofront.web.app", "http://localhost:4200"})
public class CEducacion {

    @Autowired
    ServicioEducacion sEducacion;

    @GetMapping("/lista")
    public ResponseEntity<List<Educacion>> list() {
        return ResponseEntity.ok(sEducacion.list());
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") int idEducacion) {
        Optional<Educacion> opt = sEducacion.getOne(idEducacion);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La educación solicitada no existe"));
        }
        return ResponseEntity.ok(opt.get());
    }

    @PostMapping("/create")
    public ResponseEntity<Mensaje> create(@Valid @RequestBody dtoEducacion dtoedu) {
        String nombre = dtoedu.getNombreEducacion().trim();
        if (sEducacion.existsByNombreEducacion(nombre)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("La educación ya existe"));
        }
        Educacion educacion = new Educacion(nombre, dtoedu.getDescripcionEducacion().trim());
        sEducacion.save(educacion);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new Mensaje("Educación agregada"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Mensaje> update(@PathVariable("id") int idEducacion, @Valid @RequestBody dtoEducacion dtoedu) {
        Optional<Educacion> opt = sEducacion.getOne(idEducacion);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La educación solicitada no existe"));
        }
        String nombre = dtoedu.getNombreEducacion().trim();
        Optional<Educacion> existente = sEducacion.getByNombreEducacion(nombre);
        if (existente.isPresent() && existente.get().getIdEducacion() != idEducacion) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("Esa educación ya existe"));
        }
        Educacion educacion = opt.get();
        educacion.setNombreEducacion(nombre);
        educacion.setDescripcionEducacion(dtoedu.getDescripcionEducacion().trim());
        sEducacion.save(educacion);
        return ResponseEntity.ok(new Mensaje("Educación actualizada"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Mensaje> delete(@PathVariable("id") int idEducacion) {
        if (!sEducacion.existsById(idEducacion)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La educación solicitada no existe"));
        }
        sEducacion.delete(idEducacion);
        return ResponseEntity.ok(new Mensaje("Educación eliminada"));
    }
}
