#set page(
  paper: "a4",
  margin: 2cm,
  numbering: "1",
)

#set text(
  font: "Liberation Sans",
  size: 11pt,
  lang: "es",
)

#set par(justify: true)
#set heading(numbering: "1.")

#let cmd(c) = block(
  fill: rgb("#F2F4F7"),
  inset: 10pt,
  radius: 5pt,
  width: 100%,
)[
  #text(font: "DejaVu Sans Mono", size: 9pt)[#c]
]

#let foto(descripcion) = block(
  width: 100%,
  inset: 12pt,
  stroke: (paint: rgb("#A0A0A0"), thickness: 0.8pt),
  radius: 4pt,
)[
  #align(center)[
    #text(fill: gray)[#descripcion]
  ]
]

#align(center)[
  #text(size: 20pt, weight: "bold")[
    COMANDOS LINUX
  ]

  #v(8pt)

  #text(size: 16pt)[
    2ª Evaluación — Ejercicio 2
  ]

  #v(12pt)

  Nombre: Hanae El Hasnaoui

  Curso: Desarrollo de Aplicaciones Multiplataforma
]

#v(20pt)

= Preparación de la estructura

Antes de realizar los ejercicios, preparo los directorios
y archivos que aparecen en el esquema del enunciado.

Creo las carpetas `grupo3` y `grupo4` dentro del
Escritorio del usuario `alumno`.

#cmd(`mkdir -p /home/alumno/Escritorio/grupo3 /home/alumno/Escritorio/grupo4`)

Creo los archivos `archivo3` y `archivo4`.

#cmd(`touch /home/alumno/Escritorio/grupo3/archivo3`)

#cmd(`touch /home/alumno/Escritorio/grupo4/archivo4`)

Compruebo la estructura creada.

#cmd(`tree /home/alumno/Escritorio`)

#image("assets/image-23.png")

= Crear los usuarios n1, n2 y n3

Para crear los tres usuarios utilizo el comando
`sudo adduser`, que permite crear cada usuario
y configurar su contraseña.

#cmd(`sudo adduser n1`)

#cmd(`sudo adduser n2`)

#cmd(`sudo adduser n3`)

Repito el proceso para los tres usuarios.

#image("assets/image-24.png")
= Crear los grupos G3 y G4

Utilizo el comando `sudo groupadd` para crear
los dos grupos solicitados.

#cmd(`sudo groupadd G3`)

#cmd(`sudo groupadd G4`)

#foto([Captura de la creación de los grupos G3 y G4.])

= Comprobar que se han creado los usuarios

Utilizo el comando `id` para comprobar que
los usuarios existen en el sistema.

#cmd(`id n1`)

#cmd(`id n2`)

#cmd(`id n3`)

El comando muestra el identificador de cada usuario
y los grupos a los que pertenece.

#foto([Captura de la comprobación de los tres usuarios.])

= Incluir los usuarios en los grupos

Según el enunciado, los usuarios deben pertenecer
a los siguientes grupos:

- G3: n1 y n2.
- G4: n2 y n3.

Utilizo `usermod -aG` para añadir cada usuario
a su grupo sin eliminar sus grupos anteriores.

#cmd(`sudo usermod -aG G3 n1`)

#cmd(`sudo usermod -aG G3 n2`)

#cmd(`sudo usermod -aG G4 n2`)

#cmd(`sudo usermod -aG G4 n3`)

#foto([Captura de la asignación de usuarios a los grupos.])

= Comprobar que los grupos se han creado correctamente

Utilizo el comando `getent group` para consultar
los grupos y comprobar sus miembros.

#cmd(`getent group G3`)

#cmd(`getent group G4`)

Compruebo que G3 contiene a n1 y n2,
mientras que G4 contiene a n2 y n3.

#foto([Captura de los grupos y sus miembros.])

= Asignar el grupo G3 a la carpeta grupo3

Utilizo el comando `chgrp` para cambiar
el grupo propietario de la carpeta `grupo3`.

#cmd(`sudo chgrp G3 /home/alumno/Escritorio/grupo3`)

Compruebo el resultado.

#cmd(`ls -ld /home/alumno/Escritorio/grupo3`)

#foto([Captura del grupo propietario de grupo3.])

= Asignar G3 a grupo3 y todo su contenido

Utilizo `chgrp -R` para asignar el grupo G3
a la carpeta `grupo3` y a todos los elementos
que contiene.

#cmd(`sudo chgrp -R G3 /home/alumno/Escritorio/grupo3`)

La opción `-R` aplica el cambio de forma recursiva.

Compruebo los permisos y propietarios.

#cmd(`ls -l /home/alumno/Escritorio/grupo3`)

#foto([Captura del grupo G3 asignado a grupo3 y archivo3.])

= Asignar el grupo G4 a la carpeta grupo4

Utilizo `chgrp` para cambiar el grupo propietario
de la carpeta `grupo4`.

#cmd(`sudo chgrp G4 /home/alumno/Escritorio/grupo4`)

Compruebo el resultado.

#cmd(`ls -ld /home/alumno/Escritorio/grupo4`)

#foto([Captura del grupo propietario de grupo4.])

= Asignar permisos a los archivos

