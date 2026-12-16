# Driver Pro 1.0
Prototipo Android de comparación manual de ofertas. Introduce pago, millas y minutos totales (incluida recogida) para Uber y Lyft. Filtra por mínimos configurables y prioriza ingreso bruto por hora, desempata por milla. No se conecta a Uber ni Lyft. No usar mientras conduces.

## Compilar en GitHub
Extrae el ZIP y conserva todas las rutas, incluida .github/workflows/build.yml. Sube el contenido a la raíz del repositorio. Si el navegador móvil no permite subir carpetas, crea cada archivo con Add file > Create new file, escribiendo su ruta completa y pegando su contenido. En Actions selecciona Compilar Driver Pro APK > Run workflow (si es necesario habilita Actions). Al terminar correctamente, descarga Driver-Pro-APK en Artifacts y extrae app-debug.apk. Es un APK de prueba firmado con clave debug. No se ha compilado ni probado todavía.
