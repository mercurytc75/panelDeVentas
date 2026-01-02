# 📑 ÍNDICE DEL PROYECTO - Sistema de Tienda

Bienvenido al **Sistema de Tienda**, una aplicación profesional de escritorio para gestionar todas las operaciones de tu tienda.

---

## 🚀 COMIENZA AQUÍ

### Para empezar rápidamente:
1. Lee: [INICIO_RAPIDO.md](INICIO_RAPIDO.md) - 5 minutos
2. Ejecuta: `descargar_sqlite.bat`
3. Ejecuta: `compile.bat`
4. Ejecuta: `run.bat`

### Para entender cómo usar:
- Lee: [GUIA_DE_USO.md](GUIA_DE_USO.md) - Tutorial paso a paso

---

## 📚 DOCUMENTACIÓN COMPLETA

| Documento | Contenido | Tiempo |
|-----------|----------|--------|
| [README.md](README.md) | Documentación técnica completa | 10 min |
| [GUIA_DE_USO.md](GUIA_DE_USO.md) | Cómo usar cada función | 15 min |
| [INICIO_RAPIDO.md](INICIO_RAPIDO.md) | Pasos para ejecutar | 5 min |
| [CARACTERISTICAS.md](CARACTERISTICAS.md) | Detalles técnicos | 20 min |
| [PROYECTO_COMPLETADO.md](PROYECTO_COMPLETADO.md) | Resumen del proyecto | 10 min |
| [VERIFICACION.md](VERIFICACION.md) | Lista de verificación | 5 min |

---

## 🗂️ ESTRUCTURA DEL PROYECTO

