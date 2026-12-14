# Inspector HTTP

## Ejecución pruebas y capturas

**URL mal escrita**
```text
Introduce una URL: 
www.google.es
URL mal escrita. Recuerda añadir el prefijo http:// o https://

Process finished with exit code 0
```
![URLMalEscrita](img/URL_Mal.png)

**URL bien escrita**
```text
Introduce una URL: 
https://google.es
El código se ejecutó con éxito
Código: 200
Carácteres: 90849

Process finished with exit code 0
```
![URLBienEscrita](img/URL_Bien.png)
![PaginaHTML](img/Pagina_HTML.png)

**Error 404, no existente**

![No_Existe](img/No_Existe.png)

**Servidor con un mayor tiempo de espera**
```text
Introduce una URL: 
https://httpbin.org/delay/6
El servidor tarda más de lo esperado
```
![Servidor_Delay](img/Delay.png)

## Declaración uso de IA

- Herramienta: **Gemini**
- Problema: Petición, error pointException
- Solución: Meter dentro del try-catch la petición
