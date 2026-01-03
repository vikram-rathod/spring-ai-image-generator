# Spring AI Image Generator - Quick Test Script
# This script helps you quickly test the image generation API

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "  Spring AI Image Generator - Tester" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Configuration
$API_BASE_URL = "http://localhost:8080"
$HEALTH_ENDPOINT = "$API_BASE_URL/api/images/health"
$GENERATE_ENDPOINT = "$API_BASE_URL/api/images/generate"

# Step 1: Check if API is running
Write-Host "Step 1: Checking if API is running..." -ForegroundColor Yellow
try {
    $healthCheck = Invoke-RestMethod -Uri $HEALTH_ENDPOINT -ErrorAction Stop
    Write-Host "✓ API is running!" -ForegroundColor Green
    Write-Host "  Response: $healthCheck" -ForegroundColor Gray
    Write-Host ""
}
catch {
    Write-Host "✗ API is NOT running!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Please start your Spring Boot application first:" -ForegroundColor Yellow
    Write-Host "  1. Open the project in your IDE" -ForegroundColor Yellow
    Write-Host "  2. Run SpringAiImageGenApplication.java" -ForegroundColor Yellow
    Write-Host "  3. Wait for 'Started SpringAiImageGenApplication' message" -ForegroundColor Yellow
    Write-Host ""
    exit 1
}

# Step 2: Check API key
Write-Host "Step 2: Checking API key..." -ForegroundColor Yellow
if ($env:SPRING_AI_STABILITYAI_API_KEY) {
    $keyPreview = $env:SPRING_AI_STABILITYAI_API_KEY.Substring(0, [Math]::Min(15, $env:SPRING_AI_STABILITYAI_API_KEY.Length)) + "..."
    Write-Host "✓ Stability AI Key is set: $keyPreview" -ForegroundColor Green
    Write-Host ""
}
else {
    Write-Host "⚠ API key is NOT set!" -ForegroundColor Yellow
    Write-Host "  Note: The key might be set in application.properties" -ForegroundColor Gray
    Write-Host "  If tests fail, set it with:" -ForegroundColor Gray
    Write-Host '  $env:SPRING_AI_STABILITYAI_API_KEY="your-api-key-here"' -ForegroundColor Gray
    Write-Host ""
}

# Step 3: Test image generation
Write-Host "Step 3: Testing image generation (Stability AI)..." -ForegroundColor Yellow
Write-Host "  This may cost credits (but new accounts get free credits)" -ForegroundColor Gray
Write-Host ""

$continue = Read-Host "Continue with test? (Y/N)"
if ($continue -ne 'Y' -and $continue -ne 'y') {
    Write-Host "Test cancelled." -ForegroundColor Yellow
    exit 0
}

Write-Host ""
Write-Host "Generating test image (this may take 10-30 seconds)..." -ForegroundColor Cyan

# Create request body
$body = @{
    prompt  = "A beautiful sunset over mountains with a lake reflection, digital art"
    size    = "1024x1024"
    quality = "standard"
    style   = "vivid"
} | ConvertTo-Json

try {
    # Make the request
    $response = Invoke-RestMethod -Uri $GENERATE_ENDPOINT `
        -Method Post `
        -ContentType "application/json" `
        -Body $body `
        -ErrorAction Stop

    Write-Host ""
    Write-Host "✓ Image generated successfully!" -ForegroundColor Green
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host "  RESULTS" -ForegroundColor Cyan
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host ""
    
    Write-Host "Original Prompt:" -ForegroundColor Yellow
    Write-Host "  $($response.originalPrompt)" -ForegroundColor White
    Write-Host ""
    
    Write-Host "Revised Prompt:" -ForegroundColor Yellow
    Write-Host "  $($response.revisedPrompt)" -ForegroundColor White
    Write-Host ""
    
    Write-Host "Image URL:" -ForegroundColor Yellow
    Write-Host "  $($response.imageUrls[0])" -ForegroundColor White
    Write-Host ""
    
    Write-Host "Created At:" -ForegroundColor Yellow
    Write-Host "  $($response.created)" -ForegroundColor White
    Write-Host ""
    
    # Ask to open in browser
    $openBrowser = Read-Host "Open image in browser? (Y/N)"
    if ($openBrowser -eq 'Y' -or $openBrowser -eq 'y') {
        Start-Process $response.imageUrls[0]
        Write-Host "✓ Image opened in browser" -ForegroundColor Green
    }
    
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Cyan
    Write-Host "  TEST COMPLETED SUCCESSFULLY! ✓" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Cyan
    
}
catch {
    Write-Host ""
    Write-Host "✗ Failed to generate image!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Error Details:" -ForegroundColor Yellow
    Write-Host $_.Exception.Message -ForegroundColor Red
    Write-Host ""
    
    if ($_.Exception.Message -like "*401*" -or $_.Exception.Message -like "*Unauthorized*") {
        Write-Host "This looks like an API key issue. Please:" -ForegroundColor Yellow
        Write-Host "  1. Make sure your OpenAI API key is valid" -ForegroundColor Yellow
        Write-Host "  2. Check that it has access to DALL-E" -ForegroundColor Yellow
        Write-Host "  3. Regenerate if it was exposed" -ForegroundColor Yellow
    }
    
    Write-Host ""
    exit 1
}

Write-Host ""
Write-Host "Additional Test Options:" -ForegroundColor Cyan
Write-Host "  - Run test-interface.html for a visual web interface" -ForegroundColor Gray
Write-Host "  - See TESTING_GUIDE.md for more examples" -ForegroundColor Gray
Write-Host ""
