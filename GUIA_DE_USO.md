# GUÍA DE USO PASO A PASO

## Instalación y Ejecución

### 1️⃣ Primer Tiempo: Descargar SQLite JDBC

```
Haz doble clic en: descargar_sqlite.bat
```

O si lo prefieres manualmente:
- Descarga desde: https://github.com/xerial/sqlite-jdbc/releases
- Busca `sqlite-jdbc-3.44.0.0.jar`
- Coloca el archivo en la carpeta `lib`

### 2️⃣ Compilar la Aplicación

```
Haz doble clic en: compile.bat
```

Esperarás a que aparezca "Compilación exitosa" y presiona una tecla.

### 3️⃣ Ejecutar la Aplicación

```
Haz doble clic en: run.bat
```

¡La ventana de la aplicación debería abrirse! 🎉

---

## Uso de la Aplicación

### 📦 PESTAÑA 1: INVENTARIO

#### Agregar un nuevo artículo:

1. Rellena los campos:
   - **Nombre**: Ej. "Laptop Dell"
   - **Descripción**: Ej. "Laptop 15 pulgadas, 8GB RAM"
   - **Precio Compra**: Ej. "500" (lo que pagaste)
   - **Precio Venta**: Ej. "750" (a qué precio lo vendes)
   - **Cantidad**: Ej. "5" (cuántos tienes)
   - **Categoría**: Ej. "Electrónica"

2. Haz clic en **"Agregar"**

3. Verás el artículo en la tabla de abajo

#### Actualizar un artículo existente:

1. Haz clic en un artículo de la tabla
2. Modifica los campos que necesites
3. Haz clic en **"Actualizar"**

#### Eliminar un artículo:

1. Haz clic en el artículo en la tabla
2. Haz clic en **"Eliminar"**
3. Confirma que deseas eliminarlo

---

### 💰 PESTAÑA 2: VENTAS

#### Realizar una venta:

1. **Selecciona un artículo** del desplegable
   - Se cargará automáticamente el precio de venta

2. **Ingresa la cantidad** que deseas vender
   - Ej. "2"

3. Haz clic en **"Realizar Venta"**

4. Si todo es correcto:
   - Se registra la venta
   - El inventario se actualiza automáticamente
   - Aparece un mensaje de éxito

#### Ver historial de ventas:

- La tabla muestra todas las ventas realizadas
- Ordenadas por fecha más reciente primero
- Incluye artículo, cantidad, precio y total

#### Ver total de ventas:

- En la parte inferior hay un recuadro verde
- Muestra el total de todas las ventas acumuladas
- Se actualiza automáticamente

---

### 🗑️ PESTAÑA 3: DESECHOS

#### Registrar un desecho:

1. **Selecciona un artículo** que quieras descartar
2. **Ingresa la cantidad** a descartar
   - Ej. "3"
3. **Especifica la razón**:
   - "Dañado"
   - "Vencido"
   - "Defectuoso"
   - O lo que sea
4. Haz clic en **"Registrar Desecho"**

5. El inventario se actualiza automáticamente

#### Ver historial de desechos:

- La tabla muestra todos los artículos descartados
- Con la razón especificada
- Y la fecha de descarte

#### Ver total de desechos:

- En la parte inferior hay un recuadro rojo
- Muestra la cantidad total de artículos descartados
- Se actualiza automáticamente

---

### 📊 PESTAÑA 4: REPORTES

#### Tipos de Reportes Disponibles:

**1. Inventario Actual**
- Muestra todos los artículos
- Cantidad en stock
- Valor total del inventario
- Perfecto para verificar existencias

**2. Resumen de Ventas**
- Total de ventas últimos 30 días
- Cantidad de transacciones
- Ticket promedio

**3. Artículos por Categoría**
- Agrupa por categoría
- Muestra stock por categoría
- Valor total por categoría

**4. Stock Bajo**
- Artículos con menos de 10 unidades
- Artículos sin stock (0 unidades)
- Alertas para reorden

#### Cambiar tipo de reporte:

1. Haz clic en el desplegable "Tipo de Reporte"
2. Selecciona la opción que quieras
3. El reporte se genera automáticamente

