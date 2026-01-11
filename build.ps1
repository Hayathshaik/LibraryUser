#!/usr/bin/env pwsh

$mavenPath = "C:\Users\Zeelan\.maven\maven-3.9.12\bin\mvn.cmd"
$projectPath = "C:\Users\Zeelan\Library"

Write-Host "Building Spring Boot Application..." -ForegroundColor Green
Write-Host "Project Path: $projectPath" -ForegroundColor Cyan

Set-Location $projectPath

& $mavenPath clean package -DskipTests -q

if ($LASTEXITCODE -eq 0) {
    Write-Host "Build successful!" -ForegroundColor Green
    Write-Host "JAR file location: $projectPath\target\auth-app-1.0.0.jar" -ForegroundColor Cyan
} else {
    Write-Host "Build failed with exit code: $LASTEXITCODE" -ForegroundColor Red
}

