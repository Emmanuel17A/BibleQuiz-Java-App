@echo off
echo.
echo BibleQuiz Project Folder Rename Script
echo =====================================
echo.
echo This script will help you complete the folder rename process.
echo.
echo MANUAL STEPS REQUIRED:
echo.
echo 1. Close IntelliJ IDEA completely
echo 2. Navigate to: C:\Users\Emmz\Documents\Personal Projects\drive-download-20250723T204815Z-1-001\
echo 3. Rename the "EasyQuiz" folder to "BibleQuiz"
echo 4. Open IntelliJ IDEA
echo 5. Open the newly renamed "BibleQuiz" folder as a project
echo 6. IntelliJ should automatically detect the new package structure
echo.
echo WHAT HAS BEEN UPDATED:
echo - All Java package names changed from com.example.easyquiz to com.example.biblequiz
echo - All FXML controller references updated
echo - pom.xml artifactId changed to BibleQuiz  
echo - module-info.java updated for new package name
echo - All resource files copied to new package location
echo.
echo The project is now ready to run as "BibleQuiz"!
echo.
pause
