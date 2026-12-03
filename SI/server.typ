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
  width: 100%,
  fill: rgb("#F2F4F7"),
  inset: 10pt,
  radius: 5pt,
)[
  #text(font: "DejaVu Sans Mono", size: 9pt)[#c]
]

#let foto(descripcion) = block(
  width: 100%,
  inset: 12pt,
  stroke: (paint: rgb("#AAAAAA"), thickness: 0.8pt),
  radius: 4pt,
)[
  #align(center)[
    #text(fill: gray)[#descripcion]
  ]
]

#align(center)[
  #text(size: 20pt, weight: "bold")[
    RECURSOS COMPARTIDOS EN LINUX
  ]

  #v(10pt)

  #text(size: 15pt)[Práctica SAMBA]

  #v(12pt)

  Hanae El Hasnaoui

  Desarrollo de Aplicaciones Multiplataforma
]

#v(20pt)

= Introducción

En esta práctica voy a configurar un servidor Samba
para compartir recursos entre los departamentos de
una empresa.

Los departamentos son Programadores, Diseñadores
gráficos, Secretaría y Dirección.

Cada recurso compartido tendrá permisos diferentes
según las necesidades de los usuarios.

= Instalación de Samba

Primero actualizo la lista de paquetes.

#cmd(`sudo apt update`)

Después instalo Samba.

#cmd(`sudo apt install samba`)

Compruebo el estado del servicio.

#cmd(`sudo systemctl status smbd`)

#image("assets/image-28.png")

= Creación de grupos

Creo un grupo para cada departamento.

#cmd(`sudo groupadd programadores`)

#cmd(`sudo groupadd disenadores`)

#cmd(`sudo groupadd secretaria`)

#cmd(`sudo groupadd direccion`)

Compruebo los grupos creados.

#cmd(`getent group programadores`)

#cmd(`getent group disenadores`)

#cmd(`getent group secretaria`)

#cmd(`getent group direccion`)

#image("assets/image-29.png")

= Creación de usuarios

Creo los ocho usuarios de la empresa.

== Programadores

#cmd(`sudo adduser Iker`)

#cmd(`sudo adduser Jonsu`)

== Diseñadores gráficos

#cmd(`sudo adduser Josu`)

#cmd(`sudo adduser Kepa`)

== Secretaría

#cmd(`sudo adduser Nerea`)

#cmd(`sudo adduser Endika`)

== Dirección

#cmd(`sudo adduser Ainara`)

#cmd(`sudo adduser Naiara`)

#image("assets/image-30.png")
= Asignación de grupos

Asigno cada usuario a su departamento.

#cmd(`sudo usermod -aG programadores Iker`)

#cmd(`sudo usermod -aG programadores Jon`)

#cmd(`sudo usermod -aG disenadores Josu`)

#cmd(`sudo usermod -aG disenadores Kepa`)

#cmd(`sudo usermod -aG secretaria Nerea`)

#cmd(`sudo usermod -aG secretaria Endika`)

#cmd(`sudo usermod -aG direccion Ainara`)

#cmd(`sudo usermod -aG direccion Naiara`)

Compruebo la pertenencia a los grupos.

#cmd(`id Iker.Elorrieta`)

#cmd(`id Ainara.Elorrieta`)

#foto([Captura 4: Asignación de grupos.])

= Contraseñas Samba

Creo las contraseñas necesarias para acceder
a los recursos compartidos.

#cmd(`sudo smbpasswd -a Iker.Elorrieta`)

#cmd(`sudo smbpasswd -a Jon.Elorrieta`)

#cmd(`sudo smbpasswd -a Josu.Elorrieta`)

#cmd(`sudo smbpasswd -a Kepa.Elorrieta`)

#cmd(`sudo smbpasswd -a Nerea.Elorrieta`)

#cmd(`sudo smbpasswd -a Endika.Elorrieta`)

#cmd(`sudo smbpasswd -a Ainara.Elorrieta`)

#cmd(`sudo smbpasswd -a Naiara.Elorrieta`)

