package kjm.bootProject2.Mapleproject.beautyDto;

import lombok.Data;

@Data
public class BeautyDto {
	
	 private String date;
	    private String character_gender;
	    private String character_class;

	    private HairDto character_hair;
	    private FaceDto character_face;
	    private SkinDto character_skin;

	    private HairDto additional_character_hair;
	    private FaceDto additional_character_face;
	    private SkinDto additional_character_skin;
}
