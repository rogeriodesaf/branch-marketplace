@echo off
echo Disparando batch...

curl -X POST http://localhost:8081/batch/processar-pedidos

echo.
echo Finalizado.
pause