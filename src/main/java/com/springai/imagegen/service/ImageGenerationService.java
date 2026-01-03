package com.springai.imagegen.service;

import com.springai.imagegen.model.ImageRequest;
import com.springai.imagegen.model.ImageResponse;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.stabilityai.StabilityAiImageModel;
import org.springframework.ai.stabilityai.api.StabilityAiImageOptions;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ImageGenerationService {

    private final StabilityAiImageModel stabilityAiImageModel;

    /**
     * Generate images based on the provided text prompt
     * 
     * @param request Image generation request containing prompt and options
     * @return ImageResponse containing URLs to generated images
     */
    public ImageResponse generateImage(ImageRequest request) {
        log.info("Generating image for prompt: {}", request.getPrompt());

        try {
            // Create Stability AI image options
            StabilityAiImageOptions options = StabilityAiImageOptions.builder()
                    // Explicitly set the engine/model to avoid "not found" errors
                    // SDXL 1.0 is the current standard for 1024x1024
                    .withModel("stable-diffusion-xl-1024-v1-0")
                    .withWidth(parseWidth(request.getSize()))
                    .withHeight(parseHeight(request.getSize()))
                    .withN(request.getN())
                    .build();

            // Create the image prompt
            ImagePrompt imagePrompt = new ImagePrompt(request.getPrompt(), options);

            // Call Stability AI API
            org.springframework.ai.image.ImageResponse response = stabilityAiImageModel.call(imagePrompt);

            // Extract image URLs (or Base64 data)
            List<String> imageUrls = response.getResults().stream()
                    .map(result -> {
                        String url = result.getOutput().getUrl();
                        // Stability AI often returns Base64 instead of a URL
                        if (url == null || url.isEmpty()) {
                            String b64 = result.getOutput().getB64Json();
                            if (b64 != null && !b64.isEmpty()) {
                                return "data:image/png;base64," + b64;
                            }
                        }
                        return url;
                    })
                    .collect(Collectors.toList());

            // Get revised prompt (DALL-E 3 may revise prompts)
            // Note: Revised prompt handling may vary by Spring AI version
            String revisedPrompt = request.getPrompt();
            try {
                if (!response.getResults().isEmpty() && response.getResult().getMetadata() != null) {
                    // Try to get revised prompt from metadata if available
                    Object metadata = response.getResult().getMetadata();
                    if (metadata.toString().contains("revisedPrompt")) {
                        revisedPrompt = metadata.toString();
                    }
                }
            } catch (Exception e) {
                log.debug("Could not retrieve revised prompt, using original: {}", e.getMessage());
            }

            log.info("Successfully generated {} image(s)", imageUrls.size());

            return ImageResponse.builder()
                    .imageUrls(imageUrls)
                    .originalPrompt(request.getPrompt())
                    .revisedPrompt(revisedPrompt)
                    .created(LocalDateTime.now())
                    .build();

        } catch (Exception e) {
            log.error("Error generating image: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to generate image: " + e.getMessage(), e);
        }
    }

    /**
     * Parse width from size string (e.g., "1024x1024" -> 1024)
     */
    private Integer parseWidth(String size) {
        if (size == null || !size.contains("x")) {
            return 1024; // default
        }
        return Integer.parseInt(size.split("x")[0]);
    }

    /**
     * Parse height from size string (e.g., "1024x1024" -> 1024)
     */
    private Integer parseHeight(String size) {
        if (size == null || !size.contains("x")) {
            return 1024; // default
        }
        return Integer.parseInt(size.split("x")[1]);
    }
}