#foto([Captura 5: Configuración de contraseñas Samba.])

= Creación de directorios

Creo los directorios que se van a compartir.

#cmd(`sudo mkdir -p /srv/samba/publico`)

#cmd(`sudo mkdir -p /srv/samba/Consulta_Documentos_`)

#cmd(`sudo mkdir -p /srv/samba/direccion`)

#cmd(`sudo mkdir -p /srv/samba/programadores`)

Compruebo los directorios.

#cmd(`ls -l /srv/samba`)

#foto([Captura 6: Directorios creados.])

= Recurso compartido publico

Este recurso debe permitir la escritura
a los usuarios de todos los departamentos.

Las carpetas nuevas deben tener permisos
`rwxrwxrwx`.

Asigno los permisos solicitados.

#cmd(`sudo chmod 777 /srv/samba/publico`)

Abro el archivo de configuración.

#cmd(`sudo nano /etc/samba/smb.conf`)

Añado al final del archivo:

``` ini
[publico]
   path = /srv/samba/publico
   browseable = yes
   read only = no
   guest ok = no
   valid users = @programadores @disenadores @secretaria @direccion
   directory mask = 0777
   force directory mode = 0777
   hosts deny = 192.168.1.50
```

La opción `read only = no` permite escribir.

Las opciones `directory mask` y
`force directory mode` permiten establecer
permisos completos en las carpetas nuevas
creadas mediante Samba.

La opción `hosts deny` bloquea el acceso
desde una dirección IP determinada.

La IP indicada es un ejemplo y debe
sustituirse por la del equipo que se
quiera bloquear.

#foto([Captura 7: Configuración de publico.])

= Recurso Consulta_Documentos_

Este recurso permite consultar documentos,
pero no modificarlos.

Configuro el directorio.

#cmd(`sudo chmod 755 /srv/samba/Consulta_Documentos_`)

Creo un archivo de prueba.

#cmd(`sudo touch /srv/samba/Consulta_Documentos_/calendario.txt`)

Añado el siguiente bloque a `smb.conf`:

``` ini
[Consulta_Documentos_]
   path = /srv/samba/Consulta_Documentos_
   browseable = yes
   read only = yes
   guest ok = no
   valid users = @programadores @disenadores @secretaria @direccion
```

La opción `read only = yes` permite
consultar los documentos sin modificarlos.

#foto([Captura 8: Configuración de Consulta_Documentos_.])

= Carpetas privadas de Dirección

Creo una carpeta personal para cada usuario
del departamento de Dirección.

#cmd(`sudo mkdir -p /srv/samba/direccion/Ainara`)

#cmd(`sudo mkdir -p /srv/samba/direccion/Naiara`)

Asigno cada carpeta a su propietario.

#cmd(`sudo chown Ainara.Elorrieta:direccion /srv/samba/direccion/Ainara`)

#cmd(`sudo chown Naiara.Elorrieta:direccion /srv/samba/direccion/Naiara`)

Asigno permisos `700`.

#cmd(`sudo chmod 700 /srv/samba/direccion/Ainara`)

#cmd(`sudo chmod 700 /srv/samba/direccion/Naiara`)

Estos permisos permiten el acceso completo
al propietario y bloquean a los demás usuarios.

Añado los recursos a `smb.conf`:

``` ini
[Ainara$]
   path = /srv/samba/direccion/Ainara
   browseable = no
   read only = no
   guest ok = no
   valid users = Ainara.Elorrieta
   create mask = 0600
   directory mask = 0700

[Naiara$]
   path = /srv/samba/direccion/Naiara
   browseable = no
   read only = no
   guest ok = no
   valid users = Naiara.Elorrieta
   create mask = 0600
   directory mask = 0700
```

La opción `browseable = no` oculta
los recursos en la exploración de red.

La opción `valid users` limita el acceso
al usuario indicado.

#foto([Captura 9: Carpetas privadas de Dirección.])

= Recurso compartido Programadores

