@echo off
REM FoodApp - Java JDK Installation Check and Setup

echo.
echo ===================================================
echo  FoodApp - Java Environment Check
echo ===================================================
echo.

REM Check Java version
java -version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Java is not installed or not in PATH
    echo Please install JDK 17 or higher from: https://adoptium.net/
    pause
    exit /b 1
)

REM Check if javac is available (indicates JDK, not just JRE)
javac -version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Java compiler (javac) not found - You have JRE, not JDK
    echo Please install JDK 17 or higher from: https://adoptium.net/
    echo.
    echo Current Java version:
    java -version
    echo.
    pause
    exit /b 1
)

echo [OK] Java JDK found
echo.
java -version
echo.

REM Check JAVA_HOME
if "%JAVA_HOME%"=="" (
    echo [WARNING] JAVA_HOME environment variable is not set
    echo This might cause issues with some build tools
    echo Consider setting JAVA_HOME in Environment Variables
    echo.
)

echo ===================================================
echo  Building FoodApp...
echo ===================================================
echo.

REM Clean and build
call gradlew clean build

if errorlevel 0 (
    echo.
    echo ===================================================
    echo  Build successful!
    echo ===================================================
    echo.
    pause
) else (
    echo.
    echo ===================================================
    echo  Build failed - See errors above
    echo ===================================================
    echo.
    pause
    exit /b 1
)

