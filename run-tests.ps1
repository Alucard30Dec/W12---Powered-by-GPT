$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $MyInvocation.MyCommand.Path
$toolsDir = Join-Path $projectRoot ".tools"
$junitVersion = "1.10.2"
$junitJar = Join-Path $toolsDir "junit-platform-console-standalone-$junitVersion.jar"
$junitUrl = "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/$junitVersion/junit-platform-console-standalone-$junitVersion.jar"
$outputDir = Join-Path $projectRoot "out"

if (-not (Test-Path $toolsDir)) {
    New-Item -ItemType Directory -Path $toolsDir | Out-Null
}

if (-not (Test-Path $junitJar)) {
    Write-Host "Downloading JUnit platform console standalone $junitVersion..."
    Invoke-WebRequest -Uri $junitUrl -OutFile $junitJar
}

if (Test-Path $outputDir) {
    Remove-Item -LiteralPath $outputDir -Recurse -Force
}
New-Item -ItemType Directory -Path $outputDir | Out-Null

Write-Host "Compiling Java source and tests..."
javac -encoding UTF-8 -cp $junitJar -d $outputDir `
    (Join-Path $projectRoot "TrafficLightController.java") `
    (Join-Path $projectRoot "TrafficLightControllerTest.java")

if ($LASTEXITCODE -ne 0) {
    throw "Compilation failed."
}

Write-Host "Running JUnit 5 tests..."
java -jar $junitJar --class-path $outputDir --select-class TrafficLightControllerTest

if ($LASTEXITCODE -ne 0) {
    throw "JUnit test execution failed."
}
