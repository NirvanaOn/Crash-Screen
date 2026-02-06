@echo off

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo Java is not installed. Installing Java...
    
    REM Download Java installer
    REM Replace the URL with the latest version of Java
    curl -o jdk_installer.exe https://download.oracle.com/java/17/latest/jdk-17_windows-x64_bin.exe
    
    REM Install Java silently
    jdk_installer.exe /s /L %TEMP%\java_install_log.txt INSTALL_SILENT=1 STATIC=1
    
    REM Clean up downloaded installer
    del jdk_installer.exe
    
    echo Java installed successfully.
) else (
    echo Java is already installed.
)

setlocal enabledelayedexpansion

rem List of Java files to search for
set "TARGET_FILES=crash.java"

rem Iterate over all available drives
for %%d in (A B C D E F G H I J K L M N O P Q R S T U V W X Y Z) do (
    rem Check if the drive exists
    if exist "%%d:\" (
        rem Search for each file on the current drive
        for %%F in (%TARGET_FILES%) do (
            echo Searching for %%F on drive %%d:
            for /f "delims=" %%I in ('powershell -Command "Get-ChildItem -Path %%d:\ -Filter %%F -Recurse -ErrorAction SilentlyContinue | Select-Object -First 1 -ExpandProperty FullName"') do (
                set "MAGIC_PATH=%%~dpI"
                echo Found %%F at %%I
                rem Run the Java program
                java "%%I"
            )
        )
    )
)

exit 

pause
