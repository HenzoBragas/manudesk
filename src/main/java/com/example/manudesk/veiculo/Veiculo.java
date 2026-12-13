package com.example.manudesk.veiculo;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.text.DecimalFormat;

@Entity
@Table (name = "vehicles")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_vehicles;

    private String prefix;

    private String name;

    private Integer model_id;

    private Integer number_serie;

    private Integer numero_equipamento_sap;

    @Enumerated(EnumType.STRING)
    private StatusVeiculo status_vehicules;

    private BigDecimal current_hour;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT true")
    private Boolean active;
}
