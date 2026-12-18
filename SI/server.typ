#set page(paper: "a4", margin: 2cm, numbering: "1")
#set text(font: "Liberation Sans", size: 11pt, lang: "es")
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

#cmd(`sudo adduser Jon`)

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

#image("assets/image-31.png")

Compruebo la pertenencia a los grupos.

#cmd(`id Iker`)

#cmd(`id Ainara`)

#image("assets/image-32.png")
= Contraseñas Samba

Creo las contraseñas necesarias para acceder
a los recursos compartidos.

#cmd(`sudo smbpasswd -a Iker`)

#cmd(`sudo smbpasswd -a Jon`)

#cmd(`sudo smbpasswd -a Josu`)

#cmd(`sudo smbpasswd -a Kepa`)

#cmd(`sudo smbpasswd -a Nerea`)

#cmd(`sudo smbpasswd -a Endika`)

#cmd(`sudo smbpasswd -a Ainara`)

#cmd(`sudo smbpasswd -a Naiara`)

#image("assets/image-33.png")
= Creación de directorios

Creo los directorios que se van a compartir.

#cmd(`sudo mkdir -p /srv/samba/publico`)

#cmd(`sudo mkdir -p /srv/samba/Consulta_Documentos`)

#cmd(`sudo mkdir -p /srv/samba/direccion`)

#cmd(`sudo mkdir -p /srv/samba/programadores`)

Compruebo los directorios.

#cmd(`ls -l /srv/samba`)

#image("assets/image-34.png")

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
#image("assets/image-36.png")
= Recurso Consulta_Documentos

Este recurso permite consultar documentos,
pero no modificarlos.

Configuro el directorio.

#cmd(`sudo chmod 755 /srv/samba/Consulta_Documentos`)

Creo un archivo de prueba.

#cmd(`sudo touch /srv/samba/Consulta_Documentos/calendario.txt`)

Añado el siguiente bloque a `smb.conf`:

``` ini
[consulta_documentos]
   path = /srv/samba/consulta_documentos
   browseable = yes
   read only = yes
   guest ok = no
   valid users = @programadores @disenadores @secretaria @direccion
```

La opción `read only = yes` permite
consultar los documentos sin modificarlos.

#image("assets/image-37.png")

= Carpetas privadas de Dirección

Creo una carpeta personal para cada usuario
del departamento de Dirección.

#cmd(`sudo mkdir -p /srv/samba/direccion/Ainara`)

#cmd(`sudo mkdir -p /srv/samba/direccion/Naiara`)

Asigno cada carpeta a su propietario.

#cmd(`sudo chown Ainara:direccion /srv/samba/direccion/Ainara`)

#cmd(`sudo chown Naiara:direccion /srv/samba/direccion/Naiara`)

Asigno permisos `700`.

#cmd(`sudo chmod 700 /srv/samba/direccion/Ainara`)

#cmd(`sudo chmod 700 /srv/samba/direccion/Naiara`)

Estos permisos permiten el acceso completo
al propietario y bloquean a los demás usuarios.
#image("assets/image-49.png")
Añado los recursos a `smb.conf`:

``` ini
[Ainara$]
   path = /srv/samba/direccion/Ainara
   browseable = no
   read only = no
   guest ok = no
   valid users = Ainara
   create mask = 0600
   directory mask = 0700

[Naiara$]
   path = /srv/samba/direccion/Naiara
   browseable = no
   read only = no
   guest ok = no
   valid users = Naiara
   create mask = 0600
   directory mask = 0700
```

La opción `browseable = no` oculta
los recursos en la exploración de red.

La opción `valid users` limita el acceso
al usuario indicado.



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

#cmd(`sudo chown Iker:programadores /srv/samba/programadores/Iker`)

#cmd(`sudo chown Jon:programadores /srv/samba/programadores/Jon`)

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

#image("assets/image-39.png")
= Comprobación de Samba

Compruebo que la configuración es válida.

#cmd(`testparm`)
#image("assets/image-41.png")
Reinicio el servicio.

#cmd(`sudo systemctl restart smbd`)

Compruebo su estado.

