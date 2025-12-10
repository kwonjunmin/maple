package kjm.bootProject2.Mapleproject.meso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "MESO_MARKET_MANUAL")
public class MesoMarketManual {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String recordDate;

    @Column(nullable = false)
    private String serverName;

    @Column(nullable = false)
    private Long mesoPrice;
}