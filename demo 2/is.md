A continuación te presento un cuestionario estructurado para entrevistar a tu hermana (ingeniera mecatrónica) y extraer el conocimiento necesario para construir un sistema experto de **diagnóstico de fallas en motores eléctricos**. El objetivo es capturar su razonamiento heurístico, los síntomas que observa y las reglas de decisión que aplica en la práctica.

---

## Cuestionario para la entrevista de elicitación de conocimiento

**Tema:** Diagnóstico de fallas en motores eléctricos  
**Perfil del experto:** Ingeniera mecatrónica con experiencia en mantenimiento y diagnóstico de sistemas electromecánicos.

**Instrucciones para el entrevistador:**
- No leer las preguntas como un interrogatorio; usarlas como guía flexible.
- Pedir ejemplos concretos y, cuando sea posible, que dibuje diagramas de flujo.
- Anotar textualmente las frases que suenen a reglas: *“Si pasa A y B, entonces casi siempre es C”*.
- Profundizar en los *porqués* y en los *umbrales numéricos* (temperaturas, vibraciones, corrientes).

---

### 1. Contexto y experiencia general

1. **¿Qué tipos de motores eléctricos has diagnosticado con más frecuencia?** (inducción jaula de ardilla, DC, brushless, paso a paso, etc.)  
   *Objetivo: acotar el alcance del sistema experto.*

2. **¿En qué tipo de aplicaciones sueles trabajar?** (bombas, ventiladores, bandas transportadoras, robots, etc.)  
   *Objetivo: conocer el entorno y los síntomas típicos.*

3. **Cuéntame el caso más difícil de diagnóstico de motor que hayas tenido. ¿Qué pasó y cómo lo resolviste?**  
   *Objetivo: obtener una historia rica en detalles y heurísticas.*

---

### 2. Observación y recolección de síntomas

4. **Cuando un motor falla o se comporta de forma anómala, ¿cuáles son los primeros síntomas que sueles notar?**  
   *Ejemplos: ruido, vibración, olor a quemado, sobrecalentamiento, corriente alta, arranque difícil, etc.*

5. **¿Qué herramientas o instrumentos usas para medir esos síntomas?** (multímetro, pinza amperimétrica, termómetro infrarrojo, analizador de vibraciones, etc.)  
   *Objetivo: saber qué datos de entrada puede recibir el sistema experto.*

6. **¿Qué valores o umbrales consideras “normales” y cuáles te hacen encender las alarmas?**  
   *Ejemplo: temperatura de carcasa, corriente de fase, nivel de vibración en mm/s, resistencia de aislamiento.*

---

### 3. Razonamiento heurístico y diferenciación de fallas

7. **Si el motor está muy caliente pero la corriente eléctrica es normal, ¿hacia dónde orientas tu diagnóstico?**  
   *Objetivo: elicitar la regla que relaciona temperatura y corriente.*

8. **Si la corriente es alta pero la temperatura es estable, ¿qué causas consideras primero?**  
   *Objetivo: capturar la lógica de sobrecarga mecánica vs. falla eléctrica.*

9. **¿Cómo diferencias entre un problema de rodamientos (mecánico) y un problema de bobinado (eléctrico) solo con los síntomas?**  
   *Pedir señales específicas: ruido, vibración, olor, comportamiento de la corriente.*

10. **¿Qué combinación de síntomas te hace decir “esto es claramente un problema de aislamiento” y no perder tiempo revisando lo mecánico?**  
    *Objetivo: obtener reglas de producción del tipo IF-THEN.*

11. **¿Qué señales te indican que el problema es del arranque (capacitor, estrella-triángulo, variador) y no del motor en sí?**  

---

### 4. Reglas de decisión y priorización

12. **Ante una parada súbita del motor, ¿cuál es tu secuencia de verificación paso a paso?**  
    *Pedir que lo describa como un árbol de decisión.*

13. **¿Qué es lo primero que revisas y qué descartas de inmediato?**  
    *Objetivo: conocer la priorización y los “atajos” de la experta.*

14. **¿Existe algún síntoma que, si aparece, te haga detener la máquina inmediatamente sin más pruebas?**  
    *Ejemplo: olor a quemado, humo, ruido metálico fuerte.*

15. **¿Qué revisión o prueba consideras una pérdida de tiempo en la mayoría de los casos?**  
    *Objetivo: identificar falsos caminos y evitar que el sistema experto los sugiera.*

---

### 5. Casos específicos y umbrales

16. **Para un motor de inducción trifásico, ¿qué valor de resistencia de aislamiento consideras mínimo aceptable? ¿Y qué valor te indica falla inminente?**  
    *Pedir valores en Mohm y condiciones de medición.*

17. **¿Cómo interpretas un desbalance de corriente entre fases? ¿Qué porcentaje te parece crítico?**  

18. **¿Qué patrón de vibración o ruido asocias con: (a) rodamiento desgastado, (b) desalineación, (c) holgura mecánica, (d) falla de una fase?**  

19. **Si el motor tiene un variador de frecuencia (VFD), ¿cómo cambia tu diagnóstico? ¿Qué fallas son más comunes en ese contexto?**  

---

### 6. Cierre y validación

20. **Si tuvieras que resumir en 5 reglas de oro tu proceso de diagnóstico de motores, ¿cuáles serían?**  
    *Objetivo: obtener las reglas heurísticas más importantes para el sistema experto.*

21. **¿Hay algún caso en el que los síntomas sean engañosos y la causa real sea otra? Cuéntame un ejemplo.**  
    *Objetivo: capturar excepciones y matices.*

22. **¿Qué información adicional te gustaría tener a mano (datos de placa, histórico de mantenimiento, condiciones ambientales) para diagnosticar mejor?**  

---

### Recomendaciones finales para la entrevista

- **Graba la entrevista** (con permiso) para no perder detalles.
- **Pide que dibuje** el diagrama de flujo de su diagnóstico; luego úsalo para diseñar las reglas IF-THEN.
- **Anota las frases textuales** que suenen a regla: “Si el motor zumba pero no arranca, casi siempre es el capacitor”.
- **Al terminar**, repite un resumen de las reglas que entendiste y pídele que corrija o complete.

Con este cuestionario obtendrás suficiente material para construir la base de conocimientos de tu sistema experto. Si luego necesitas ayuda para convertir las respuestas en reglas de producción o en un árbol de decisión, puedo ayudarte a estructurarlo. ¡Éxitos con el proyecto!