El enunciado solicita los siguientes permisos:

- archivo3: `rwxrwxrwx`.
- archivo4: `rwxrwx---`.

Utilizo `chmod` para asignarlos.

Para `archivo3`, el valor numérico es `777`.

#cmd(`chmod 777 /home/alumno/Escritorio/grupo3/archivo3`)

Para `archivo4`, el valor numérico es `770`.

#cmd(`chmod 770 /home/alumno/Escritorio/grupo4/archivo4`)

#foto([Captura de la modificación de permisos.])

= Comprobar los permisos asignados

Utilizo `ls -l` para visualizar los permisos
de los dos archivos.

#cmd(`ls -l /home/alumno/Escritorio/grupo3/archivo3`)

#cmd(`ls -l /home/alumno/Escritorio/grupo4/archivo4`)

Compruebo que `archivo3` tiene permisos `777`
y que `archivo4` tiene permisos `770`.

#foto([Captura de los permisos de archivo3 y archivo4.])

= Cambiar el usuario propietario de los archivos

El enunciado solicita asignar los dos archivos
al usuario `n2`.

Utilizo el comando `chown`.

#cmd(`sudo chown n2 /home/alumno/Escritorio/grupo3/archivo3`)

#cmd(`sudo chown n2 /home/alumno/Escritorio/grupo4/archivo4`)

Compruebo el propietario de ambos archivos.

#cmd(`ls -l /home/alumno/Escritorio/grupo3/archivo3`)

#cmd(`ls -l /home/alumno/Escritorio/grupo4/archivo4`)

#foto([Captura de los archivos cuyo propietario es n2.])

= Modificar los grupos propietarios de los directorios

El enunciado solicita intercambiar los grupos
propietarios de los directorios:

- grupo3 debe pertenecer a G4.
- grupo4 debe pertenecer a G3.

Utilizo los siguientes comandos:

#cmd(`sudo chgrp G4 /home/alumno/Escritorio/grupo3`)

#cmd(`sudo chgrp G3 /home/alumno/Escritorio/grupo4`)

Compruebo los cambios.

#cmd(`ls -ld /home/alumno/Escritorio/grupo3 /home/alumno/Escritorio/grupo4`)

#foto([Captura de los nuevos grupos propietarios.])

= Modificar los permisos y comprobar el acceso

El enunciado solicita modificar los permisos:

- archivo3: `r-xr-xr-x`.
- archivo4: `rwxrwxrwx`.

Para `archivo3`, utilizo `555`.

#cmd(`sudo chmod 555 /home/alumno/Escritorio/grupo3/archivo3`)

Para `archivo4`, utilizo `777`.

#cmd(`sudo chmod 777 /home/alumno/Escritorio/grupo4/archivo4`)

Compruebo los permisos.

#cmd(`ls -l /home/alumno/Escritorio/grupo3/archivo3`)

#cmd(`ls -l /home/alumno/Escritorio/grupo4/archivo4`)

#foto([Captura de los permisos 555 y 777.])

Para comprobar el acceso con distintos usuarios,
utilizo `sudo -u` y pruebo la lectura de los archivos.

#cmd(`sudo -u n1 cat /home/alumno/Escritorio/grupo3/archivo3`)

#cmd(`sudo -u n2 cat /home/alumno/Escritorio/grupo3/archivo3`)

#cmd(`sudo -u n3 cat /home/alumno/Escritorio/grupo4/archivo4`)

El acceso también depende de los permisos
de los directorios que contienen los archivos.

#foto([Captura de las pruebas de acceso con diferentes usuarios.])

= Modificar los permisos por defecto

El enunciado solicita configurar los permisos
por defecto como `rwxr-xr-x`.

Para ello, utilizo la máscara `umask 022`.

#cmd(`umask 022`)

Compruebo la máscara actual.

#cmd(`umask`)

Creo una carpeta y un archivo de prueba.

#cmd(`mkdir prueba_directorio`)

#cmd(`touch prueba_archivo`)

Compruebo los permisos.

#cmd(`ls -ld prueba_directorio prueba_archivo`)

Con `umask 022`, los directorios nuevos tienen
normalmente permisos `755` (`rwxr-xr-x`).

Los archivos normales tienen permisos `644`
(`rw-r--r--`), porque no reciben permisos
de ejecución automáticamente.

#foto([Captura de umask 022 y los permisos de prueba.])

= Ejecutar el comando tree

Utilizo el comando `tree` para visualizar
la estructura de directorios y archivos.

#cmd(`tree /home/alumno/Escritorio`)

Si el comando no está instalado, lo instalo
mediante el gestor de paquetes.

#cmd(`sudo apt install tree`)

#foto([Captura de la estructura mostrada con tree.])

= Instalar las actualizaciones del sistema operativo

Primero actualizo la lista de paquetes disponibles.

#cmd(`sudo apt update`)

Después instalo las actualizaciones disponibles.

#cmd(`sudo apt upgrade`)

Cuando el sistema solicita confirmación,
reviso los cambios y confirmo la instalación.

Finalmente, compruebo si quedan paquetes
pendientes de actualizar.

#cmd(`apt list --upgradable`)

#foto([Captura de la actualización del sistema operativo.])