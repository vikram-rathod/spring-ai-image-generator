package com.springai.imagegen.controller;

import com.springai.imagegen.model.ImageRequest;
import com.springai.imagegen.model.ImageResponse;
import com.springai.imagegen.service.ImageGenerationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/images")
@RequiredArgsConstructor
@Slf4j
@CrossOrigin(origins = "*")
public class ImageGenerationController {

    private final ImageGenerationService imageGenerationService;

    /**
     * Generate an image based on a text prompt
     * 
     * POST /api/images/generate
     * 
     * @param request ImageRequest containing prompt and generation options
     * @return ImageResponse with URLs to generated images
     */
    @PostMapping("/generate")
    public ResponseEntity<?> generateImage(@RequestBody ImageRequest request) {
        log.info("Received image generation request for prompt: {}", request.getPrompt());

        // Validate request
        if (request.getPrompt() == null || request.getPrompt().trim().isEmpty()) {
            return ResponseEntity.badRequest().body(java.util.Map.of("error", "Prompt is required"));
        }

        try {
            ImageResponse response = imageGenerationService.generateImage(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error processing request: {}", e.getMessage(), e);

            String errorMessage = e.getMessage();
            HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;

            if (errorMessage != null) {
                if (errorMessage.contains("billing_hard_limit_reached") || errorMessage.contains("billing")) {
                    status = HttpStatus.BAD_REQUEST;
                    errorMessage = "OpenAI Billing Limit Reached. Your account is out of credits. Please check your OpenAI billing dashboard.";
                } else if (errorMessage.contains("401") || errorMessage.contains("Unauthorized")) {
                    status = HttpStatus.UNAUTHORIZED;
                    errorMessage = "Invalid API Key or Unauthorized. Please check your API key.";
                } else if (errorMessage.contains("429") || errorMessage.contains("insufficient_quota")) {
                    status = HttpStatus.TOO_MANY_REQUESTS;
                    errorMessage = "Quota exceeded (429). Check OpenAI dashboard.";
                } else if (errorMessage.contains("safety")) {
                    status = HttpStatus.BAD_REQUEST;
                    errorMessage = "Prompt caught by safety filters. Please try a different prompt.";
                }
            }

            return ResponseEntity.status(status)
                    .body(java.util.Map.of("error", errorMessage != null ? errorMessage : "Unknown error occurred"));
        }
    }

    /**
     * Health check endpoint
     * 
     * GET /api/images/health
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Image Generation Service is running");
    }
}
