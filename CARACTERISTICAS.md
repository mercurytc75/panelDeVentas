# Características Detalladas - Sistema de Tienda

## 📦 Módulo de Inventario

### Funcionalidades:
- **Agregar Artículos**: Crear nuevos productos con información detallada
- **Actualizar Artículos**: Modificar cualquier información existente
- **Eliminar Artículos**: Remover productos del inventario
- **Visualizar Inventario**: Tabla completa con todos los artículos

### Información de Artículo:
- ID (automático)
- Nombre
- Descripción
- Precio de Compra
- Precio de Venta
- Cantidad en Stock
- Categoría

### Validaciones:
- Nombre es obligatorio
- Precios deben ser numéricos positivos
- Cantidad debe ser numérica

---

## 💰 Módulo de Ventas

### Funcionalidades:
- **Realizar Ventas**: Registrar transacciones de venta
- **Actualización Automática**: El inventario se actualiza automáticamente
- **Historial de Ventas**: Ver todas las ventas realizadas
- **Total Acumulado**: Sumatoria de todas las ventas

### Validaciones de Venta:
- Seleccionar artículo válido
- Verificar cantidad disponible
- Precio se carga automáticamente
- No permitir venta de cantidad negativa

### Información Registrada:
- ID de venta
- Artículo vendido
- Cantidad
- Precio unitario
- Total
- Fecha y hora exacta

---

## 🗑️ Módulo de Desechos

### Funcionalidades:
- **Registrar Desechos**: Documentar artículos descartados
- **Especificar Razón**: Indicar motivo del descarte
- **Historial**: Ver todos los desechos registrados
- **Total Desechado**: Contador de unidades descartadas

### Razones Comunes:
- Dañado
- Vencido
- Defectuoso
- Pérdida
- Otra

### Información Registrada:
- ID del descarte
- Artículo descartado
- Cantidad
- Razón específica
- Fecha y hora

---

## 📊 Módulo de Reportes

### 1. Inventario Actual
**Muestra:**
- ID de cada artículo
- Nombre del producto
- Categoría
- Cantidad en stock
- Precio de compra
- Precio de venta
- Valor total del inventario (Cantidad × Precio Compra)

**Cálculos:**
- Total de artículos únicos
- Valor total del inventario

### 2. Resumen de Ventas
**Muestra:**
- Total de ventas en los últimos 30 días
- Cantidad de transacciones
- Ticket promedio (Total / Cantidad de transacciones)
- Tendencia de ventas

### 3. Artículos por Categoría
**Muestra:**
- Cada categoría disponible
- Cantidad de artículos por categoría
- Stock total por categoría
- Valor total por categoría

### 4. Stock Bajo (< 10 unidades)
**Alertas para:**
- Artículos con stock crítico
- Artículos sin stock (0 unidades)
- Sugerencias de reorden

---

## 📁 Base de Datos

### Tabla: articulos
```sql
CREATE TABLE articulos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nombre TEXT NOT NULL,
    descripcion TEXT,
    precioCompra REAL NOT NULL,
    precioVenta REAL NOT NULL,
    cantidad INTEGER NOT NULL,
    categoria TEXT,
    fechaCreacion DATETIME DEFAULT CURRENT_TIMESTAMP
)
```

### Tabla: ventas
```sql
CREATE TABLE ventas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    articuloId INTEGER NOT NULL,
    nombreArticulo TEXT NOT NULL,
    cantidad INTEGER NOT NULL,
    precioUnitario REAL NOT NULL,
    total REAL NOT NULL,
    fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (articuloId) REFERENCES articulos(id)
)
```

### Tabla: desechos
```sql
CREATE TABLE desechos (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    articuloId INTEGER NOT NULL,
    nombreArticulo TEXT NOT NULL,
    cantidad INTEGER NOT NULL,
    razon TEXT,
    fecha DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (articuloId) REFERENCES articulos(id)
)
```

---

## 💻 Arquitectura Técnica

### Estructura de Paquetes:

#### com.tienda.main
- Punto de entrada de la aplicación
- Inicialización de componentes

#### com.tienda.database
- `DatabaseConnection.java`: Gestor de conexiones SQLite
- Creación automática de tablas
- Pool de conexiones

#### com.tienda.models
- `Articulo.java`: Modelo de datos de artículos
- `Venta.java`: Modelo de datos de ventas
- Constructores sobrecargados

#### com.tienda.services
- `ArticuloService.java`: CRUD de artículos
- `VentaService.java`: Operaciones de ventas
- `DesechoService.java`: Operaciones de desechos
- Queries SQL optimizadas

#### com.tienda.ui
- `VentanaPrincipal.java`: Ventana principal con pestañas
- `PanelInventario.java`: Interfaz de inventario
- `PanelVentas.java`: Interfaz de ventas
- `PanelDesechos.java`: Interfaz de desechos
- `PanelReportes.java`: Interfaz de reportes

---

## 🔒 Características de Seguridad

- Prepared Statements para prevenir SQL Injection
- Validación de entrada en todos los formularios
- Confirmación antes de operaciones destructivas
- Transacciones atómicas
- Cierre apropiado de recursos

---

## 📈 Escalabilidad

La aplicación está diseñada para:
- Soportar miles de artículos
- Registrar millones de transacciones
- Mantener base de datos eficiente con índices
- Exportación de datos para análisis externo

---

## 🎨 Interfaz de Usuario

### Características:
- Tema nativo de Windows
- Tablas sortables y editables
- ComboBoxes para selección de artículos
- Campos de entrada validados
- Botones de acción claros
- Mensajes de éxito/error informativos
- Respuesta rápida a interacciones

### Accesibilidad:
- Teclas Tab para navegación
- Botones con acceso directo
- Iconografía clara
- Contraste de colores adecuado

---

## 📱 Datos de Ejemplo

Para probar la aplicación, puedes usar datos como:

### Artículos:
- Laptop | Electrónica | $500 compra, $750 venta | 5 unidades
- Monitor | Electrónica | $100 compra, $150 venta | 12 unidades
- Teclado | Accesorios | $20 compra, $35 venta | 30 unidades
- Mouse | Accesorios | $10 compra, $18 venta | 50 unidades

---

## 🚀 Próximas Mejoras Posibles

- Autenticación de usuarios
- Múltiples usuarios con roles
- Backup automático de base de datos
- Reportes avanzados con gráficos
- Predicción de stock con IA
- Integración con códigos de barras
- Aplicación móvil sincronizada
- Sistema de proveedores
- Ofertas y descuentos
- Devoluciones de productos

---

## 📞 Soporte

Para reportar problemas o sugerencias:
1. Verifica que Java esté correctamente instalado
2. Asegúrate de tener SQLite JDBC
3. Comprueba que la carpeta src está completa
4. Revisa los logs de error en la consola

---

**Versión:** 1.0
**Última actualización:** Diciembre 2025
**Java mínimo requerido:** Java 11
