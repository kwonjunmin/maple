package kjm.bootProject2.Mapleproject.meso.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import kjm.bootProject2.Mapleproject.meso.entity.MesoMarketManual;

public interface MesoMarketManualRepository extends JpaRepository<MesoMarketManual, Long> {

    List<MesoMarketManual> findByServerNameOrderByRecordDateAsc(String serverName);
}