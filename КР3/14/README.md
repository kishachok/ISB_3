# Запуск из каталога проекта (JDK 17, PowerShell)

    $files = (Get-ChildItem src/main/java -Recurse -Filter *.java).FullName
    javac -encoding UTF-8 -d out $files
    java -cp out ru.edu.pr11.Main data/sample.csv
    java -cp out ru.edu.pr11.SelfCheck

CSV с заголовком, разделитель — точка с запятой. Путь можно заменить своим.
Для JUnit 5 выполните mvn test.