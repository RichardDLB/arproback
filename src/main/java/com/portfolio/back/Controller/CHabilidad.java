package com.portfolio.back.Controller;

import com.portfolio.back.Dto.dtoHabilidad;
import com.portfolio.back.Entity.Habilidad;
import com.portfolio.back.Security.Controller.Mensaje;
import com.portfolio.back.Service.ServicioHabilidad;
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
@RequestMapping("/habilidad")
@CrossOrigin(origins = {"https://arprofront.web.app", "http://localhost:4200"})
public class CHabilidad {

    @Autowired
    ServicioHabilidad sHabilidad;

    @GetMapping("/lista")
    public ResponseEntity<List<Habilidad>> list() {
        return ResponseEntity.ok(sHabilidad.list());
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") int idHabilidad) {
        Optional<Habilidad> opt = sHabilidad.getOne(idHabilidad);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La habilidad solicitada no existe"));
        }
        return ResponseEntity.ok(opt.get());
    }

    @PostMapping("/create")
    public ResponseEntity<Mensaje> create(@Valid @RequestBody dtoHabilidad dtohabilidad) {
        String nombre = dtohabilidad.getNombreHabilidad().trim();
        if (sHabilidad.existsByNombreHabilidad(nombre)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("La habilidad ya existe"));
        }
        Habilidad habilidad = new Habilidad(nombre, dtohabilidad.getPorcentajeHabilidad().trim());
        sHabilidad.save(habilidad);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new Mensaje("Habilidad agregada"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Mensaje> update(@PathVariable("id") int idHabilidad, @Valid @RequestBody dtoHabilidad dtohabilidad) {
        Optional<Habilidad> opt = sHabilidad.getOne(idHabilidad);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La habilidad solicitada no existe"));
        }
        String nombre = dtohabilidad.getNombreHabilidad().trim();
        Optional<Habilidad> existente = sHabilidad.getByNombreHabilidad(nombre);
        if (existente.isPresent() && existente.get().getIdHabilidad() != idHabilidad) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("Esa habilidad ya existe"));
        }
        Habilidad habilidad = opt.get();
        habilidad.setNombreHabilidad(nombre);
        habilidad.setPorcentajeHabilidad(dtohabilidad.getPorcentajeHabilidad().trim());
        sHabilidad.save(habilidad);
        return ResponseEntity.ok(new Mensaje("Habilidad actualizada"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Mensaje> delete(@PathVariable("id") int idHabilidad) {
        if (!sHabilidad.existsById(idHabilidad)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La habilidad solicitada no existe"));
        }
        sHabilidad.delete(idHabilidad);
        return ResponseEntity.ok(new Mensaje("Habilidad eliminada"));
    }
}
