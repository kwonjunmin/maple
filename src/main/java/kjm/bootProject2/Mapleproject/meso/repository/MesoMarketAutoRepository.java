package kjm.bootProject2.Mapleproject.meso.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import kjm.bootProject2.Mapleproject.meso.entity.MesoMarketAuto;

public interface MesoMarketAutoRepository extends JpaRepository<MesoMarketAuto, Long> {

    List<MesoMarketAuto> findByServerNameOrderByRecordDateAsc(String serverName);
}