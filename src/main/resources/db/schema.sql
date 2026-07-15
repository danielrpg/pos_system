-- =============================================================================
--  schema.sql  –  Script de creación de base de datos
--  Sistema de Ventas e Inventario
--  Compatible con: SQLite (default), MySQL 8+
-- =============================================================================

-- Para SQLite, el archivo se crea automáticamente en: data/ventasapp.db
-- Para MySQL, ejecutar primero: CREATE DATABASE ventasapp CHARACTER SET utf8mb4;

-- =============================================================================
--  TABLA: categoria
-- =============================================================================
CREATE TABLE IF NOT EXISTS categoria (
    idcategoria  INTEGER     PRIMARY KEY AUTOINCREMENT,
    nombre       VARCHAR(50) NOT NULL,
    descripcion  VARCHAR(200),
    estado       INTEGER     NOT NULL DEFAULT 1  -- 1=Activo, 0=Inactivo
);

-- =============================================================================
--  TABLA: articulo
-- =============================================================================
CREATE TABLE IF NOT EXISTS articulo (
    idarticulo   INTEGER       PRIMARY KEY AUTOINCREMENT,
    idcategoria  INTEGER       NOT NULL,
    codigo       VARCHAR(50)   NOT NULL UNIQUE,
    nombre       VARCHAR(100)  NOT NULL,
    descripcion  VARCHAR(250),
    precio_venta DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    stock        INTEGER       NOT NULL DEFAULT 0,
    imagen       VARCHAR(250),
    estado       INTEGER       NOT NULL DEFAULT 1,

    FOREIGN KEY (idcategoria) REFERENCES categoria(idcategoria)
        ON UPDATE CASCADE ON DELETE RESTRICT
);

-- =============================================================================
--  TABLA: persona  (clientes y proveedores)
-- =============================================================================
CREATE TABLE IF NOT EXISTS persona (
    idpersona    INTEGER      PRIMARY KEY AUTOINCREMENT,
    tipo_persona VARCHAR(20)  NOT NULL CHECK(tipo_persona IN ('CLIENTE','PROVEEDOR')),
    nombre       VARCHAR(100) NOT NULL,
    tipo_doc     VARCHAR(20)  CHECK(tipo_doc IN ('DNI','RUC','PASAPORTE','CE')),
    num_doc      VARCHAR(20)  UNIQUE,
    direccion    VARCHAR(200),
    telefono     VARCHAR(20),
    email        VARCHAR(100),
    estado       INTEGER      NOT NULL DEFAULT 1
);

-- =============================================================================
--  TABLA: rol
-- =============================================================================
CREATE TABLE IF NOT EXISTS rol (
    idrol        INTEGER      PRIMARY KEY AUTOINCREMENT,
    nombre       VARCHAR(50)  NOT NULL UNIQUE,
    descripcion  VARCHAR(200),
    estado       INTEGER      NOT NULL DEFAULT 1
);

-- =============================================================================
--  TABLA: usuario
-- =============================================================================
CREATE TABLE IF NOT EXISTS usuario (
    idusuario  INTEGER      PRIMARY KEY AUTOINCREMENT,
    idrol      INTEGER      NOT NULL,
    idpersona  INTEGER      NOT NULL,
    username   VARCHAR(50)  NOT NULL UNIQUE,
    password   VARCHAR(200) NOT NULL,     -- hash bcrypt
    estado     INTEGER      NOT NULL DEFAULT 1,

    FOREIGN KEY (idrol)     REFERENCES rol(idrol)         ON UPDATE CASCADE,
    FOREIGN KEY (idpersona) REFERENCES persona(idpersona) ON UPDATE CASCADE
);

-- =============================================================================
--  TABLA: ingreso  (cabecera de compra)
-- =============================================================================
CREATE TABLE IF NOT EXISTS ingreso (
    idingreso         INTEGER       PRIMARY KEY AUTOINCREMENT,
    idproveedor       INTEGER       NOT NULL,
    idusuario         INTEGER       NOT NULL,
    tipo_comprobante  VARCHAR(20),
    serie_comprobante VARCHAR(7),
    num_comprobante   VARCHAR(10),
    fecha             DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    impuesto          DECIMAL(4,2)  NOT NULL DEFAULT 0.18,
    total             DECIMAL(11,2) NOT NULL DEFAULT 0.00,
    estado            VARCHAR(20)   NOT NULL DEFAULT 'Registrado',

    FOREIGN KEY (idproveedor) REFERENCES persona(idpersona) ON UPDATE CASCADE,
    FOREIGN KEY (idusuario)   REFERENCES usuario(idusuario) ON UPDATE CASCADE
);

