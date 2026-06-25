package com.ipn.mx.miniinventario4bm2.core.entidades;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "Categoria")
public class Categoria implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //si se llaman igual se puede omitir el nombre
    @Column(name = "idCategoria", nullable = false)
    private Long idCategoria;

    @JsonProperty("nombre")
    @Size(min = 4, max = 50, message = "debe estar entre 4 y 50")
    @Column(length = 50, nullable = false)
    private String nombreCategoria;

    @JsonProperty("descripcion")
    @Column(length = 250, nullable = false)
    private String descripcionCategoria;
    @Column(name = "create_At", nullable = true)
    private LocalDate createAt;

    @JsonIgnore
    @OneToMany(mappedBy = "idCategoria", cascade = CascadeType.ALL)
    private Set<Producto> productos = new HashSet<>();
}
