# QuintoLote
# Nombre: Jasso Jiménez Sergio Itan
# Numero de cuenta: 324316348

Quinto Lote de Ejercicios

389. Find the Differe
La idea del codigo es contar cuántas veces aparece cada letra en t y restar las apariciones en s. La letra que quede con diferencia 1 es la que sobra. Para eso declara 26 contadores, uno por letra, usando nombres como a, b, ..., z, y sContador/tContador para no chocar con el parámetro s ni con t. Primero recorre t con un switch que incrementa el contador de cada letra, luego recorre s con otro switch que lo decrementa. Al final revisa uno por uno cuál contador quedó en 1 y devuelve esa letra; si ninguno, devuelve un espacio.
     
392. Is Subsequence
Usa dos índices, i para recorrer s y j para recorrer t, ambos empezando en 0. Mientras no se salga de ninguna de las dos cadenas, compara s.charAt(i) con t.charAt(j): si son iguales, avanza i porque encontraste el carácter que buscabas en s. Siempre avanza j para seguir revisando t. Al final, si i llegó al largo de s, significa que encontraste todos sus caracteres en orden y devuelve true; si no, devuelve false.
     
401. Binary Watch
El codigo recorre todas las horas válidas con h de 0 a 11 y todos los minutos con m de 0 a 59. Para cada combinación calcula cuántos bits en 1 tiene h y cuántos tiene m con Integer.bitCount, y si la suma es igual a turnedOn, agrega la hora formateada con String.format("%d:%02d", h, m), donde %02d asegura que los minutos tengan dos dígitos. Al final devuelve la lista con todas las horas válidas.
     
405. Convert a Number to Hexadecimal
Primero pone el caso num == 0 devolviendo "0" directamente. Luego pasa num a long en n para evitar problemas con el signo. Si n es negativo, le suma 4294967296L (que es 2³²), convirtiéndolo al equivalente sin signo de 32 bits, tal como pide el problema. Después, mientras n > 0, saca el residuo de dividir entre 16 con n % 16, lo convierte a carácter con el método auxiliar letra (que devuelve 'a' a 'f' para 10 a 15 y el dígito correspondiente para 0 a 9), lo agrega al StringBuilder y divide n = n / 16 para seguir con el siguiente dígito. Al final invierte el StringBuilder con reverse() porque los dígitos se generaron de menos a más significativo, y devuelve el string. 

409. Longest Palindrome
Primero cuenta cuántas veces aparece cada letra usando un HashMap con getOrDefault(c, 0) + 1. Luego recorre los conteos: por cada letra suma conteo - (conteo % 2), que es la parte par del conteo, si es par, suma todo, si es impar, suma el conteo menos 1, descartando una letra. Si alguna letra tiene conteo impar, marca hayImpar = true. Al final, si hubo al menos una impar, suma 1 al resultado, porque esa letra sobrante puede ir al centro del palíndromo. Devuelve el total.
    
412. Fizz Buzz
Recorre con i desde 1 hasta n y en cada iteración decide qué agregar a resultado, si i es divisible entre 3 y entre 5 agrega "FizzBuzz", si solo es divisible entre 3 agrega "Fizz", si solo es divisible entre 5 agrega "Buzz", y si no cumple ninguna agrega el número como string con "" + i. Al final devuelve la lista completa.
     
414 El tercer numero maximo
Ordena nums con Arrays.sort, inicializa distintos = 1  y recorre desde nums.length - 2 hacia atrás. Cada vez que nums[i] es distinto de nums[i + 1] incrementa distintos, y si llega a 3 devuelve nums[i]. Si el ciclo termina sin encontrar tres valores distintos, devuelve nums[nums.length - 1], que es el máximo.

415. Add Strings
Usa un StringBuilder llamado resultado, un índice i que empieza al final de num1, un índice j al final de num2, y un acarreo que empieza en 0. El while continúa mientras queden dígitos en num1 o en num2, o mientras haya acarreo pendiente. En cada iteración suma empieza valiendo el acarreo, le suma el dígito de num1 si i >= 0  y el de num2 si j >= 0. Agrega a resultado el dígito suma % 10 y actualiza acarreo = suma / 10. Al terminar invierte el StringBuilder con reverse() porque los dígitos se agregaron de derecha a izquierda, y devuelve el string.
     
485 Max Consecutive Ones
Usa max para guardar el record y contador para la racha actual, ambos empiezan en 0. Recorre con i, si nums[i] == 1 incrementa contador y, si esa racha supera a max, actualiza max = contador. Si el elemento no es 1, reinicia contador = 0. Al final devuelve max.

1480 Running Sum of 1d Array
Crea un arreglo salida del mismo tamaño que nums, un índice i que empieza en 0 y una variable suma que empieza en 0. Mientras i < nums.length, suma el elemento actual a suma con suma = suma + nums[i], guarda ese valor en salida[i] y avanza i++. Al final devuelve salida, donde cada posición contiene la suma de todos los elementos de nums desde el inicio hasta esa posición.
