<h1>DESAFIO CONVERSOR DE MONEDAS</h1>
<br>
En este sistema el usuario puede elegir 1 de 6 opciones de conversión de monedas, y después de ingresar el monto que desea convertir, el sistema le entrega el resultado de forma clara.
<br>
<h2>1er Paso: Elegir opción de menú y monto a convertir</h2>
<h3>Función</h3>
Al momento de iniciar el sistema, aparecerá el menú de opciones, el cual indicara cuales son las opciones posibles de conversión de monedas, y el usuario debera elejir cual prefiere utilizar, y una vez elegida la opcion deseada, ingresar el monto a convertir.  Dentro del codigo esto se visualiza desde el inicio del archivo Principal.java el cual inicia con el establecimiento de las variables de ingreso, para la funcion de Scanner, ademas de los Strings que almacenaran las monedas elegidas y la variable double para el monto que se quiera convertir.

<h2>2do Paso: Envio de datos</h2>
<h3>Función</h3>
Una vez el usuario elije la opcion del menu que prefiera, el sistema procedera a enviar las variables indicadas segun la decalaracion switch(), segun el primer ingreso hecho por el usuario, y estas variables seran enviadas a la clase ConversorDeMonedas.java para que sean usadas por el API y obtener el json y resultados solicitados.

<h2>3er Paso: Proceso de conversion de monedas</h2>
<h3>Funcion</h3>
La clase ConversorDeMonedas.java recibe los datos de la clase principal y los utiliza para crear la direccion necesaria para usar la API y obtener el json de datos solicitados.  Una vez obtenido de forma exitosa, este es guardado en una variable y de esta se obtiene el valor ya convertido desde la API de Exchange Rate, es almacenada en un double y se imprime un mensaje donde se entrega la respuesta a la solicitud del usuario.
