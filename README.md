# DenunciaTax

[Español](README.es.md)

A small Java console program that simulates reporting taxi drivers for misconduct, seen from three
roles: passenger, fleet owner and driver. It is a simple exercise from January 2023, about 800 lines
with no libraries. The program itself is in Spanish.

## Example

A passenger reports a taxi, then its driver logs in and reads the report. This is an excerpt of a
real run with made-up data; `>` marks what was typed, and `...` a cut.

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

## What each role can do

- **Passenger**: report a plate with a reason, optional details and a date.
- **Fleet owner**: register taxis (plate and driver name), see the reports for one taxi or for the
  whole fleet, and send a message to a driver.
- **Driver**: see the reports received and the last message from the owner.

There are no accounts: owners enter with the fleet name and drivers with the plate.

## Run it

You need a JDK, version 11 or later (tested with 17).

```
git clone https://github.com/santig005/DenunciaTax.git
cd DenunciaTax
javac -encoding UTF-8 -d out src/*.java
java -cp out Principal
```

Start as an owner (option 2) and register at least one taxi. Passengers can only report registered
plates, and drivers can only log in with one.

## How it works

Fleets, taxis and reports live in memory, in nested lists: each `Propietario` (owner) has `Taxi`
objects, and each taxi has its `Denuncia` (report) objects. Registrations, reports and messages are also appended to
`persistencia.txt`, created in the folder you run the program from.

| File in `src/` | Role |
| --- | --- |
| `Principal` | Entry point and user menu |
| `Entradas` | Menus and input validation |
| `Propietario`, `Taxi`, `Denuncia` | The three entities and their screens |
| `Procesamiento` | Searches by plate and by fleet |
| `Salidas` | Printed reports |
| `Persistencia` | Writes the log |

## Test

One scripted session goes through the three roles, including invalid options and an unregistered
plate, and its output is compared with the expected one. GitHub Actions runs it on every push. From
Bash, after compiling:

```
java -Dfile.encoding=UTF-8 -cp out Principal < tests/session.txt | diff --strip-trailing-cr tests/expected.txt -
```

## Limitations

- `persistencia.txt` is only a log: the program never reads it, so data is lost on exit.
- No passwords. Anyone who knows a fleet name or a plate can enter.
- Plates and dates are free text. The same plate can be registered twice, and only the first is found.
- A driver keeps only the latest message.
- Menus call each other instead of looping, and the owner menu code is duplicated.
- Closing the input (Ctrl+D or Ctrl+Z) ends the program with an error trace.
