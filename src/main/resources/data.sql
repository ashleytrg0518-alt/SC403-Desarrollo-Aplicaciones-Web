MERGE INTO categoria (id,descripcion) VALUES (1,'Computadoras'),(2,'Accesorios'),(3,'Monitores');
MERGE INTO producto (id,descripcion,precio,existencias,activo,categoria_id) VALUES
(1,'Laptop Lenovo',420000,8,true,1),(2,'Laptop HP',395000,0,true,1),(3,'Teclado mecánico',35000,12,true,2),(4,'Mouse inalámbrico',12500,20,true,2),(5,'Monitor 24 pulgadas',99000,5,true,3),(6,'Monitor 27 pulgadas',159000,2,true,3),(7,'Cable HDMI',5500,0,true,2),(8,'Laptop Dell',510000,3,true,1),(9,'Producto descontinuado',1000,5,false,2);

ALTER TABLE categoria ALTER COLUMN id RESTART WITH 100;
ALTER TABLE producto ALTER COLUMN id RESTART WITH 100;
