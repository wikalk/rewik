# Rewik — plan de desarrollo personal

Fork de [REau](https://github.com/Murkiriel/reau), conservando licencia AGPL-3.0 y créditos de origen.

## Primer cambio (esta rama)
- Control térmico de la proyección en tiempo real; recuperación tras 30 segundos de enfriamiento continuo.
- Reutilización del bitrate reducido de REau durante la limitación térmica, sin cambiar resolución ni recrear el encoder.
- Pruebas unitarias del limitador y de su integración con el gobernador.

## Pendientes (no implementados)
- Identificador Android independiente, firma, icono, identidad visual y revisión de enlaces de actualización; no instalar un APK de esta rama sobre REau original.
- Monitor de rendimiento (FPS reales, estado térmico, batería, latencia y errores de enlace).
- Medir consumo y estabilidad en el Samsung y Tripper Dash antes de modificar el códec o elevar el límite.
- Perfiles Eco y Equilibrado: conservar los límites validados de origen (4/2 y 6/3 FPS); no habilitar FPS superiores para conducción. Ensayos de FPS únicamente en banco, con la moto estacionada.
- Historial local de rutas con permiso explícito, opción de borrado/exportación y sin subir ubicaciones.
- Registro de mantenimiento, combustible, gastos, panel GPS y configuración del joystick.
- Centro multimedia: música y podcasts compatibles; vídeo local solo con un enclavamiento de estacionamiento fiable y bloqueo ante pérdida de señal. El GPS por sí solo no acredita estacionamiento.
- Netflix y otros servicios DRM: no implementados; no se eludirán protecciones ni restricciones de conducción.

## Validación
Ejecutar `./gradlew :app:testDebugUnitTest :app:lintDebug`, inspeccionar CI y medir en banco antes de probar en la moto. Comparar con el REau original bajo condiciones iguales: temperatura ambiente, duración, brillo, carga, ruta y conexión. No se garantiza reducción térmica ni mayor fluidez hasta medirlas.

No es una aplicación oficial de Royal Enfield o Google.