#### Exportar reporte a CSV:

1. Genera el reporte que quieras
2. Haz clic en **"Exportar a CSV"**
3. Se crea un archivo `reporte_XXXXXX.csv`
4. Puedes abrirlo en Excel o Google Sheets

---

## 🎯 EJEMPLO PRÁCTICO COMPLETO

### Paso 1: Agregar productos al inventario

Abre la pestaña **INVENTARIO** y agrega:

| Artículo | Descripción | P. Compra | P. Venta | Cantidad | Categoría |
|----------|-------------|-----------|----------|----------|-----------|
| Mouse Inalámbrico | Mouse USB 2.4GHz | 10 | 18 | 50 | Accesorios |
| Teclado Mecánico | Teclado RGB 104 teclas | 40 | 65 | 25 | Accesorios |
| Monitor 24" | Monitor IPS Full HD | 120 | 180 | 10 | Electrónica |
| Cable HDMI | Cable HDMI 2m | 5 | 8 | 100 | Accesorios |

### Paso 2: Realizar algunas ventas

Abre la pestaña **VENTAS** y registra:

1. Venta de 3 Mouse Inalámbricos
2. Venta de 1 Monitor 24"
3. Venta de 10 Cables HDMI
4. Venta de 2 Teclados Mecánicos

### Paso 3: Registrar desechos

Abre la pestaña **DESECHOS** y registra:

1. 2 Mouse Inalámbricos - Dañados
2. 1 Teclado Mecánico - Defectuoso

### Paso 4: Ver reportes

Abre la pestaña **REPORTES** y:

1. Genera "Inventario Actual" → verás las cantidades actualizadas
2. Genera "Resumen de Ventas" → verás el total vendido
3. Genera "Stock Bajo" → verás qué necesita reposición

---

## ⌨️ ATAJOS Y CONSEJOS

### Navegación:
- Presiona **Tab** para ir al siguiente campo
- Presiona **Shift + Tab** para ir al campo anterior
- Presiona **Enter** en un combobox para aceptar la selección

### Tabla de artículos:
- Haz clic en el encabezado de columna para ordenar
- Haz clic en una fila para seleccionarla
- Los datos se cargan automáticamente en el formulario

### Limpieza:
- Haz clic en **"Limpiar"** para vaciar todos los campos
- Las selecciones de combobox se resetean al valor inicial

---

## ⚠️ COSAS IMPORTANTES

### Validaciones:
- ❌ No puedes vender más de lo que tienes en stock
- ❌ No puedes descartar más de lo que tienes
- ❌ Los precios deben ser números positivos
- ❌ El nombre de artículo es obligatorio

### Datos guardados:
- ✅ Toda la información se guarda en `tienda.db`
- ✅ Los cambios son inmediatos
- ✅ No necesitas guardar manualmente
- ✅ Puedes cerrar y abrir la aplicación sin perder datos

### Respaldos:
- 💾 Haz copias de `tienda.db` regularmente
- 💾 Guarda los reportes exportados como CSV
- 💾 Usa "Exportar a CSV" para respaldo

---

## 🆘 PROBLEMAS COMUNES

### "No se abre la aplicación"
→ Verifica que Java esté instalado:
```
Abre CMD y escribe: java -version
```

### "Error: sqlite-jdbc not found"
→ Ejecuta: `descargar_sqlite.bat`

### "Dice que compile.bat no existe"
→ Asegúrate de estar en la carpeta `JAVA2`

### "No se actualizó el inventario tras una venta"
→ La actualización es automática pero tarda 1-2 segundos

### "Perdí datos"
→ Los datos no se pierden. Están en `tienda.db`

---

## 📞 CONTACTO Y SOPORTE

Si necesitas ayuda:
1. Revisa el archivo `CARACTERISTICAS.md` para detalles técnicos
2. Revisa el archivo `README.md` para instrucciones
3. Verifica que Java 11+ esté instalado
4. Intenta recompilar con `compile.bat`

---

**¡Felicidades! Ya dominas el Sistema de Tienda** 🎉
