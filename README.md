<<<<<<< HEAD
# Práctica 12: Herencia, Polimorfismo, Clases Abstractas e Interfaces
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos de entrega

> **Nota:** Esta práctica se puede trabajar en parejas o de manera individual. Si trabajas en pareja, registra también los datos de tu compañero(a) y recuerda que ambos deben subir su archivo `.zip` indicando el nombre de su compañero(a) en `@author` y en este archivo.

- **Nombre completo:** Lopez Perez Luis Angel
- **Número de cuenta:** 324243174
- **Correo institucional:** Luisalp@ciencias.unam.mx
- **Compañero(a) de equipo (si trabajaste en pareja):** NA

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta (`practica12/`):


### 1. Compilación
```bash
javac -d bin src/*.java
```

### 2. Ejecución de pruebas (`PruebaMensajeria`)
```bash
java -cp bin PruebaMensajeria
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber agregado comentarios Javadoc con `@param`, `@return` y `@author` antes de ejecutar el comando.)*
```bash
javadoc -d doc-author-version -author -version src/*.java
```

---

## Evidencia de ejecución

Pega aquí la salida completa de `PruebaMensajeria` en terminal mostrando todas las verificaciones en `[OK]`:

```text
================================================================================
  ICC 2027-1 | VERIFICACION DE PRUEBAS: MENSAJERIA Y FLOTA (PRACTICA 12)
================================================================================

>>> 1.A PROBANDO CLASE BASE ENVIO:
[OK]    [1.1a] Normalizacion de pesoKg (1.0) y tarifaBase (0.0)
[OK]    [1.2a] Costo base tras normalizar == 12.0
[OK]    [1.2b] Costo base normal (2.5 kg, $30.0) == 60.0
[OK]    [1.1b] Estado inicial pendiente (entregado == false)
[OK]    [1.1c] Primera llamada a marcarEntregado() devuelve true
[OK]    [1.1d] Segunda llamada consecutiva a marcarEntregado() devuelve false
[OK]    [1.1e] toString() incluye el codigo ENV-01

>>> 1.B PROBANDO SUBCLASE ENVIOORDINARIO:
[OK]    [1.3a] Entrega en sucursal aplica 15% de descuento (85.0)
[OK]    [1.3b] diasEstimados <= 0 se ajusta a 1
[OK]    [1.3c] Entrega a domicilio conserva costo completo (100.0)
[OK]    [1.3d] toString() antepone [Ordinario]

>>> 1.C PROBANDO SUBCLASE ENVIOEXPRESS:
[OK]    [1.4a] Express sin seguro (5 kg, tarifa 40) == 150.0
[OK]    [1.4b] Paquete de 5 kg permite activar seguro (180.0)
[OK]    [1.4c] Seguro puede desactivarse regresando a 150.0
[OK]    [1.4d] Paquete > 25 kg rechaza seguro (false) y conserva costo 450.0
[OK]    [1.4e] toString() antepone [Express]

>>> 2. PROBANDO CENTROMENSAJERIA (POLIMORFISMO POR HERENCIA):
[OK]    [2.1] Total inicial del corte (ignorando null) == 685.0
[OK]    [2.2a] asegurarExpressPendientes() solo logra asegurar 1 envio (x1)
[OK]    [2.2b] Nuevo total del corte tras asegurar x1 == 715.0
[OK]    [2.2c] EnvioExpress ya entregado no se asegura automaticamente (0)

>>> 3. PROBANDO CLASE ABSTRACTA UNIDADREPARTO Y FLOTA:
[OK]    [3.1a] CamionetaReparto 20.0 km == 200.0 y km <= 0 == 0.0
[OK]    [3.1b] MotoReparto valida cilindrada minima (>= 50 -> 125)
[OK]    [3.1c] MotoReparto 10.0 km == 35.0 y 20.0 km (con bono) == 95.0
[OK]    [3.2] Gasto total de flota en 20.0 km (ignorando null) == 295.0

>>> 4.1 PROBANDO INTERFAZ IMPRIMIBLE EN CENTROMENSAJERIA:
=== Fichas de Sucursal Norte ===
[FICHA ENVIO] [Ordinario] Envio ORD-01 (5.0 kg, costo: $85.0) | Plazo: 4 dias (Sucursal) | Estado: Pendiente
[FICHA ENVIO] [Express] Envio EXP-01 (5.0 kg, costo: $150.0) | Sin seguro | Estado: Pendiente
[FICHA UNIDAD] Camioneta CAM-07 | Conductor: Luis Mora
[FICHA UNIDAD] Moto MOT-03 (150 cc) | Conductor: Ana Ruiz
[OK]    [4.1a] imprimirFichas() imprime y cuenta los 4 elementos no nulos
[OK]    [4.1b] Fichas generadas por Envio y MotoReparto son validas

>>> PRUEBAS PROPIAS (1.5 EnvioInternacional, 2.2 y 4.2 Asegurable):
[OK]    [1.5a] EnvioInternacional calcula costo con gestion e impuesto (242.0)
[OK]    [1.5b] EnvioInternacional normaliza pais e impuesto minimo (0.05 -> 138.6)
[OK]    [2.2d] CentroMensajeria integra EnvioInternacional en el corte (342.0)
[OK]    [4.2a] Suma de coberturas en arreglo Asegurable[] == 140000.0
[OK]    [4.2b] Cobertura individual de EnvioInternacional es 15000.0

================================================================================
  RESUMEN FINAL: 31 de 31 pruebas exitosas.
================================================================================
```

---

## Consideraciones de diseño y análisis de pruebas

### Parte 1.2 (`Envio` --- `probarEnvio`)
- **a)** ¿En qué línea(s) de `probarEnvio()` se invoca por segunda vez `marcarEntregado()` sobre un mismo envío?
  > En la línea 62 (`boolean segundaEntrega = env1.marcarEntregado();`), justo después de haberlo entregado en la línea 61.
- **b)** ¿Por qué debe verificarse que esa segunda llamada devuelva `false`?
  > Para asegurar que un paquete ya entregado no se vuelva a registrar como entregado ni duplique operaciones de cierre.

### Parte 1.3 (`EnvioOrdinario` --- `probarEnvioOrdinario`)
Un compañero propone evitar la llamada a super escribiendo return getTarifaBase() * 0.85; cuando se entregue en sucursal:
- **a)** ¿Qué valor exacto devolvería esa propuesta para e1 en lugar de 85.0?
  > Devolvria 34.0 (40.0 * 0.85), omitiendo el cobro por los 5.0 kg de peso del paquete.
- **b)** ¿En qué línea(s) de `probarEnvioOrdinario()` se detectaría el fallo?
  > En las líneas 77–79, al comparar e1.calcularCosto() contra 85.0.
- **c)** Considerando las validaciones de Envio, ¿podría existir algún envío válido donde esa fórmula errónea coincida con el costo real? Justifica brevemente.
  > No, porque el constructor obliga a que pesoKg > 0 (mínimo 1.0 kg), así que el cargo por peso siempre suma una cantidad positiva.

### Parte 1.4 (EnvioExpress` --- `probarEnvioExpress)
- **a)** ¿En qué línea(s) de probarEnvioExpress() se intenta asegurar el paquete que rebasa los `25.0 kg`?
  > En la línea 112 (`boolean activadoX2 = x2.activarSeguroFragil(true);`), sobre `x2` (`30.0 kg`).
- **b)** ¿Por qué conviene verificar tanto el retorno booleano de `activarSeguroFragil(true)` como que `calcularCosto()` permanezca sin cargo extra?
  > Porque el método podría devolver false y aun así activar el seguro internamente y sumar los $30.0 extra por error

### Parte 1.5 (`EnvioInternacional` --- Consideraciones de diseño)
Explica tus decisiones para modelar los paquetes internacionales: ¿utilizaste herencia (y respecto a qué clase) o no, y por qué?, ¿qué datos adicionales incluiste y qué reglas particulares definiste para considerar válido el estado de un objeto?
> Heredé de `Envio` (`extends Envio implements Asegurable`) para reutilizar atributos, validaciones y Imprimible. Agregué paisDestino (default "EXTRANJERO-GENERAL" si viene vacío) e impuestoAduanal (mínimo 0.05 o 5%).

### Parte 2.2 (`CentroMensajeria` --- `probarCentroMensajeria`)
Supón que en `asegurarExpressPendientes()` alguien convierte directamente cada elemento no nulo con `(EnvioExpress) envios[i]` sin verificar antes su tipo:
- **a)** ¿Ese cambio provocaría un error de compilación o de ejecución al correr `probarCentroMensajeria()`?
  > Provocaría un error en tiempo de ejecución (`java.lang.ClassCastException`).
- **b)** ¿En qué elemento del arreglo de prueba fallaría?
  > En el primer elemento , que es e1 (un `EnvioOrdinario`).
- **c)** ¿Por qué en `calcularTotalEnvios()` no se necesita usar `instanceof` ni hacer una conversión (*cast*)?
  > Porque calcularCosto() existe en Envio y se sobrescribe en las subclases, resolviéndose dinámicamente por polimorfismo.

### Parte 3.3 (`UnidadReparto` --- Experimento de error con clase abstracta)
- **a)** ¿Por qué conviene declarar `UnidadReparto` como `abstract` y qué implicaría en el dominio si se dejara como una clase concreta?
>Porque no existen unidades de reparto genéricas sin tipo específico; dejarla concreta permitiría crear vehículos sin fórmula real de costo.
- **b)** Reporte del experimento intentando crear directamente `new UnidadReparto(...)` en 
`PruebaMensajeria.java` *(recuerda dejar comentada la instrucción en el código antes de entregar)*:
  - **Tipo de error:** Compilación
  - **Código propuesto:**
    ```java
  >UnidadReparto u = new UnidadReparto("UNI-01", "Test");
    ```
  - **Mensaje mostrado en consola:**
    ```text
    >error: UnidadReparto is abstract; cannot be instantiated
    ```

### Parte 4.1 (`Imprimible` --- `probarImprimibles`)
- **a)** ¿Qué tipos de objetos del sistema se pueden agregar en un arreglo de tipo `Imprimible[]`?
  > Instancias de `Envio`, `EnvioOrdinario`, `EnvioExpress`, `EnvioInternacional`, `CamionetaReparto`, `MotoReparto` y `null`.
- **b)** ¿En qué método y línea(s) de `PruebaMensajeria.java` se prueba esto?
  > En probarImprimibles(), en la línea 202 
- **c)** Si dentro de `imprimirFichas(Imprimible[] elementos)` alguien escribiera `elementos[i].calcularCosto()` argumentando que en el arreglo hay envíos, ¿qué ocurriría al compilar y por qué?
  > Marca error de compilación.
---

## Comentarios adicionales

Agrega aquí cualquier observación sobre el desarrollo de la práctica (decisiones de diseño en `EnvioInternacional` o `Asegurable`, dificultades encontradas, etc.).
> [Escribe aquí tus comentarios]
=======
Practicas de ICC
Repositorio con las practicas de la materia Introduccion a Ciencias de la Computacion.
Autor: Luis Angel López Perez
>>>>>>> 58f852808874c4ca35da2d254bdac85a0f243ade
