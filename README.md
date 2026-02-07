## Decisiones de Arquitectura

### "Imagina que entra un desarrollador Junior al equipo y te pregunta, ¿por qué desarrollaste la aplicación de esta manera?
¿Qué le responderías basándote en la solución que implementaste?"

R/ contestando lo primero le diria que se desarollo la app con la arquitectura MVVM (modelo vista vista modelo) y una separacion tipo Clean Architecture, porque eso me soluciona el problema de la escalabilidad
de un aplicativo como este que puede crecer, para el modelamiento del dashboard use un feed generico para cada componente, para cumplir el requerimiento de no usar if/else/when, osea se diseño cada feed como
(balanceItem, PromoCarouselItem, transactionItem y si llegaria el caso CriptoItem), hubo un punto de que si fallara la seccion de promociones no mostrara nada si no se ocultara esto lo hice con un random y cuando falla 
no se muestra, y el balance y el historial lo muestra.



https://github.com/user-attachments/assets/af5eb6f6-d882-4aa2-bdf5-b490d4064af0

