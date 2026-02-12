# Script to find and set up Java for Android development
Write-Host "Searching for Java installation..." -ForegroundColor Cyan

# Check common Java installation paths
$javaPaths = @(
    "$env:JAVA_HOME\bin\java.exe",
    "C:\Program Files\Java\*\bin\java.exe",
    "C:\Program Files (x86)\Java\*\bin\java.exe",
    "$env:ProgramFiles\Java\*\bin\java.exe",
    "$env:ProgramFiles(x86)\Java\*\bin\java.exe",
    "$env:LOCALAPPDATA\Programs\Android\Android Studio\jbr\bin\java.exe"
)

$foundJava = $null
foreach ($pattern in $javaPaths) {
    try {
        $found = Get-ChildItem -Path $pattern -ErrorAction SilentlyContinue | Select-Object -First 1
        if ($found) {
            $foundJava = $found.FullName
            Write-Host "✓ Java found at: $foundJava" -ForegroundColor Green
            
            # Test Java version
            $version = & "$foundJava" -version 2>&1 | Select-Object -First 1
            Write-Host "  Version: $version" -ForegroundColor Yellow
            break
        }
    } catch {
        # Continue searching
    }
}

if (-not $foundJava) {
    Write-Host "✗ Java not found in common locations" -ForegroundColor Red
    Write-Host ""
    Write-Host "Please do one of the following:" -ForegroundColor Yellow
    Write-Host "1. Install JDK 17+ from: https://adoptium.net/" -ForegroundColor White
    Write-Host "2. Add Java to your PATH environment variable" -ForegroundColor White
    Write-Host "3. Set JAVA_HOME environment variable to Java installation directory" -ForegroundColor White
    Write-Host ""
    Write-Host "After installing, run this script again to verify." -ForegroundColor Yellow
    exit 1
}

# Get Java home directory
$javaHome = Split-Path (Split-Path $foundJava -Parent) -Parent
Write-Host ""
Write-Host "Java Home: $javaHome" -ForegroundColor Cyan

# Check if JAVA_HOME is set
if ($env:JAVA_HOME) {
    Write-Host "JAVA_HOME is currently set to: $env:JAVA_HOME" -ForegroundColor Yellow
    if ($env:JAVA_HOME -ne $javaHome) {
        Write-Host "Warning: JAVA_HOME doesn't match found Java installation" -ForegroundColor Yellow
    }
} else {
    Write-Host "JAVA_HOME is not set" -ForegroundColor Yellow
}

# Set JAVA_HOME for current session
$env:JAVA_HOME = $javaHome
Write-Host ""
Write-Host "✓ JAVA_HOME set for current PowerShell session: $javaHome" -ForegroundColor Green
Write-Host ""
Write-Host "To make this permanent, add this to your System Environment Variables:" -ForegroundColor Yellow
Write-Host "  JAVA_HOME = $javaHome" -ForegroundColor White
Write-Host ""
Write-Host "Or add this to your PATH:" -ForegroundColor Yellow
Write-Host "  $javaHome\bin" -ForegroundColor White

# Test if java is accessible
$env:Path = "$javaHome\bin;$env:Path"
try {
    $testJava = & java -version 2>&1 | Select-Object -First 1
    Write-Host ""
    Write-Host "✓ Java is now accessible in PATH" -ForegroundColor Green
    Write-Host "  Test: $testJava" -ForegroundColor White
} catch {
    Write-Host "✗ Could not verify Java access" -ForegroundColor Red
}

Write-Host ""
Write-Host "You can now build the app with: .\gradlew.bat assembleDebug" -ForegroundColor Cyan

