package kjm.bootProject2.Mapleproject.meso.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import kjm.bootProject2.Mapleproject.meso.entity.MesoMarketAuto;
import kjm.bootProject2.Mapleproject.meso.entity.MesoMarketManual;
import kjm.bootProject2.Mapleproject.meso.repository.MesoMarketAutoRepository;
import kjm.bootProject2.Mapleproject.meso.repository.MesoMarketManualRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MesoService {

    private final MesoMarketAutoRepository autoRepo;
    private final MesoMarketManualRepository manualRepo;

    public List<MesoMarketAuto> getAutoData(String server) {
    	 System.out.println("🔍 요청된 서버명(auto): [" + server + "]");
        return autoRepo.findByServerNameOrderByRecordDateAsc(server);
    }

    public List<MesoMarketManual> getManualData(String server) {
    	   System.out.println("🔍 요청된 서버명(manual): [" + server + "]");
        return manualRepo.findByServerNameOrderByRecordDateAsc(server);
    }

    public void addManualData(MesoMarketManual manual) {
        manualRepo.save(manual);
    }
    
    
}