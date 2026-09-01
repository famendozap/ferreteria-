-- Se ejecuta automaticamente al levantar el contenedor de MySQL por
-- primera vez (Docker monta esta carpeta en /docker-entrypoint-initdb.d).
-- Cada microservicio tiene su propia base de datos (Database per Service).

CREATE DATABASE IF NOT EXISTS ferreteria_auth_db;
CREATE DATABASE IF NOT EXISTS ferreteria_inventario_db;
CREATE DATABASE IF NOT EXISTS ferreteria_despacho_db;
CREATE DATABASE IF NOT EXISTS ferreteria_pedidos_db;
CREATE DATABASE IF NOT EXISTS ferreteria_cuentacorriente_db;
