insert into task (titulo, fechaLimit, done) values
('Comprar pan', DATEADD('DAY', 1, CURRENT_DATE), false), 
('Enviar informe', CURRENT_DATE, true), 
('Revisar pruebas', DATEADD('DAY', 2, CURRENT_DATE), false);