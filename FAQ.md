# ❓ PREGUNTAS FRECUENTES - FAQ

## 🚀 Instalación y Ejecución

### P: ¿Por dónde empiezo?
**R:** Lee [INICIO_RAPIDO.md](INICIO_RAPIDO.md). Solamente necesitas ejecutar 3 archivos en orden.

### P: ¿Necesito instalar algo además de Java?
**R:** Solo necesitas:
1. Java 11+ (descárgalo de oracle.com si no lo tienes)
2. SQLite JDBC (se descarga automáticamente con `descargar_sqlite.bat`)

### P: ¿Cómo verifico que Java está instalado?
**R:** Abre CMD y escribe:
```
java -version
```

### P: ¿Por qué me dice que sqlite-jdbc no está?
**R:** Ejecuta primero:
```
descargar_sqlite.bat
```

### P: ¿Puedo usar PowerShell en lugar de CMD?
**R:** Sí, usa los scripts `.ps1`:
- `compile.ps1` en lugar de `compile.bat`
- `run.ps1` en lugar de `run.bat`

---

## 💻 Uso de la Aplicación

### P: ¿Cómo agrego un artículo?
**R:** 
1. Ve a la pestaña "Inventario"
2. Rellena todos los campos
3. Haz clic en "Agregar"

Ver detalles en [GUIA_DE_USO.md - Inventario](GUIA_DE_USO.md#-pestaña-1-inventario)

### P: ¿Qué pasa si intento vender más de lo que tengo?
**R:** La aplicación te lo impide automáticamente y muestra un mensaje de error.

### P: ¿Se actualiza el inventario automáticamente cuando vendo?
**R:** Sí, de forma inmediata. El stock se reduce automáticamente.

### P: ¿Puedo deshacer una venta?
**R:** En esta versión no. Solo puedes registrar un desecho para compensar. Futuras versiones tendrán devoluciones.

### P: ¿Dónde se guardan los datos?
**R:** En el archivo `tienda.db` en la carpeta raíz del proyecto.

### P: ¿Puedo hacer backup de mis datos?
**R:** Sí, copia el archivo `tienda.db` a otro lugar para hacer respaldo.

---

## 📊 Reportes

### P: ¿Cuántos tipos de reportes hay?
**R:** 4 tipos principales:
1. Inventario Actual
2. Resumen de Ventas
3. Artículos por Categoría
4. Stock Bajo

### P: ¿Puedo exportar los reportes?
**R:** Sí, haz clic en "Exportar a CSV" y se creará un archivo que puedes abrir en Excel.

### P: ¿Qué información incluyen los reportes?
**R:** Depende del tipo:
- **Inventario**: Todos los artículos y valor total
- **Ventas**: Total de ventas últimos 30 días
- **Categorías**: Agrupado por categoría
- **Stock Bajo**: Artículos con menos de 10 unidades

### P: ¿Puedo personalizar los reportes?
**R:** Esta versión no, pero hay scripts comentados en el código para hacerlo.

---

## 🔍 Búsqueda y Filtrado

### P: ¿Puedo buscar un artículo específico?
**R:** Selecciona un artículo en la tabla haciendo clic en su fila.

### P: ¿Puedo ordenar la tabla?
**R:** Sí, haz clic en el encabezado de cualquier columna para ordenar.

### P: ¿Puedo filtrar por categoría?
**R:** En esta versión debes hacerlo manualmente. Usa el reporte "Artículos por Categoría".

---

## 💾 Base de Datos

### P: ¿Dónde se almacena la base de datos?
**R:** En `tienda.db` en la carpeta raíz: `C:\Users\ricoy\Documentos\JAVA2\tienda.db`

### P: ¿Qué pasa si elimino tienda.db?
**R:** Se creará una nueva base de datos vacía cuando abras la aplicación.

### P: ¿Puedo usar una base de datos diferente?
**R:** No en esta versión. Está configurada para SQLite solamente.

### P: ¿Puedo transferir datos a otra computadora?
**R:** Sí, copia el archivo `tienda.db` a la otra computadora en la misma carpeta.

### P: ¿Hay respaldos automáticos?
**R:** No. Te recomendamos hacer copias de `tienda.db` regularmente.

---

## 🔒 Seguridad

### P: ¿Es segura mi información?
**R:** Sí, usamos Prepared Statements para prevenir SQL Injection. Sin embargo, no hay autenticación.

### P: ¿Necesito una contraseña?
**R:** Esta versión no tiene autenticación. Futuras versiones la incluirán.

### P: ¿Alguien más puede ver mis datos?
**R:** Cualquiera con acceso a la carpeta JAVA2 puede ver `tienda.db`.

---

## 🐛 Problemas Comunes

### P: "No se abre la aplicación"
**R:** 
- Verifica que Java esté instalado: `java -version`
- Asegúrate de haber ejecutado `compile.bat` antes

### P: "Cannot find symbol"
**R:** 
- Asegúrate de que todos los archivos están en `src/com/tienda/`
- Intenta compilar nuevamente con `compile.bat`

### P: "SQLite JDBC driver not found"
**R:** 
- Ejecuta `descargar_sqlite.bat`
- Verifica que el archivo JAR está en la carpeta `lib/`

### P: "No se crean tablas"
**R:** 
- Verifica que tienes permiso de escritura en la carpeta JAVA2
- Intenta crear la base de datos manualmente

### P: "La aplicación se congela"
**R:** 
- Ciérrala y ábrela de nuevo
- Verifica que `tienda.db` no esté dañado

---

## 📈 Expansión de Funcionalidades

### P: ¿Puedo agregar más campos a los artículos?
**R:** Sí, modificando:
- `Articulo.java` (agregar propiedades)
- La tabla `articulos` en `DatabaseConnection.java`
- El formulario en `PanelInventario.java`

### P: ¿Puedo agregar más tipos de reportes?
**R:** Sí, en `PanelReportes.java` puedes agregar nuevos tipos.

### P: ¿Puedo cambiar los colores de la interfaz?
**R:** Sí, busca `setBackground()` en los archivos de UI.

### P: ¿Puedo agregar más pestañas?
**R:** Sí, modificando `VentanaPrincipal.java`.

---

## 🎯 Casos de Uso

### P: Vendo productos diferentes, ¿puedo usar esto?
**R:** Sí, es completamente flexible. Crea tus categorías.

### P: Tengo múltiples tiendas, ¿debo crear múltiples bases de datos?
**R:** Sí, copia toda la carpeta JAVA2 para cada tienda.

### P: ¿Puedo usar esto en mi negocio?
**R:** Sí, la aplicación está lista para producción.

### P: ¿Cuántos artículos puedo manejar?
**R:** Teóricamente miles. El límite está en tu capacidad de RAM.

---

## 📞 Mantenimiento

### P: ¿Cómo hago respaldo de datos?
**R:** Copia `tienda.db` a otra ubicación regularmente.

### P: ¿Cómo limpio datos antiguos?
**R:** 
- Elimina artículos individualmente, o
- Borra `tienda.db` para empezar de cero

### P: ¿La base de datos puede corromperse?
**R:** Es posible. Mantén respaldos de `tienda.db`.

### P: ¿Cómo migro a una versión más nueva?
**R:** Copia `tienda.db` a la nueva carpeta y úsala.

---

## 🆘 Ayuda Adicional

### P: ¿Dónde encontro más documentación?
**R:** Revisa estos archivos:
- `README.md` - Documentación técnica
- `GUIA_DE_USO.md` - Tutorial completo
- `CARACTERISTICAS.md` - Detalles de implementación
- `INDICE.md` - Índice del proyecto

### P: ¿Dónde reporto un bug?
**R:** 
- Revisa que hayas seguido los pasos correctamente
- Intenta recompilar: `compile.bat`
- Cierra y abre la aplicación de nuevo

### P: ¿Hay foro de usuarios?
**R:** Esta es una aplicación de escritorio de usuario único.

### P: ¿Habrá una versión web?
**R:** Posiblemente en futuras versiones.

---

## 💡 Tips y Trucos

### Tip 1: Usar Categorías
Organiza tus artículos por categoría para reportes más claros.

### Tip 2: Revisar Stock Bajo
Consulta el reporte "Stock Bajo" regularmente para reabastecer.

### Tip 3: Exportar Regularmente
Exporte reportes regularmente como CSV para análisis externo.

### Tip 4: Backup Semanal
Copia `tienda.db` una vez a la semana a un lugar seguro.

### Tip 5: Usar Precios Consistentes
Mantén los precios de compra/venta consistentes para reportes precisos.

---

## 🎓 Conceptos Importantes

### ¿Qué es una venta?
Una transacción donde se vende un artículo del inventario.
El stock se reduce automáticamente.

### ¿Qué es un desecho?
Cuando un artículo se descarta (dañado, vencido, etc.).
También reduce el stock automáticamente.

### ¿Qué es el valor total?
Cantidad × Precio Unitario

### ¿Qué es el stock bajo?
Artículos con menos de 10 unidades que necesitan reorden.

---

## ✅ Conclusión

Si tienes preguntas no resueltas aquí:
1. Revisa la documentación completa
2. Intenta ejecutar los scripts nuevamente
3. Verifica que Java esté correctamente instalado
4. Lee el código - está bien comentado

¡Disfruta del Sistema de Tienda! 🎉
