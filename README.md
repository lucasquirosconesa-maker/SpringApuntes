# Proyecto de primera evaluación API

## Funcionamiento y activación

La API permite manejar una extensa red de proyectos con múltiples integrantes.

Cada proyecto puede tener:

- Id
- Nombre
- Status
- Fecha de inicio y final
- Una lista de desarrolladores (devs)
- Una lista de tecnologías utilizadas
- Una descripción
- Links tanto al repositorio en línea como a una demo

Se enciende dándole al botón de inicio de VSCode

## Base de datos

Relaciones de tablas:

- Status 1:n Proyecto
  - Cada proyecto puede tener un solo estado, pero múltiples proyectos pueden tener el mismo estado
- Proyecto n:m Tecnología
  - Cada proyecto puede tener varias tecnologías y cada tecnología puede ser usado por múltiples proyectos
  - Esto se hace mediante la tabla intermedia "technologies_used_in_projects"
- Proyecto n:m Developer
  - Cada Developer puede participar en múltiples proyectos y en cada proyecto pueden participar múltiples developers
  - Esto se gestiona mediante la tabla intermedia "developers_worked_on_projects"

![alt text](image.png)

## Endpoints de la API

url: <http://localhost:8080/api/v1>

### Projects

- GET /projects: Devuelve todos los proyectos junto con su estado, las tecnologías usadas y los desarrolladores que participaron.
  - Retorna un `ResponseEntity<List<ProyectoDto>>`.
- GET /projects/{word}: Busca y devuelve los proyectos cuyo nombre contenga la palabra indicada, con la misma estructura detallada.
  - Retorna un `ResponseEntity<List<ProyectoDto>>`.
- GET /projects/status/{statusId}: Obtiene los proyectos que están en un estado concreto. Si el estado no existe, devuelve un error 404.
  - Retorna un `ResponseEntity<List<ProyectoDto>>`.
- POST /projects: Crea e inserta un nuevo proyecto.
  - Retorna un `ResponseEntity<ProyectoDto>`.
- PUT /projects/{id}: Edita los datos de un proyecto existente según su ID. Si no existe, devuelve 404.
  - Retorna un `ResponseEntity<ProyectoDto>`.
- DELETE /projects/{id}: Elimina un proyecto existente según su ID. Si no existe, devuelve 404.
  - Retorna un `ResponseEntity<Void>`.
- POST /projects/{projectId}/developers/{devId}: Asigna un programador existente a un proyecto existente. Devuelve 404 si alguno de los dos no existe.
  - Retorna un `ResponseEntity<Void>`.

### Developers

- POST /developers: Inserta un nuevo programador.  - Retorna un `ResponseEntity<DeveloperDto>`.
- DELETE /developers/{id}: Borra un programador existente según su ID. Devuelve 404 si no existe.
  - Retorna un `ResponseEntity<Void>`.
- GET /developers/ranking: Devuelve la lista de programadores ordenada de mayor a menor según el número de proyectos en los que han trabajado (incluyendo con 0 a los que no tengan ninguno).
  - Retorna un `ResponseEntity<List<DevRank>>`.

### Technologies

- POST /technologies: Inserta una nueva tecnología.
  - Retorna un `ResponseEntity<TechnologyDto>`.
- DELETE /technologies/{id}: Borra una tecnología existente según su ID. Devuelve 404 si no existe.
  - Retorna un `ResponseEntity<Void>`.

## Decisiones de diseño

- Si un developer o tecnología se borra, este se borra también de los proyectos que lo tengan asignado
- Lo mismo si se borra un proyecto, este desaparece de las referencias
- Para los rankings decidí que era mejor idea simplemente usar una clase extra llamada DevRanks. La alternativa era hacer una lista con alguna otra cosa que me permitiera meter 2 valores de la clase Developer junto a un valor nuevo que fuera el developerList.size(), barajé la posibilidad de un array de strings o un map pero eso habría sido mucho más complicado así que me fui por la vía fácil y simplemente hice una clase para eso.
