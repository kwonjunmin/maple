package kjm.bootProject2.Mapleproject.StarforceHistoryDto;

import java.util.List;

import lombok.Data;

@Data
public class StarforceHistoryDto {
	
	 private int count;
	 private String nextCursor;
	 private List<StarforceRecord> starforceHistory;
	
}
