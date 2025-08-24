Instrucciones:

Desde la carpeta /src, ejecutar:

javac -cp "../lib/h2-2.3.232.jar" -d ../out $(Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })


Después, ejecutar: 

java -cp "../out;../lib/h2-2.3.232.jar" universidad.Main

Debería salir la ejecución en H2 y su actualización de estado.