El departamento de Programadores debe
tener acceso de lectura al recurso general.

Cada trabajador dispone de una carpeta
personal con permisos de escritura.

Los usuarios de otros departamentos
no pueden acceder.

Asigno el grupo propietario.

#cmd(`sudo chown root:programadores /srv/samba/programadores`)

Configuro los permisos del directorio general.

#cmd(`sudo chmod 750 /srv/samba/programadores`)

Creo las carpetas personales.

#cmd(`sudo mkdir -p /srv/samba/programadores/Iker`)

#cmd(`sudo mkdir -p /srv/samba/programadores/Jon`)

Asigno los propietarios.

#cmd(`sudo chown Iker.Elorrieta:programadores /srv/samba/programadores/Iker`)

#cmd(`sudo chown Jon.Elorrieta:programadores /srv/samba/programadores/Jon`)

Configuro los permisos privados.

#cmd(`sudo chmod 700 /srv/samba/programadores/Iker`)

#cmd(`sudo chmod 700 /srv/samba/programadores/Jon`)

Añado a `smb.conf`:

``` ini
[Programadores]
   path = /srv/samba/programadores
   browseable = yes
   read only = no
   guest ok = no
   valid users = @programadores
```

Los permisos de Linux impiden modificar
el directorio general y las carpetas ajenas.

Cada trabajador puede escribir únicamente
en su carpeta personal.

#foto([Captura 10: Recurso Programadores.])

= Comprobación de Samba

Compruebo que la configuración es válida.

#cmd(`testparm`)

Reinicio el servicio.

#cmd(`sudo systemctl restart smbd`)

Compruebo su estado.

#cmd(`sudo systemctl status smbd`)

#foto([Captura 11: Comprobación de Samba.])

= Pruebas de funcionamiento

== Comprobar los recursos compartidos

Instalo `smbclient` si es necesario.

#cmd(`sudo apt install smbclient`)

Consulto los recursos.

#cmd(`smbclient -L localhost -U Iker.Elorrieta`)

#foto([Captura 12: Lista de recursos compartidos.])

== Comprobar publico

Accedo al recurso con un usuario autorizado.

#cmd(`smbclient //localhost/publico -U Iker.Elorrieta`)

Dentro de `smbclient` ejecuto:

```text
mkdir prueba_iker
ls
exit
```

Compruebo los permisos de la carpeta creada.

#cmd(`ls -ld /srv/samba/publico/prueba_iker`)

#foto([Captura 13: Prueba de escritura en publico.])

== Comprobar Consulta_Documentos_

Accedo al recurso.

#cmd(`smbclient //localhost/Consulta_Documentos_ -U Iker.Elorrieta`)

Intento crear una carpeta.

```text
mkdir prueba
exit
```

El servidor debe rechazar la escritura.

#foto([Captura 14: Prueba de solo lectura.])

== Comprobar Dirección

Pruebo el acceso con la propietaria.

#cmd(`smbclient //localhost/Ainara$ -U Ainara.Elorrieta`)

Después intento acceder con otra usuaria.

#cmd(`smbclient //localhost/Ainara$ -U Naiara.Elorrieta`)

El segundo acceso debe ser rechazado.

#foto([Captura 15: Pruebas de acceso a Dirección.])

== Comprobar Programadores

Pruebo el acceso con un programador.

#cmd(`smbclient //localhost/Programadores -U Iker.Elorrieta`)

Después intento acceder con un usuario
de otro departamento.

#cmd(`smbclient //localhost/Programadores -U Josu.Elorrieta`)

El segundo acceso debe ser rechazado.

#foto([Captura 16: Pruebas del recurso Programadores.])

= Conclusión

En esta práctica he trabajado con Samba
para configurar recursos compartidos en Linux.

He creado usuarios y grupos, asignado
permisos y configurado diferentes recursos.

También he preparado carpetas privadas
y restricciones de acceso según
los departamentos de la empresa.

Finalmente, las pruebas permiten comprobar
si la configuración cumple los requisitos
del enunciado.