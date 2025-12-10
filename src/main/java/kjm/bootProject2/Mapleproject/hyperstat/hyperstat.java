package kjm.bootProject2.Mapleproject.hyperstat;

import java.util.List;

import lombok.Data;

@Data
public class hyperstat {
	
	   private String date;
	    private String character_class;
	    private String use_preset_no;
	    private Integer use_available_hyper_stat;

	    private List<FinalhyperstatDto> hyper_stat_preset_1;
	    private Integer hyper_stat_preset_1_remain_point;

	    private List<FinalhyperstatDto> hyper_stat_preset_2;
	    private Integer hyper_stat_preset_2_remain_point;

	    private List<FinalhyperstatDto> hyper_stat_preset_3;
	    private Integer hyper_stat_preset_3_remain_point;
	
}
