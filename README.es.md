# DenunciaTax

[English](README.md)

Un pequeño programa de consola en Java que simula las denuncias por faltas de taxistas desde tres
perfiles: pasajero, propietario de flota y taxista. Es un ejercicio sencillo de enero de 2023, de unas
800 líneas y sin librerías.

La idea parte de un problema de la ciudad: las faltas que cometen algunos taxistas al prestar el
servicio. Con las denuncias se busca que prestar un buen servicio tenga más importancia para ellos.

## Ejemplo

Un pasajero denuncia un taxi y luego el taxista entra y lee la denuncia. Es un fragmento de una
ejecución real con datos inventados; `>` marca lo que se escribió y `...`, un corte.

```text
> 1
Bienvenido a DenunciaTax, ingrese los datos de su denuncia
Placa que quiere denunciar:
> ABC123
Motivo de denuncia:
1. Mal trato
2. Exceso de tarifa
3. Mala conducta
4. Mala conduccion
5. Otro
> dos
Opcion no valida, escriba un numero del 1 al 5:
> 2
Mas detalles si lo desea:
> Cobro el doble
Fecha en que ocurrio:
> 14/01/2023
La placa denunciada es: ABC123
El motivo es: Exceso de tarifa
La descripcion es: Cobro el doble
El momento fue: 14/01/2023
Desea registrar la denuncia?
1. Si
2. Volver a crear una Denuncia
3. No quiero crear Denuncia
> 1
Denuncia registrada con éxito
...
> 3
Escriba la placa del taxi
> ABC123
Bienvenid@ señor(a) Ana Prueba a Denuncia Tax
Que desea hacer?
1. Ver denuncias recibidas
2. Ver mensaje de Flota Demo
3. Regresar a menu de Usuarios
> 1
Usted cuenta con 1 denuncia(s):

Denuncia numero 1:
La placa denunciada es: ABC123
El motivo es: Exceso de tarifa
La descripcion es: Cobro el doble
El momento fue: 14/01/2023
```

## Qué puede hacer cada perfil

- **Pasajero**: denunciar una placa con un motivo, detalles opcionales y una fecha.
- **Propietario**: registrar taxis (placa y nombre del conductor), ver las denuncias de un taxi o de
  toda la flota y enviar un mensaje a un taxista.
- **Taxista**: ver las denuncias recibidas y el último mensaje del propietario.

No hay cuentas: el propietario entra con el nombre de la flota y el taxista, con la placa.

## Cómo ejecutarlo

Necesitas un JDK, versión 11 o posterior (probado con la 17).

```
git clone https://github.com/santig005/DenunciaTax.git
cd DenunciaTax
javac -encoding UTF-8 -d out src/*.java
java -cp out Principal
```

Empieza como propietario (opción 2) y registra al menos un taxi. Los pasajeros solo pueden denunciar
placas registradas, y los taxistas solo pueden entrar con una de ellas.

## Cómo funciona

Las flotas, los taxis y las denuncias viven en memoria, en listas anidadas: cada `Propietario` tiene
objetos `Taxi`, y cada taxi tiene sus objetos `Denuncia`. Los registros, las denuncias y los mensajes se añaden también a
`persistencia.txt`, que se crea en la carpeta desde la que ejecutas el programa.

| Archivo en `src/` | Función |
| --- | --- |
| `Principal` | Punto de entrada y menú de usuarios |
| `Entradas` | Menús y validación de entradas |
| `Propietario`, `Taxi`, `Denuncia` | Las tres entidades y sus pantallas |
| `Procesamiento` | Búsquedas por placa y por flota |
| `Salidas` | Informes en pantalla |
| `Persistencia` | Escribe el registro |

## Prueba

Una sesión con entradas predefinidas recorre los tres perfiles, con opciones no válidas y una placa
sin registrar, y su salida se compara con la esperada. GitHub Actions la ejecuta en cada push. Desde
Bash, después de compilar:

```
java -Dfile.encoding=UTF-8 -cp out Principal < tests/session.txt | diff --strip-trailing-cr tests/expected.txt -
```

## Limitaciones

- `persistencia.txt` es solo un registro: el programa nunca lo lee, así que los datos se pierden al salir.
- No hay contraseñas. Cualquiera que sepa el nombre de una flota o una placa puede entrar.
- Las placas y las fechas son texto libre. Se puede registrar dos veces la misma placa y solo se
  encuentra la primera.
- El taxista solo conserva el último mensaje.
- Los menús se llaman entre sí en lugar de usar un ciclo, y el código del menú de propietario está duplicado.
- Cerrar la entrada (Ctrl+D o Ctrl+Z) termina el programa con una traza de error.
