package com.springai.imagegen.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImageResponse {
    
    /**
     * List of URLs to generated images
     */
    private List<String> imageUrls;
    
    /**
     * The revised prompt that was actually used by OpenAI
     * (DALL-E 3 may revise prompts for safety and clarity)
     */
    private String revisedPrompt;
    
    /**
     * Timestamp when the image was created
     */
    private LocalDateTime created;
    
    /**
     * Original prompt submitted by the user
     */
    private String originalPrompt;
}
