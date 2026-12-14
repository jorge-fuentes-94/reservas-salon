-- Esquema de la base de datos `reservas` (MySQL 8.4).
-- Nombres en minúsculas: en Windows MySQL los pasa a minúsculas y en Linux (Docker) distingue mayúsculas.
-- Ojo: vuelve a crear las tablas desde cero, así que borra los datos que hubiera.

USE reservas;

DROP TABLE IF EXISTS festivo;
DROP TABLE IF EXISTS horario_salon;
DROP TABLE IF EXISTS salon;
DROP TABLE IF EXISTS tramo_servicio;
DROP TABLE IF EXISTS servicio;

-- Datos y parámetros del negocio. Una sola fila: lo controla SalonService.
CREATE TABLE salon (
    id                     BIGINT        AUTO_INCREMENT PRIMARY KEY,
    nombre                 VARCHAR(100)  NOT NULL,
    direccion              VARCHAR(255)  NOT NULL,
    telefono               VARCHAR(20)   NOT NULL,
    intervalo_huecos_min   INT           NOT NULL,
    antelacion_min_horas   INT           NOT NULL,
    antelacion_max_dias    INT           NOT NULL,
    max_reservas_futuras   INT           NOT NULL,
    pct_senal              DECIMAL(5,2)  NOT NULL,
    plazo_pago_senal_horas INT           NOT NULL,
    plazo_anulacion_horas  INT           NOT NULL,
    margen_no_show_min     INT           NOT NULL,
    no_shows_senal_mayor   INT           NOT NULL,
    no_shows_bloqueo       INT           NOT NULL,
    pct_senal_mayor        DECIMAL(5,2)  NOT NULL,
    CONSTRAINT ck_salon_pct CHECK (pct_senal BETWEEN 0 AND 100 AND pct_senal_mayor BETWEEN 0 AND 100)
);

-- Horario semanal de apertura. Varias filas por día si cierra a mediodía.
-- dia_semana: 1 = lunes ... 7 = domingo (igual que DayOfWeek.getValue() en Java).
CREATE TABLE horario_salon (
    id          BIGINT  AUTO_INCREMENT PRIMARY KEY,
    salon_id    BIGINT  NOT NULL,
    dia_semana  INT     NOT NULL,
    hora_inicio TIME    NOT NULL,
    hora_fin    TIME    NOT NULL,
    CONSTRAINT fk_horario_salon_salon FOREIGN KEY (salon_id) REFERENCES salon (id),
    CONSTRAINT ck_horario_salon_dia   CHECK (dia_semana BETWEEN 1 AND 7),
    CONSTRAINT ck_horario_salon_horas CHECK (hora_fin > hora_inicio)
);

-- Días sueltos en que el salón cierra.
CREATE TABLE festivo (
    id          BIGINT        AUTO_INCREMENT PRIMARY KEY,
    salon_id    BIGINT        NOT NULL,
    fecha       DATE          NOT NULL UNIQUE,
    descripcion VARCHAR(100)  NOT NULL,
    CONSTRAINT fk_festivo_salon FOREIGN KEY (salon_id) REFERENCES salon (id)
);

DROP TABLE IF EXISTS tramo_servicio;
DROP TABLE IF EXISTS servicio;

-- Catálogo de servicios. No se borran: se desactivan.
CREATE TABLE servicio (
    id        BIGINT        AUTO_INCREMENT PRIMARY KEY,
    categoria VARCHAR(50)   NOT NULL,
    nombre    VARCHAR(100)  NOT NULL,
    precio    DECIMAL(8,2)  NOT NULL,
    activo    BOOLEAN       NOT NULL DEFAULT TRUE,
    CONSTRAINT ck_servicio_precio CHECK (precio >= 0)
);

-- Tramos de un servicio, en orden. ACTIVO ocupa al profesional; ESPERA lo deja libre (p. ej. mientras actúa el tinte).
CREATE TABLE tramo_servicio (
    id          BIGINT       AUTO_INCREMENT PRIMARY KEY,
    servicio_id BIGINT       NOT NULL,
    orden       INT          NOT NULL,
    tipo        VARCHAR(20)  NOT NULL,
    minutos     INT          NOT NULL,
    CONSTRAINT fk_tramo_servicio_servicio FOREIGN KEY (servicio_id) REFERENCES servicio (id),
    CONSTRAINT ck_tramo_servicio_minutos  CHECK (minutos > 0),
    CONSTRAINT ck_tramo_servicio_tipo     CHECK (tipo IN ('ACTIVO', 'ESPERA'))
);