package kjm.bootProject2.Mapleproject.StarforceHistoryDto;

import java.util.List;

import lombok.Data;

@Data
public class StarforceRecord {
	
	  private String id;
      private String itemUpgradeResult;
      private int beforeStarforceCount;
      private int afterStarforceCount;
      private String starcatchResult;
      private String superiorItemFlag;
      private String destroyDefence;
      private String chanceTime;
      private String eventFieldFlag;
      private String upgradeItem;
      private String protectShield;
      private String bonusStatUpgrade;
      private String characterName;
      private String worldName;
      private String targetItem;
      private String dateCreate;
      private List<StarforceEvent> starforceEventList;
	
}
