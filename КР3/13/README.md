# Запуск из каталога проекта (JDK 17, PowerShell)

    $files = (Get-ChildItem src/main/java -Recurse -Filter *.java).FullName
    javac -encoding UTF-8 -d out $files
    java -cp out ru.edu.pr10.Main data/sample.csv
    java -cp out ru.edu.pr10.SelfCheck

CSV с заголовком, разделитель — точка с запятой. Путь можно заменить своим.
