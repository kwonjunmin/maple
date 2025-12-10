package kjm.bootProject2.Mapleproject.meso.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import kjm.bootProject2.Mapleproject.meso.Service.MesoCrawlerService;
import kjm.bootProject2.Mapleproject.meso.Service.MesoService;
import kjm.bootProject2.Mapleproject.meso.entity.MesoMarketManual;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MesoController {
	
	@Autowired
	private MesoCrawlerService mesoCrawlerService;
	
	@Autowired
    private MesoService mesoService;

    @GetMapping("/meso")
    public String mesoChart(
            @RequestParam(name = "server", defaultValue = "스카니아") String server,
            Model model) {

        model.addAttribute("serverName", server);
        model.addAttribute("autoList", mesoService.getAutoData(server));
        model.addAttribute("manualList", mesoService.getManualData(server));

        return "meso/meso_chart";
    }

    @PostMapping("/meso/add")
    public String addManual(MesoMarketManual manual){
        mesoService.addManualData(manual);
        return "redirect:/meso?server=" + manual.getServerName();
    }
    
}
