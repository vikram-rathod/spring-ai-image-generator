package com.springai.imagegen.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ImageRequest {
    
    /**
     * Text description of the desired image
     */
    private String prompt;
    
    /**
     * The size of the generated images. Must be one of: 256x256, 512x512, or 1024x1024 for DALL-E 2
     * For DALL-E 3: 1024x1024, 1792x1024, or 1024x1792
     */
    private String size = "1024x1024";
    
    /**
     * The quality of the image that will be generated. 
     * Options: "standard" or "hd" (DALL-E 3 only)
     */
    private String quality = "standard";
    
    /**
     * Number of images to generate (1-10)
     * Note: DALL-E 3 only supports n=1
     */
    private Integer n = 1;
    
    /**
     * The style of the generated images (DALL-E 3 only)
     * Options: "vivid" or "natural"
     */
    private String style = "vivid";
}
