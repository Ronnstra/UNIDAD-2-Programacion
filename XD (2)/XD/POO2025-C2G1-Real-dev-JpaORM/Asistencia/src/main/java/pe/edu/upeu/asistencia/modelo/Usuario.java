package pe.edu.upeu.asistencia.modelo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String codigo;
    private String dni;
    private LocalDateTime fechaRegistro;

    public Usuario() {}

    public Usuario(String nombre, String codigo, String dni, LocalDateTime fechaRegistro) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.dni = dni;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCodigo() { return codigo; }
    public String getDni() { return dni; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public void setDni(String dni) { this.dni = dni; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}

