package kjm.bootProject2.Mapleproject.meso.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "MESO_MARKET_AUTO")
public class MesoMarketAuto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String recordDate; // yyyy-MM-dd

    @Column(nullable = false)
    private String serverName;

    @Column(nullable = false)
    private Long mesoPrice;
}