#cmd(`sudo systemctl status smbd`)

#image("assets/image-42.png")

= Pruebas de funcionamiento

== Comprobar los recursos compartidos

Instalo `smbclient` si es necesario.

#cmd(`sudo apt install smbclient`)

Consulto los recursos.

#cmd(`smbclient -L localhost -U Iker`)

#image("assets/image-43.png")

== Comprobar publico

Accedo al recurso con un usuario autorizado.

#cmd(`smbclient //localhost/publico -U Iker`)

Dentro de `smbclient` ejecuto:

```text
mkdir prueba_iker
ls
exit
```
#image("assets/image-44.png")
Compruebo los permisos de la carpeta creada.

#cmd(`ls -ld /srv/samba/publico/prueba_iker`)

#image("assets/image-46.png")

== Comprobar Consulta_Documentos

Accedo al recurso.

#cmd(`smbclient //localhost/Consulta_Documentos -U Iker`)

Intento crear una carpeta.

```text
mkdir prueba
exit
```

El servidor debe rechazar la escritura.

#image("assets/image-47.png")

== Comprobar Dirección

Pruebo el acceso con la propietaria.

#cmd(`smbclient //localhost/Ainara$ -U Ainara`)

Después intento acceder con otra usuaria.

#cmd(`smbclient //localhost/Ainara$ -U Naiara`)

El segundo acceso debe ser rechazado.
#image("assets/image-50.png")

== Comprobar Programadores

Pruebo el acceso con un programador.

#cmd(`smbclient //localhost/Programadores -U Iker`)

Después intento acceder con un usuario
de otro departamento.

#cmd(`smbclient //localhost/Programadores -U Josu`)

El segundo acceso debe ser rechazado.

#image("assets/image-51.png")


// Sección para añadir al final del informe Samba.
// Sustituye los marcadores de capturas por tus imágenes reales.

= Configuración de red y acceso a Samba desde Windows

== Configuración de los adaptadores de red

Para permitir la comunicación entre el equipo físico (Windows) y Ubuntu Server, se configuraron dos adaptadores en VMware:

- *NAT (VMnet8):* conexión del servidor a la red externa.
- *Host-Only (VMnet1):* red privada entre el equipo físico y la máquina virtual.

== Asignación de una dirección IP estática

Se editó el archivo `/etc/netplan/00-installer-config.yaml` para mantener `ens33` con DHCP y asignar a `ens37` la dirección fija `172.16.1.10/24`.

```yaml
# This is the network config written by 'subiquity'
network:
  version: 2
  ethernets:
    ens33:
      dhcp4: true
      dhcp6: true
      match:
        macaddress: 00:0c:29:73:af:8b
      set-name: ens33
    ens37:
      dhcp4: false
      addresses:
        - 172.16.1.10/24
```

Para validar y aplicar la configuración:

```bash
sudo netplan generate
sudo netplan try 
ip -br a
```

La comprobación final mostró:

```text
ens33  UP  192.168.200.131/24
ens37  UP  172.16.1.10/24
```
#image("assets/image-54.png")

La interfaz `ens33` utiliza NAT con DHCP y `ens37` utiliza Host-Only con IP estática.

== Prueba de conectividad desde Windows

Desde CMD en el equipo físico se ejecutó:

```cmd
ping 172.16.1.10
```

#image("assets/image-53.png")

== Acceso a Samba desde el equipo físico

Desde el Explorador de archivos de Windows se accedió a la ruta:

```text
\\172.16.1.10\consulta_documentos
```
#image("assets/image-52.png")
La carpeta compartida se abrió correctamente desde Windows. Esto confirma que el servicio Samba es accesible desde el equipo físico mediante la IP estática del servidor.

== Conclusión

Se ha configurado correctamente una conexión Host-Only entre Windows y Ubuntu Server, manteniendo un adaptador NAT adicional. La conectividad y el acceso a la carpeta compartida `consulta_documentos` se comprobaron satisfactoriamente.

// Capturas recomendadas: VMware VMnet1/VMnet8, archivo Netplan,
// salida de «ip -br a», ping desde Windows y carpeta abierta en el Explorador.