-- =============================================================================
--  TABLA: detalle_ingreso
-- =============================================================================
CREATE TABLE IF NOT EXISTS detalle_ingreso (
    iddetalle_ingreso INTEGER       PRIMARY KEY AUTOINCREMENT,
    idingreso         INTEGER       NOT NULL,
    idarticulo        INTEGER       NOT NULL,
    cantidad          INTEGER       NOT NULL CHECK(cantidad > 0),
    precio_compra     DECIMAL(11,2) NOT NULL,
    precio_venta      DECIMAL(11,2) NOT NULL,

    FOREIGN KEY (idingreso)  REFERENCES ingreso(idingreso)   ON UPDATE CASCADE ON DELETE CASCADE,
    FOREIGN KEY (idarticulo) REFERENCES articulo(idarticulo) ON UPDATE CASCADE
);

-- =============================================================================
--  TABLA: venta  (cabecera de venta)
-- =============================================================================
CREATE TABLE IF NOT EXISTS venta (
    idventa           INTEGER       PRIMARY KEY AUTOINCREMENT,
    idcliente         INTEGER,                          -- puede ser anónimo
    idusuario         INTEGER       NOT NULL,
    tipo_comprobante  VARCHAR(20),
    serie_comprobante VARCHAR(7),
    num_comprobante   VARCHAR(10),
    impuesto          DECIMAL(4,2)  NOT NULL DEFAULT 0.18,
    total             DECIMAL(11,2) NOT NULL DEFAULT 0.00,
    estado            VARCHAR(20)   NOT NULL DEFAULT 'Registrado',
    fecha             DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (idcliente)  REFERENCES persona(idpersona)   ON UPDATE CASCADE,
    FOREIGN KEY (idusuario)  REFERENCES usuario(idusuario)   ON UPDATE CASCADE
);

-- =============================================================================
--  TABLA: detalle_venta
-- =============================================================================
CREATE TABLE IF NOT EXISTS detalle_venta (
    iddetalle_venta INTEGER       PRIMARY KEY AUTOINCREMENT,
    idventa         INTEGER       NOT NULL,
    idarticulo      INTEGER       NOT NULL,
    cantidad        INTEGER       NOT NULL CHECK(cantidad > 0),
    precio          DECIMAL(11,2) NOT NULL,
    descuento       DECIMAL(11,2) NOT NULL DEFAULT 0.00,

    FOREIGN KEY (idventa)    REFERENCES venta(idventa)       ON UPDATE CASCADE ON DELETE CASCADE,
    FOREIGN KEY (idarticulo) REFERENCES articulo(idarticulo) ON UPDATE CASCADE
);

-- =============================================================================
--  ÍNDICES adicionales para búsquedas frecuentes
-- =============================================================================
CREATE INDEX IF NOT EXISTS idx_articulo_nombre      ON articulo(nombre);
CREATE INDEX IF NOT EXISTS idx_articulo_codigo      ON articulo(codigo);
CREATE INDEX IF NOT EXISTS idx_persona_tipo         ON persona(tipo_persona);
CREATE INDEX IF NOT EXISTS idx_venta_fecha          ON venta(fecha);
CREATE INDEX IF NOT EXISTS idx_ingreso_fecha        ON ingreso(fecha);

-- =============================================================================
--  DATOS INICIALES (seed)
-- =============================================================================

-- Roles
INSERT OR IGNORE INTO rol (idrol, nombre, descripcion) VALUES
    (1, 'ADMINISTRADOR', 'Acceso completo al sistema'),
    (2, 'VENDEDOR',      'Acceso a ventas e inventario'),
    (3, 'ALMACENERO',    'Gestión de ingresos y stock');

-- Categorías
INSERT OR IGNORE INTO categoria (idcategoria, nombre, descripcion) VALUES
    (1, 'Tecnología',    'Dispositivos electrónicos y accesorios'),
    (2, 'Periféricos',   'Teclados, ratones, auriculares'),
    (3, 'Accesorios',    'Cables, hubs y adaptadores'),
    (4, 'Software',      'Licencias y suscripciones');

-- Persona administrador
INSERT OR IGNORE INTO persona (idpersona, tipo_persona, nombre, tipo_doc, num_doc, email) VALUES
    (1, 'CLIENTE', 'Administrador del Sistema', 'DNI', '00000000', 'admin@ventasapp.com');

-- Usuario administrador (password: admin123 → hash bcrypt de ejemplo)
INSERT OR IGNORE INTO usuario (idusuario, idrol, idpersona, username, password) VALUES
    (1, 1, 1, 'admin', '$2a$10$HASH_BCRYPT_PLACEHOLDER');
