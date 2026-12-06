Este es un proyecto personal para hacer seguimiento a la producción 
basado en la información actualizada de un archivo de excel

La estructura del proyecto es la siguiente:

- view: El código correspondiente a las páginas o componentes visuales de la aplicación.
- controller: Acá se implementa la lógica de los controladores.
- dao: La capa de acceso a datos.
- file: clases encargadas de la carga de los archivos a la aplicación.
- mapper: Consultas mapeadas a la Base de Datos (MyBatis).
- model: Las entidades modelo del negocio.
- custom: Componentes visuales adaptados para alguna logica en particular
como por ejemplo un inputbox que solo reciba numeros.

La aplicación conserva el siguiente orden para ejecucion.

view->controller->dao->mapper
