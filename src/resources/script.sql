CREATE DATABASE hirata;

USE hirata;        

CREATE TABLE camiones (
            id INT PRIMARY KEY AUTO_INCREMENT,
            patente VARCHAR(10) NOT NULL UNIQUE,
            marca VARCHAR(50),
            modelo VARCHAR(50),
            anio INT,
            km INT,
            capacidad_carga FLOAT,
            estado VARCHAR(20),
            fecha_ultima_mantencion DATE
        );
        
        CREATE TABLE Usuarios(
            id INT PRIMARY KEY AUTO_INCREMENT,
            nombre VARCHAR(100) NOT NULL,
            apellido VARCHAR(50) NOT NULL, -- Tu idea: nombre corto para iniciar sesión
            contrasena VARCHAR(255) NOT NULL,           -- Indispensable para el login
            rut VARCHAR(12) UNIQUE,                     -- Agregué la coma que faltaba al final
            telefono VARCHAR(15),
            email VARCHAR(100),
            estado VARCHAR(20) DEFAULT 'activo'         -- Puedes poner 'activo' por defecto
        );


        CREATE TABLE conductores (
            id INT PRIMARY KEY AUTO_INCREMENT,
            nombre VARCHAR(100) NOT NULL,
            rut VARCHAR(12) UNIQUE,
            licencia VARCHAR(20) NOT NULL UNIQUE,
            tipo_licencia VARCHAR(10), -- A1, A2, A3, A4, A5
            telefono VARCHAR(15),
            email VARCHAR(100),
            fecha_vencimiento_licencia DATE,
            estado VARCHAR(20) -- activo, inactivo
        );


        CREATE TABLE asignaciones (
            id INT PRIMARY KEY AUTO_INCREMENT,
            id_camion INT,
            id_conductor INT,
            fecha_inicio DATE,
            fecha_fin DATE,
            FOREIGN KEY (id_camion) REFERENCES camiones(id),
            FOREIGN KEY (id_conductor) REFERENCES conductores(id)
        );


        CREATE TABLE mantenciones (
            id INT PRIMARY KEY AUTO_INCREMENT,
            id_camion INT,
            fecha_mantencion DATE,
            tipo_mantencion VARCHAR(50),
            costo FLOAT,
            descripcion TEXT,
            FOREIGN KEY (id_camion) REFERENCES camiones(id)
        );
