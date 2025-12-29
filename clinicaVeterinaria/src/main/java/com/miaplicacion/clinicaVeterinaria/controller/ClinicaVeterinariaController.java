package com.miaplicacion.clinicaVeterinaria.controller;

import com.miaplicacion.clinicaVeterinaria.model.Mascota;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ClinicaVeterinariaController {
    private List<Mascota> listaMascotas = new ArrayList<>();

    public ClinicaVeterinariaController(){
        listaMascotas.add(new Mascota(1L, "Firulais", "Perro", "2024-05-10", "Juan Perez"));
        listaMascotas.add(new Mascota(2L, "Michi", "Gato", "2019-08-22", "Ana Gomez"));
        listaMascotas.add(new Mascota(3L, "Nemo", "Pez", "2020-11-15", "Carlos Ruiz"));
        listaMascotas.add(new Mascota(4L, "Toby", "Perro", "2017-03-30", "Laura Martinez"));
        listaMascotas.add(new Mascota(5L, "Luna", "Gato", "2023-01-05", "Miguel Torres"));
    }

    @GetMapping("/mascotasResponseEntity")
    ResponseEntity<List> traerMascotas() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(listaMascotas);
    }

    @GetMapping ("/mascotas/{id}")
    public ResponseEntity<Mascota> obtenerLibroPorId(@PathVariable Long id){
        List<Mascota> resultado = new ArrayList<>();
        for (Mascota m : listaMascotas){
            if (m.getId().equals(id)){
                resultado.add(m);
            }
        }

        if (resultado.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body( resultado.get(0));
    }

    @GetMapping("/mascotas/menores")
    public ResponseEntity<List<Mascota>> obtenerMascotasMenores(@RequestParam int edad) {

        List<Mascota> resultado = new ArrayList<>();

        LocalDate hoy = LocalDate.now();

        for (Mascota m : listaMascotas) {

            LocalDate nacimiento = LocalDate.parse(m.getFechaNacimiento());
            int edadMascota = Period.between(nacimiento, hoy).getYears();

            if (edadMascota < edad) {
                resultado.add(m);
            }
        }

        if (resultado.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content_Type", "application/json")
                .header("Cache-Control", "no-cache")
                .header("X-App-Version", "1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(resultado);
    }

    @PostMapping("/mascotasCrearResponseEntity")
    public ResponseEntity<Mascota> crearLibroResponseEntity(@RequestBody Mascota mas){
        listaMascotas.add(mas);
        System.out.println("Mascota creada");
        System.out.println("ID: " + mas.getId());
        System.out.println("Nombre: " + mas.getNombre());
        System.out.println("Especie: " + mas.getEspecie());
        System.out.println("Fecha Nacimiento: " + mas.getFechaNacimiento());
        System.out.println("Propietario: " + mas.getPropietario());
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("Content_Type","application/json")
                .header("Cache-Control","no-cache")
                .header("X-App-Version","1.0")
                .header("x-Response-Time", LocalDateTime.now().toString())
                .body(mas);
    }

}
