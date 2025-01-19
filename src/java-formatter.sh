

find . -name "*.java" | xargs ./astyle.exe --squeeze-ws --squeeze-lines=1 --max-code-length=120 --suffix=none --style=java