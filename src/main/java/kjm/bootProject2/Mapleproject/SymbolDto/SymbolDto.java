package kjm.bootProject2.Mapleproject.SymbolDto;

import java.util.List;

import lombok.Data;

@Data
public class SymbolDto {
	
	   private String date;
	    private String character_class;
	    private List<SymbolDto2> symbol;
	
	
}
