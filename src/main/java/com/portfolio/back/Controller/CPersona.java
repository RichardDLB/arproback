package com.portfolio.back.Controller;

import com.portfolio.back.Dto.dtoPersona;
import com.portfolio.back.Entity.Persona;
import com.portfolio.back.Security.Controller.Mensaje;
import com.portfolio.back.Service.ServicioPersona;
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
@RequestMapping("/persona")
@CrossOrigin(origins = {"https://arprofront.web.app", "http://localhost:4200"})
public class CPersona {

    @Autowired
    ServicioPersona sPersona;

    @GetMapping("/lista")
    public ResponseEntity<List<Persona>> list() {
        return ResponseEntity.ok(sPersona.list());
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") int idPersona) {
        Optional<Persona> opt = sPersona.getOne(idPersona);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La persona solicitada no existe"));
        }
        return ResponseEntity.ok(opt.get());
    }

    @PostMapping("/create")
    public ResponseEntity<Mensaje> create(@Valid @RequestBody dtoPersona dtopersona) {
        String nombre = dtopersona.getNombrePersona().trim();
        if (sPersona.existsByNombrePersona(nombre)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("La persona ya existe"));
        }
        Persona persona = new Persona(
                nombre,
                dtopersona.getApellidoPersona().trim(),
                dtopersona.getProfesionPersona().trim(),
                dtopersona.getImgBannerPersona().trim(),
                dtopersona.getImgPerfilPersona().trim(),
                dtopersona.getEmailPersona().trim(),
                dtopersona.getTexPrePersona().trim()
        );
        sPersona.save(persona);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new Mensaje("Persona agregada"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Mensaje> update(@PathVariable("id") int idPersona, @Valid @RequestBody dtoPersona dtopersona) {
        Optional<Persona> opt = sPersona.getOne(idPersona);
        if (opt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La persona solicitada no existe"));
        }
        String nombre = dtopersona.getNombrePersona().trim();
        Optional<Persona> existente = sPersona.getByNombrePersona(nombre);
        if (existente.isPresent() && existente.get().getIdPersona() != idPersona) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Mensaje("Esa persona ya existe"));
        }
        Persona persona = opt.get();
        persona.setNombrePersona(nombre);
        persona.setApellidoPersona(dtopersona.getApellidoPersona().trim());
        persona.setProfesionPersona(dtopersona.getProfesionPersona().trim());
        persona.setImgBannerPersona(dtopersona.getImgBannerPersona().trim());
        persona.setImgPerfilPersona(dtopersona.getImgPerfilPersona().trim());
        persona.setEmailPersona(dtopersona.getEmailPersona().trim());
        persona.setTexPrePersona(dtopersona.getTexPrePersona().trim());
        sPersona.save(persona);
        return ResponseEntity.ok(new Mensaje("Persona actualizada"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Mensaje> delete(@PathVariable("id") int idPersona) {
        if (!sPersona.existsById(idPersona)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Mensaje("La persona solicitada no existe"));
        }
        sPersona.delete(idPersona);
        return ResponseEntity.ok(new Mensaje("Persona eliminada"));
    }
}
