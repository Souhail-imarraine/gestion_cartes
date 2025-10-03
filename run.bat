@echo off
echo Demarrage du systeme de gestion des cartes bancaires...
echo.

REM Verification de Java
java -version >nul 2>&1
if errorlevel 1 (
    echo ERREUR: Java n'est pas installe ou n'est pas dans le PATH
    echo Veuillez installer Java 17 ou superieur
    pause
    exit /b 1
)

REM Creation du repertoire bin s'il n'existe pas
if not exist "bin" mkdir bin

REM Compilation
echo Compilation en cours...
javac -cp "lib\*" -d bin src\Main.java src\com\bankcard\entity\*.java src\com\bankcard\dao\*.java src\com\bankcard\dao\impl\*.java src\com\bankcard\service\*.java src\com\bankcard\service\impl\*.java src\com\bankcard\ui\*.java src\com\bankcard\util\*.java src\com\bankcard\config\*.java

if errorlevel 1 (
    echo ERREUR: Echec de la compilation
    pause
    exit /b 1
)

echo Compilation terminee avec succes!
echo.

REM Execution
echo Lancement de l'application...
echo.
java -cp "bin;lib\*" Main

pause