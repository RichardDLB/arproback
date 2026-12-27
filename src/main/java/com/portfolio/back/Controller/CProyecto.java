package com.portfolio.back.Controller;

import com.portfolio.back.Dto.dtoProyecto;
import com.portfolio.back.Entity.Proyecto;
import com.portfolio.back.Security.Controller.Mensaje;
import com.portfolio.back.Service.ServicioProyecto;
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
@RequestMapping("/proyecto")
@CrossOrigin(origins = {"https://arprofront.web.app", "http://localhost:4200"})
public class CProyecto {

    @Autowired
    ServicioProyecto sProyecto;

    @GetMapping("/lista")
    public ResponseEntity<List<Proyecto>> list() {
        return ResponseEntity.ok(sProyecto.list());
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") int idProyecto) {
        Optional<Proyecto> opt = sProyecto.getOne(idProyecto);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("El proyecto solicitado no existe"));
        }
        return ResponseEntity.ok(opt.get());
    }

    @PostMapping("/create")
    public ResponseEntity<Mensaje> create(@Valid @RequestBody dtoProyecto dtoproyecto) {
        String nombre = dtoproyecto.getNombreProyecto().trim();
        if (sProyecto.existsByNombreProyecto(nombre)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("El proyecto ya existe"));
        }
        Proyecto proyecto = new Proyecto(
                nombre,
                dtoproyecto.getDescripcionProyecto().trim(),
                dtoproyecto.getImg1Proyecto().trim(),
                dtoproyecto.getImg2Proyecto() != null ? dtoproyecto.getImg2Proyecto().trim() : "",
                dtoproyecto.getImg3Proyecto() != null ? dtoproyecto.getImg3Proyecto().trim() : ""
        );
        sProyecto.save(proyecto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new Mensaje("Proyecto agregado"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Mensaje> update(@PathVariable("id") int idProyecto, @Valid @RequestBody dtoProyecto dtoproyecto) {
        Optional<Proyecto> opt = sProyecto.getOne(idProyecto);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("El proyecto solicitado no existe"));
        }
        String nombre = dtoproyecto.getNombreProyecto().trim();
        Optional<Proyecto> existente = sProyecto.getByNombreProyecto(nombre);
        if (existente.isPresent() && existente.get().getIdProyecto() != idProyecto) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("Ese proyecto ya existe"));
        }
        Proyecto proyecto = opt.get();
        proyecto.setNombreProyecto(nombre);
        proyecto.setDescripcionProyecto(dtoproyecto.getDescripcionProyecto().trim());
        proyecto.setImg1Proyecto(dtoproyecto.getImg1Proyecto().trim());
        proyecto.setImg2Proyecto(dtoproyecto.getImg2Proyecto() != null ? dtoproyecto.getImg2Proyecto().trim() : "");
        proyecto.setImg3Proyecto(dtoproyecto.getImg3Proyecto() != null ? dtoproyecto.getImg3Proyecto().trim() : "");
        sProyecto.save(proyecto);
        return ResponseEntity.ok(new Mensaje("Proyecto actualizado"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Mensaje> delete(@PathVariable("id") int idProyecto) {
        if (!sProyecto.existsById(idProyecto)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("El proyecto solicitado no existe"));
        }
        sProyecto.delete(idProyecto);
        return ResponseEntity.ok(new Mensaje("Proyecto eliminado"));
    }
}
