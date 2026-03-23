# Prueba Técnica BackEnd - **OrdenarisRiskEngine**

## Descripción
* Este componente es un motor de evaluación de riesgo crediticio modular y extensible. Permite que cada regla de negocio sea un componente independiente, que se puede agregar o quitar sin afectar el núcleo del sistema.


## Cómo Ejecutar
1. Clonar el repositorio.
2. Contar con Java 21 y Maven.
3. Ejecutar ./mvnw spring-boot:run.
4. Enviar un POST a /riesgo/evaluar con el JSON de la solicitud.
5. Se ejecutan en orden de Id de empresa como se lista acontinuacion: 
* * `Deuda activa`	          | _"123_ABC_1"_ 	   
* * `Alta solicitud vs ventas`| _"...2"_ 	    
* * `Empresa nueva`           | _"...3"_ 	    
* * `Demanda legal`           | _"...4"_ 	    
* * `Historial excelente`     | _"...5"_ 	    
* * `Producto estricto`       | _"...6"_ 	    


### Request de ejemplo
~~~ json
{
  "empresaId": "123_ABC_5",
  "montoSolicitado": 500000,
  "producto": "LINEA_OPERATIVA",
  "fechaSolicitud": "2026-03-21"
} 
~~~
### Response de ejemplo
~~~ json
{
    "nivel_riesgo": "BAJO",
    "reglas_evaluadas": [
        {
            "nombre": "Historial Excelente",
            "activa": true,
            "mensaje": "Pagos en orden y sin refinanciamiento"
        }
    ],
    "motivo": "Evaluación completada basada en 1 reglas."
}
~~~



---
## Estructura del Proyecto
* **_models/:_**   Clases de dominio y enums (Solicitud, Resultado, datos).
* **_providers/:_**   Interfaces que definen el contrato para obtener datos contables, legales y de historial.
* **_engine/:_**   Motor de evaluación (OrdenarisRiskEngine).
* **_rules/:_**   Implementaciones individuales de las reglas requeridas.
* **_controller/:_**   API REST para exponer el motor. 
* **_OrdenarisRiskEngine_**   Clase principal de Spring Boot

 
---
 
## Supuestos y limitaciones
* Prioridad de Reglas: Las reglas de "Rechazo" (como Deuda Activa) se ejecutan primero (fail-fast) para optimizar el procesamiento.
* Persistencia: Esta implementación no incluye base de datos; los proveedores de datos deben ser implementados mediante servicios REST o MockServices( archivo json en directorio).
* Cálculo de Riesgo: Se asume un riesgo base de BAJO que aumenta o disminuye según las reglas.
* Los datos de empresa (contables, legales, historial) son simulados mediante implementaciones mock.
* Se asume que los datos proporcionados son válidos y completos.
* Las reglas se ejecutan de manera secuencial.
* No se maneja concurrencia ni alto volumen de solicitudes.
* No se incluye autenticación ni seguridad.









 
 