### 📁 Carpetas
- **bin/** - Archivos compilados (se crean al compilar)
- **lib/** - Librerías (coloca sqlite-jdbc aquí)
- **src/** - Código fuente de la aplicación

### 📄 Documentación
- README.md - Documentación principal
- GUIA_DE_USO.md - Tutorial completo
- CARACTERISTICAS.md - Detalles técnicos
- INICIO_RAPIDO.md - Guía rápida
- PROYECTO_COMPLETADO.md - Resumen
- VERIFICACION.md - Lista de verificación
- **INDICE.md** - Este archivo

### 🛠️ Scripts
- **compile.bat** - Compilar en Windows CMD
- **compile.ps1** - Compilar en PowerShell
- **run.bat** - Ejecutar en Windows CMD
- **run.ps1** - Ejecutar en PowerShell
- **descargar_sqlite.bat** - Descargar SQLite JDBC

### ⚙️ Configuración
- **config.properties** - Parámetros configurables
- **.gitignore** - Archivos ignorados

---

## 💻 CÓDIGO FUENTE

### main/
- **Main.java** - Punto de entrada de la aplicación

### database/
- **DatabaseConnection.java** - Gestión de conexión SQLite

### models/
- **Articulo.java** - Modelo de artículos
- **Venta.java** - Modelo de ventas

### services/
- **ArticuloService.java** - Operaciones de artículos
- **VentaService.java** - Operaciones de ventas
- **DesechoService.java** - Operaciones de desechos

### ui/
- **VentanaPrincipal.java** - Ventana principal con pestañas
- **PanelInventario.java** - Panel de gestión de inventario
- **PanelVentas.java** - Panel de registro de ventas
- **PanelDesechos.java** - Panel de registro de desechos
- **PanelReportes.java** - Panel de reportes y análisis

---

## ✨ CARACTERÍSTICAS PRINCIPALES

### 1️⃣ Inventario
- Agregar, actualizar y eliminar artículos
- Tabla completa de existencias
- Información: nombre, descripción, precios, cantidad, categoría

### 2️⃣ Ventas
- Registrar ventas de artículos
- Actualización automática de inventario
- Historial completo con fecha/hora
- Total acumulado

### 3️⃣ Desechos
- Registrar artículos dañados/vencidos
- Especificar razón del descarte
- Actualización automática de inventario
- Historial con seguimiento

### 4️⃣ Reportes
- Inventario actual con valor total
- Resumen de ventas
- Artículos por categoría
- Stock bajo (alertas)
- Exportación a CSV

---

## 🎯 CASO DE USO

**Ejemplo:** Tienda de Electrónica

```
1. INVENTARIO: Agregas "Monitor 24 pulgadas"
   - Precio compra: $100
   - Precio venta: $150
   - Cantidad: 10 unidades

2. VENTAS: Vendes 3 monitores
   - Stock actualiza: 10 → 7
   - Total: $450
   - Registrado automáticamente

3. DESECHOS: Se daña 1 monitor
   - Stock actualiza: 7 → 6
   - Razón: "Pantalla rota"
   - Registrado automáticamente

4. REPORTES: Consultas resultados
   - Inventario: 6 monitores = $600 valor
   - Total vendido: $450
   - Desechos: 1 unidad
```

---

## 🔧 PASOS INICIALES

### Paso 1: Descargar SQLite JDBC
```bash
Ejecuta: descargar_sqlite.bat
```

### Paso 2: Compilar
```bash
Ejecuta: compile.bat
```

### Paso 3: Ejecutar
```bash
Ejecuta: run.bat
```

---

## 📋 REQUISITOS

- ✅ Java 11 o superior
- ✅ Windows, Linux o Mac
- ✅ 256 MB RAM mínimo
- ✅ 50 MB de espacio en disco

---

## 🆘 AYUDA RÁPIDA

### "¿Cómo agrego un artículo?"
→ Ver: [GUIA_DE_USO.md - Pestaña INVENTARIO](GUIA_DE_USO.md#-pestaña-1-inventario)

### "¿Cómo registro una venta?"
→ Ver: [GUIA_DE_USO.md - Pestaña VENTAS](GUIA_DE_USO.md#-pestaña-2-ventas)

### "¿Cómo veo mis reportes?"
→ Ver: [GUIA_DE_USO.md - Pestaña REPORTES](GUIA_DE_USO.md#-pestaña-4-reportes)

### "¿Cómo exporto a CSV?"
→ Ver: [GUIA_DE_USO.md - Exportar reporte](GUIA_DE_USO.md#exportar-reporte-a-csv)

### "Me da error de compilación"
→ Ver: [README.md - Solución de Problemas](README.md#solución-de-problemas)

---

## 📊 NAVEGACIÓN

```
┌─────────────────────────────────────────┐
│         SISTEMA DE TIENDA               │
├─────────────────────────────────────────┤
│ Inventario │ Ventas │ Desechos │ Reportes │
├─────────────────────────────────────────┤
│ (Pestaña activa con contenido)          │
├─────────────────────────────────────────┤
│ [Botón 1] [Botón 2] [Botón 3]          │
└─────────────────────────────────────────┘
```

---

## 🎓 FLUJO TÍPICO DE USO

```
INICIO
  ↓
CARGAR INVENTARIO (agregar artículos)
  ↓
REALIZAR VENTAS (cuando se venden productos)
  ↓
REGISTRAR DESECHOS (artículos dañados)
  ↓
CONSULTAR REPORTES (análisis y totales)
  ↓
EXPORTAR A CSV (respaldo y análisis externo)
```

---

## 💾 ARCHIVOS IMPORTANTES

| Archivo | Ubicación | Importancia |
|---------|-----------|-------------|
| tienda.db | Raíz | 🔴 CRÍTICO - Base de datos |
| sqlite-jdbc*.jar | lib/ | 🔴 CRÍTICO - Librería |
| *.class | bin/ | 🟡 Importante - Compilados |
| config.properties | Raíz | 🟢 Opcional - Configuración |

---

## 📞 CONTACTO Y SOPORTE

### Problemas comunes:
1. "No se abre" → Verifica que Java esté instalado
2. "Error de compilación" → Descarga SQLite JDBC
3. "No se guarda" → Los datos se guardan en tienda.db

### Verificar instalación de Java:
```
Abre CMD y escribe: java -version
```

---

## 🎉 ¿LISTO PARA COMENZAR?

### Opción Rápida (5 minutos):
1. Abre [INICIO_RAPIDO.md](INICIO_RAPIDO.md)
2. Sigue los 3 pasos
3. ¡Disfruta!

### Opción Completa (15 minutos):
1. Lee [README.md](README.md) para entender la arquitectura
2. Sigue [GUIA_DE_USO.md](GUIA_DE_USO.md) para aprender a usar
3. Consulta [CARACTERISTICAS.md](CARACTERISTICAS.md) para detalles técnicos
4. ¡Comienza a trabajar!

---

## 📈 PRÓXIMAS MEJORAS

- [ ] Autenticación de usuarios
- [ ] Gráficos y estadísticas
- [ ] Códigos de barras
- [ ] Sincronización en la nube
- [ ] Aplicación móvil
- [ ] Predicción de stock

---

## ✅ ESTADO DEL PROYECTO

**Estado:** 🟢 **COMPLETADO Y FUNCIONAL**

- ✅ Todas las características implementadas
- ✅ Código probado y funcional
- ✅ Documentación completa
- ✅ Listo para producción

---

## 📄 VERSIÓN E INFORMACIÓN

- **Versión:** 1.0
- **Creado:** Diciembre 2025
- **Java mínimo:** 11
- **Base de datos:** SQLite 3
- **Licencia:** Libre

---

**¡Gracias por usar el Sistema de Tienda!** 🎊

Para comenzar, dirígete a [INICIO_RAPIDO.md](INICIO_RAPIDO.md)
