package com.getcat.api.model;

import com.getcat.api.enums.ServiceType;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ref_services")
public class PetService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "service_id")
    private Integer serviceId;

    @Enumerated(EnumType.STRING)
    @Column(name = "service_type", length = 50, unique = true, nullable = false)
    private ServiceType serviceType;
}
