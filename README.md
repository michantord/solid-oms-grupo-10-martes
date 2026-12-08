
# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 10 (martes)
- Integrantes:
  - Juan Feijoo Arpi
  - Fernando Galindo Garrido
  - Michelle Reyes Delgado

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       |OrderService contiene la lógica de generación de facturas.|Se trasladó esta responsabilidad a InvoiceGenerator.|El formato de las facturas puede cambiar sin modificar OrderService.|
| OCP       |DiscountCalculator decidía el porcentaje con una cadena if/else por tipo de cliente; cada descuento nuevo obligaba a modificar y volver a probar el mismo método de cálculo.|Se creó la abstracción DiscountPolicy (apply) con la implementación PercentageDiscount. DiscountCalculator solo busca la política registrada para el tipo de cliente y le delega el cálculo; si no hay política registrada no aplica descuento (OTHER). Las políticas se registran en DiscountPolicies. El descuento VIP del 20 % se añadió con una sola línea de registro, sin modificar DiscountCalculator (test/VipDiscountTest).|Una política nueva se incorpora registrándola (o creando otra implementación de DiscountPolicy) sin tocar DiscountCalculator, lo que reduce el riesgo de regresiones en REGULAR, PREMIUM y OTHER.|
| LSP       |El contrato de Payment.pay() decía «devuelve el monto en su totalidad», pero DeferredPayment devolvía 0: el contrato era incorrecto y la subclase no era sustituible. OrderService lo ocultaba con `instanceof DeferredPayment` (asignaba 0 sin llamar a pay()), un tratamiento especial por tipo concreto.|Se corrigió el contrato, sin cambiar la regla de negocio: pay(amount) exige amount > 0 y garantiza 0 <= cobrado <= amount; 0 significa pago diferido (el saldo queda pendiente). Se hace cumplir en `Payment.pay()` (final, valida pre y postcondición) y cada modalidad solo implementa `collectNow()`: CreditCardPayment cobra el total, DeferredPayment cobra 0. OrderService elimina el `instanceof` y llama siempre a `payment.pay(amount)` (test/LspPaymentTest).|Cualquier Payment es sustituible: OrderService confía en el contrato sin conocer el tipo concreto, una modalidad nueva (p. ej. anticipo parcial) no requiere tocar OrderService y una implementación que cobre de más se detecta de inmediato.|
| ISP       |NotificationService agrupaba sendEmail(), sendSMS() y sendPush(); EmailNotification lanzaba UnsupportedOperationException en SMS y push, y la confirmación de pedidos dependía de dos canales que no usa.|Se reemplazó por la interfaz cohesiva EmailNotifier (solo sendEmail()). EmailNotification implementa únicamente EmailNotifier y OrderNotifier, el consumidor de confirmaciones, depende solo de ella. Las interfaces de SMS y push se crearán cuando exista un canal que las implemente.|Ningún componente implementa ni depende de operaciones que no usa; los cambios en otros canales no afectan a la confirmación por correo ni a EmailNotification.|
| DIP       |OrderService (alto nivel) creaba y dependía directamente de MemoryOrderRepository (detalle de almacenamiento); cambiar el almacenamiento obligaba a modificar la lógica de pedidos.|Se creó la abstracción OrderRepository (save, find; find devuelve null si no existe). MemoryOrderRepository la implementa y OrderService la recibe por constructor. Main actúa como punto de composición. Se comprobó la sustitución con ListOrderRepository (test/RepositorySubstitutionTest) sin modificar OrderService.|El mecanismo de almacenamiento puede cambiarse sin tocar la lógica de negocio y OrderService puede probarse con repositorios alternativos o dobles de prueba.|

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido (10000 → 10000 / 0) con factura y notificación | PASS |
| Contrato de Payment (LspPaymentTest) | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | PASS |

## 5. Conclusión grupal

La mejora más significativa fue que la lógica estable dejó de depender de
detalles concretos y pasó a depender de abstracciones pequeñas.
DiscountCalculator delega en DiscountPolicy, por lo que el descuento VIP se
incorporó con una sola línea de registro, sin tocar el cálculo. OrderService
recibe un OrderRepository desde el exterior, de modo que el almacenamiento se
sustituyó en las pruebas sin modificar el procesamiento de pedidos. Junto con
la separación de facturación y notificación, cada cambio previsible queda
localizado en una sola clase y las ocho pruebas originales siguen pasando sin
alterar sus resultados esperados.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
