# 🚀 GUÍA DE EJECUCIÓN - Sistema de Tienda Profesional

## ✅ Estado Actual
La aplicación está completamente funcional con todas las mejoras visuales implementadas.

---

## 📋 Requisitos Previos

### 1. **Java Development Kit (JDK)**
- ✅ Verifica que tengas Java instalado:
```powershell
java -version
```
- Requiere: Java 11 o superior

### 2. **Librerías Requeridas**
La aplicación necesita las siguientes librerías en la carpeta `lib`:
- `sqlite-jdbc-3.44.0.0.jar` (SQLite)
- `slf4j-api-1.7.36.jar` (Logging API)
- `slf4j-nop-1.7.36.jar` (Logging NOP)

---

## 🔧 Instalación Rápida

### Opción 1: Automática (Recomendado)

**Paso 1: Abrir PowerShell**
```
Navega a: C:\Users\ricoy\Documentos\JAVA2
Click derecho → Abrir PowerShell aquí
```

**Paso 2: Descargar librerías**
```powershell
.\descargar_librerias.ps1
```

**Paso 3: Ejecutar la aplicación**
```powershell
.\ejecutar.ps1
```

---

### Opción 2: Manual

**Paso 1: Descargar manualmente**
1. Visita: https://github.com/xerial/sqlite-jdbc/releases
   - Descarga: `sqlite-jdbc-3.44.0.0.jar`
2. Visita: https://repo1.maven.org/maven2/org/slf4j/
   - Descarga: `slf4j-api-1.7.36.jar`
   - Descarga: `slf4j-nop-1.7.36.jar`

**Paso 2: Copiar a la carpeta lib**
```
C:\Users\ricoy\Documentos\JAVA2\lib\
```

**Paso 3: Compilar**
```powershell
cd "c:\Users\ricoy\Documentos\JAVA2"
javac -d bin -cp "lib\sqlite-jdbc-3.44.0.0.jar;lib\slf4j-api-1.7.36.jar;lib\slf4j-nop-1.7.36.jar" ^
  src\com\tienda\database\*.java ^
  src\com\tienda\models\*.java ^
  src\com\tienda\services\*.java ^
  src\com\tienda\ui\*.java ^
  src\com\tienda\main\*.java
```

**Paso 4: Ejecutar**
```powershell
java -cp "bin;lib\sqlite-jdbc-3.44.0.0.jar;lib\slf4j-api-1.7.36.jar;lib\slf4j-nop-1.7.36.jar" `
  com.tienda.ui.VentanaPrincipal
```

---

## 🎨 Características Implementadas

### ✨ Diseño Profesional
- 🎨 Paleta de colores coherente
- 📱 Header con gradiente azul
- 🔵 Esquinas redondeadas en componentes
- 📊 Tabla mejorada con colores

### 🔍 Funcionalidad Interactiva
- ⌨️ Búsqueda en tiempo real (mientras escribes)
- 🎯 Filtro por nombre y categoría
- 🖱️ Efectos hover en botones
- 🔄 Actualización instantánea

### 🎯 Mejoras de UX
- ✅ Mensajes con emojis descriptivos
- 📋 Botones con iconos
- 🌈 Colores significativos (verde=agregar, rojo=eliminar)
- 💾 Base de datos integrada (SQLite)

---

## 📊 Estructura de Carpetas

```
JAVA2/
├── src/                          # Código fuente
│   ├── com/tienda/
│   │   ├── main/               # Clase principal
│   │   ├── ui/                 # Interfaz gráfica
│   │   ├── services/           # Lógica de negocios
│   │   ├── models/             # Modelos de datos
│   │   └── database/           # Conexión a BD
│
├── lib/                          # Librerías externas
│   ├── sqlite-jdbc-3.44.0.0.jar
│   ├── slf4j-api-1.7.36.jar
│   └── slf4j-nop-1.7.36.jar
│
├── bin/                          # Archivos compilados (.class)
│
├── ejecutar.ps1                  # Script para ejecutar (PowerShell)
├── descargar_librerias.ps1       # Script para descargar dependencias
├── run.bat                       # Script para ejecutar (Batch)
│
└── *.md                          # Documentación
```

---

## 🔴 Solución de Problemas

### ❌ Error: "No suitable driver found"
**Causa:** El archivo JAR de SQLite no está en el classpath
**Solución:** 
```powershell
.\descargar_librerias.ps1
```

### ❌ Error: "ClassNotFoundException: org.slf4j.LoggerFactory"
**Causa:** Las librerías SLF4J no fueron descargadas
**Solución:** Ejecuta el script de descarga

### ❌ Error de compilación
**Causa:** Java no está instalado o no está en PATH
**Solución:**
```powershell
java -version
javac -version
```

### ❌ Ventana no se abre
**Causa:** Puede haber un problema de permisos o display
**Solución:** Ejecuta PowerShell como administrador

---

## 💡 Tips de Uso

### Búsqueda en Tiempo Real
- Escribe en el campo "🔍 Buscar"
- La tabla se actualiza automáticamente
- Sin necesidad de presionar Enter

### Operaciones CRUD
1. **Agregar (➕ Azul)**
   - Completa los campos del formulario
   - Presiona "➕ Agregar"

2. **Actualizar (✏️ Verde)**
   - Selecciona un artículo
   - Modifica los datos
   - Presiona "✏️ Actualizar"

3. **Eliminar (🗑️ Rojo)**
   - Selecciona un artículo
   - Presiona "🗑️ Eliminar"

4. **Limpiar (🔄 Púrpura)**
   - Presiona "🔄 Limpiar" para resetear campos

---

## 🎨 Paleta de Colores

| Color | Código | Significado |
|-------|--------|-----------|
| Azul | #3498db | Acciones principales, agregar |
| Verde | #2ecc71 | Éxito, actualizar |
| Rojo | #e74c3c | Peligro, eliminar |
| Púrpura | #9b59b6 | Información, limpiar |
| Naranja | #e67e22 | Advertencia |
| Gris claro | #f5f5f5 | Fondos |

---

## 📞 Información Técnica

**Tecnologías:**
- Java 11+ (Swing GUI)
- SQLite 3 (Base de datos)
- SLF4J (Logging)
- MVC Architecture

**Módulos:**
- `DatabaseConnection` - Conexión a BD
- `ArticuloService` - Gestión de inventario
- `VentaService` - Registro de ventas
- `DesechoService` - Gestión de desechos
- `PanelInventario` - UI de inventario
- `UIHelper` - Utilidades de diseño

---

## 🚀 Próximas Mejoras

- [ ] Modo oscuro (dark mode)
- [ ] Gráficos en reportes
- [ ] Exportación a PDF
- [ ] Importación desde Excel
- [ ] Notificaciones emergentes

---

## 📝 Versión
**v1.1** - Mejoras Visuales Implementadas
- Diseño profesional
- Búsqueda en tiempo real
- Paleta de colores coherente
- Efectos interactivos

---

**¡La aplicación está lista para usar!** 🎉
