# Creates one small API 34 emulator for dagger-new (low RAM).
# Run in PowerShell: .\setup-light-emulator.ps1

$ErrorActionPreference = "Stop"
$sdk = "$env:LOCALAPPDATA\Android\Sdk"
$sm = Join-Path $sdk "cmdline-tools\latest\bin\sdkmanager.bat"
$avd = Join-Path $sdk "cmdline-tools\latest\bin\avdmanager.bat"
$emu = Join-Path $sdk "emulator\emulator.exe"
$pkg = "system-images;android-34;google_apis;x86_64"
$avdName = "DaggerLight"

if (-not (Test-Path $sm)) {
    Write-Error "Android SDK not found. Open Android Studio once and install SDK Command-line Tools."
}

Write-Host "Removing old virtual devices..."
if (Test-Path $emu) {
    & $emu -list-avds | ForEach-Object {
        if ($_ -ne $avdName) {
            Write-Host "  delete AVD: $_"
        }
    }
}
Get-ChildItem "$env:USERPROFILE\.android\avd" -Filter "*.ini" -ErrorAction SilentlyContinue | ForEach-Object {
    $name = $_.BaseName
    if ($name -ne $avdName) {
        $dir = Join-Path "$env:USERPROFILE\.android\avd" "$name.avd"
        Remove-Item $_.FullName -Force -ErrorAction SilentlyContinue
        Remove-Item $dir -Recurse -Force -ErrorAction SilentlyContinue
        Write-Host "  removed $name"
    }
}

Write-Host "Removing heavy Play Store system images (saves ~5 GB)..."
"y" | & $sm --uninstall `
    "system-images;android-34;google_apis_playstore;x86_64" `
    "system-images;android-35;google_apis_playstore;x86_64" `
    "system-images;android-36;google_apis_playstore;x86_64" 2>$null

Write-Host "Installing lightweight image: $pkg"
"y" | & $sm $pkg

if (-not (Test-Path "$sdk\system-images\android-34\google_apis\x86_64\system.img")) {
    Write-Error "System image install failed. Use Android Studio: Settings > Languages & Frameworks > Android SDK > SDK Platforms > Android 14.0 (API 34) > Google APIs Intel x86_64 Atom System Image (not Play Store)."
}

& $avd delete avd -n $avdName 2>$null | Out-Null
Write-Host "Creating AVD: $avdName (Nexus 5, low RAM)..."
"no" | & $avd create avd -n $avdName -k $pkg -d "Nexus 5" --force

$config = Join-Path "$env:USERPROFILE\.android\avd" "$avdName.avd\config.ini"
if (Test-Path $config) {
    $lines = Get-Content $config | Where-Object {
        $_ -notmatch '^(hw\.ramSize|vm\.heapSize|disk\.dataPartition\.size|hw\.keyboard)='
    }
    $lines += @(
        "hw.ramSize=1536",
        "vm.heapSize=256",
        "disk.dataPartition.size=2048M",
        "hw.keyboard=yes"
    )
    Set-Content -Path $config -Value $lines -Encoding ASCII
}

Write-Host ""
Write-Host "Done. In Android Studio: Device Manager > DaggerLight > Run."
Write-Host "Tip: Cold Boot, Graphics = Automatic, and close other heavy apps."