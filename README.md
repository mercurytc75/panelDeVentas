# Sistema de Tienda - Aplicación de Escritorio en Java

Una aplicación completa de escritorio para gestionar una tienda con base de datos SQLite.

## Características

✓ **Gestión de Inventario**: Agregar, actualizar, eliminar y visualizar artículos
✓ **Sistema de Ventas**: Registrar ventas con actualización automática de inventario
✓ **Control de Desechos**: Registrar artículos dañados, vencidos o descartados
✓ **Reportes Completos**: 
  - Inventario actual con valor total
  - Resumen de ventas
  - Artículos por categoría
  - Stock bajo (alertas)
✓ **Exportación a CSV**: Guardar reportes en archivos CSV

## Requisitos

- Java 11 o superior
- SQLite JDBC (incluido automáticamente en la compilación)

## Estructura del Proyecto

```
JAVA2/
├── src/
│   └── com/tienda/
│       ├── main/
│       ├── database/
│       │   └── DatabaseConnection.java
│       ├── models/
│       │   ├── Articulo.java
│       │   └── Venta.java
│       ├── services/
│       │   ├── ArticuloService.java
│       │   ├── VentaService.java
│       │   └── DesechoService.java
│       └── ui/
│           ├── VentanaPrincipal.java
│           ├── PanelInventario.java
│           ├── PanelVentas.java
│           ├── PanelDesechos.java
│           └── PanelReportes.java
└── lib/
    └── sqlite-jdbc-*.jar
```

## Compilación

### Opción 1: Compilar manualmente

```bash
cd c:\Users\ricoy\Documentos\JAVA2
javac -d bin -cp lib/* src/com/tienda/**/*.java
```

### Opción 2: Usar el script de compilación (Windows)

```bash
compile.bat
```

## Ejecución

### Opción 1: Ejecutar directamente

```bash
java -cp bin;lib/* com.tienda.ui.VentanaPrincipal
```

### Opción 2: Usar el script de ejecución (Windows)

```bash
run.bat
```

## Descargar SQLite JDBC

Si necesitas descargar SQLite JDBC:

1. Descarga desde: https://github.com/xerial/sqlite-jdbc/releases
2. Extrae el archivo JAR a la carpeta `lib/`

O ejecuta este comando PowerShell:

```powershell
Invoke-WebRequest -Uri "https://github.com/xerial/sqlite-jdbc/releases/download/3.44.0.0/sqlite-jdbc-3.44.0.0.jar" -OutFile "lib\sqlite-jdbc-3.44.0.0.jar"
```

## Uso de la Aplicación

### Inventario
1. Completa los campos (Nombre, Descripción, Precios, Cantidad, Categoría)
2. Haz clic en "Agregar" para añadir un nuevo artículo
3. Selecciona un artículo para modificarlo o eliminarlo

### Ventas
1. Selecciona un artículo del combo
2. Ingresa la cantidad a vender
3. El precio se carga automáticamente
4. Haz clic en "Realizar Venta"
5. El inventario se actualiza automáticamente

### Desechos
1. Selecciona un artículo
2. Ingresa la cantidad a descartar
3. Especifica la razón (dañado, vencido, etc.)
4. Haz clic en "Registrar Desecho"
5. El inventario se actualiza automáticamente

### Reportes
- **Inventario Actual**: Ver todos los artículos y su valor total
- **Resumen de Ventas**: Total de ventas de los últimos 30 días
- **Artículos por Categoría**: Agrupación por categoría
- **Stock Bajo**: Artículos con cantidad < 10
- **Exportar a CSV**: Guardar el reporte actual en un archivo

## Base de Datos

La aplicación crea automáticamente la base de datos `tienda.db` con las siguientes tablas:

- **articulos**: Información de productos
- **ventas**: Historial de ventas realizadas
- **desechos**: Registro de artículos descartados

## Notas

- La base de datos se crea automáticamente al iniciar la aplicación
- Todos los precios se muestran con 2 decimales
- Los desechos y ventas se registran con marca de tiempo automática
- El inventario se actualiza en tiempo real

## Solución de Problemas

**Error: "Cannot find symbol: class...Java"**
- Asegúrate de que todos los archivos están en `src/com/tienda/`
- Verifica la ruta de compilación

**Error: "SQLite JDBC driver not found"**
- Descarga sqlite-jdbc y colócalo en la carpeta `lib/`
- Asegúrate de que la carpeta `lib/` esté en el classpath durante la compilación

**La base de datos no se crea**
- Verifica que tengas permisos de escritura en la carpeta JAVA2
- Intenta crear la carpeta manualmente si es necesario

## Autor

Sistema de Tienda v1.0 - 2025
