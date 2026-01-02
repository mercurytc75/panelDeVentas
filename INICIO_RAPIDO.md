# INICIO RÁPIDO - Sistema de Tienda

## Paso 1: Descargar SQLite JDBC (Requerido)

Ejecuta este archivo:
```
descargar_sqlite.bat
```

O descarga manualmente desde:
https://github.com/xerial/sqlite-jdbc/releases

Y coloca el archivo JAR en la carpeta `lib/`

## Paso 2: Compilar la Aplicación

Ejecuta:
```
compile.bat
```

La aplicación se compilará y se guardará en la carpeta `bin/`

## Paso 3: Ejecutar la Aplicación

Ejecuta:
```
run.bat
```

¡La aplicación debería abrirse en una ventana!

---

## Alternativa: Compilar y ejecutar por línea de comandos

Si prefieres usar PowerShell o CMD directamente:

### Compilar:
```powershell
cd "C:\Users\ricoy\Documentos\JAVA2"
javac -d bin -cp "lib\sqlite-jdbc-3.44.0.0.jar" src\com\tienda\main\*.java src\com\tienda\database\*.java src\com\tienda\models\*.java src\com\tienda\services\*.java src\com\tienda\ui\*.java
```

### Ejecutar:
```powershell
java -cp "bin;lib\sqlite-jdbc-3.44.0.0.jar" com.tienda.ui.VentanaPrincipal
```

---

## Funcionalidades Principales

### 📦 Inventario
- Agregar nuevos artículos
- Actualizar información de artículos
- Eliminar artículos
- Ver todas las existencias

### 💰 Ventas
- Registrar ventas de artículos
- Actualización automática de inventario
- Historial de todas las ventas
- Total de ventas acumulado

### 🗑️ Desechos
- Registrar artículos dañados o vencidos
- Especificar razones de descarte
- Historial de desechos
- Actualización automática de inventario

### 📊 Reportes
- Inventario actual con valor total
- Resumen de ventas
- Artículos por categoría
- Alertas de stock bajo
- Exportación a CSV

---

## Solución de Problemas

### Error: "sqlite-jdbc not found"
→ Ejecuta `descargar_sqlite.bat`

### Error: "Cannot find symbol"
→ Verifica que todos los archivos estén en `src/com/tienda/`

### La aplicación no se abre
→ Asegúrate de que Java está instalado:
```powershell
java -version
```

---

¡Disfruta usando el Sistema de Tienda! 🎉
