# 📱 Validación de Formulario — Android (Kotlin)

Ejemplo adicional de la **Guía #02: Introducción a Android**  
Materia: **Desarrollo de Software para Móviles**  
Universidad Don Bosco — Facultad de Ingeniería — Escuela de Computación

---

## 📝 Descripción

Aplicación Android nativa desarrollada en **Kotlin** que captura tres datos del
usuario (**Nombre**, **Correo** y **DUI**) mediante `EditText` y valida cada uno
al presionar un botón. Los errores se muestran con `Toast` y el resultado final
aparece en un `TextView` que cambia de color: **verde** si todo es correcto,
**rojo** si hay algún error.

Este ejercicio introduce el concepto de **validación de datos de entrada**,
apoyándose en lo ya visto en la guía (`EditText`, `Button`, `TextView`, `Toast`,
`setOnClickListener`) y agregando dos conceptos nuevos:

- Validación de correo con `android.util.Patterns.EMAIL_ADDRESS`
- Validación de formato con **expresiones regulares** (`Regex`)

---

## 🎯 Enunciado

Desarrollar una aplicación Android que permita al usuario ingresar su **Nombre**,
**Correo** y **DUI**. Al presionar el botón **Validar**, la aplicación debe
verificar que:

1. **Nombre** — no esté vacío.
2. **Correo** — no esté vacío y tenga un formato de correo válido.
3. **DUI** — no esté vacío y cumpla el formato salvadoreño: `########-#`
   (8 dígitos, un guion y un dígito verificador).

Si algún campo falla, se muestra un `Toast` con el mensaje de error y el
resultado en rojo. Si todos los campos son válidos, se muestra un mensaje de
éxito en verde.

---

## 🔄 Flujo de comunicación de la app

```mermaid
flowchart TD
    A[Usuario<br/>escribe y presiona] --> B[activity_main.xml — INTERFAZ<br/>etNombre · etCorreo · etDui<br/>btnValidar · tvResultado]
    B -->|findViewById| C[MainActivity.kt — LÓGICA<br/>Enlaza vistas y escucha el clic<br/>setOnClickListener → validarFormulario]
    C -->|setText / color| B
    C --> D[Validaciones<br/>Nombre vacío · Correo Patterns<br/>DUI Regex ########-#]
    D -->|falla| E[ERROR<br/>Toast + texto rojo]
    D -->|todo correcto| F[ÉXITO<br/>Mensaje verde en tvResultado]

    style E fill:#C62828,color:#fff
    style F fill:#2E7D32,color:#fff
    style B fill:#00695C,color:#fff
    style C fill:#534AB7,color:#fff
```
---

## 📂 Estructura del proyecto

```text
app/
└── src/main/
    ├── java/com/example/.../MainActivity.kt    # Lógica y validaciones
    └── res/
        ├── layout/
        │   └── activity_main.xml               # Interfaz de usuario
        └── values/
            ├── strings.xml                     # Textos y mensajes
            ├── colors.xml                      # Paleta de colores
            └── dimens.xml                      # Dimensiones
```

---

## 🛠️ Requisitos

- Android Studio (Koala o superior)
- JDK 17+
- SDK mínimo: API 23 (Android 6.0)
- Lenguaje: Kotlin

---

## 🚀 Cómo ejecutar

1. Clonar el repositorio:
```bash
   git clone https://github.com/AlexanderSiguenza/ValidacionFormularioAndroid.git
```
2. Abrir el proyecto en **Android Studio**.
3. Esperar a que Gradle sincronice las dependencias.
4. Crear o seleccionar un emulador (AVD) o conectar un dispositivo físico.
5. Presionar **Run ▶ 'app'**.

---

## ✅ Casos de prueba

| Caso                        | Entrada de ejemplo              | Resultado esperado                          |
|-----------------------------|---------------------------------|---------------------------------------------|
| Nombre vacío                | (vacío)                         | Toast: "El nombre no puede estar vacío"     |
| Correo con formato inválido | `juan.correo`                   | Toast: "El correo no tiene un formato válido" |
| DUI mal formado             | `123456789`                     | Toast: "El DUI debe tener el formato 12345678-9" |
| Todos los campos válidos    | `Juan Pérez` / `juan@mail.com` / `12345678-9` | Mensaje verde: "¡Registro válido! Bienvenido/a" |

---

## 🧠 Conceptos que refuerza

- Manejo de eventos con `setOnClickListener`
- Enlace de vistas con `findViewById`
- Uso de recursos: `strings.xml`, `colors.xml`, `dimens.xml`
- Validación de correo con `Patterns.EMAIL_ADDRESS`
- Validación de formato con expresiones regulares (`Regex`)
- Retroalimentación al usuario con `Toast` y cambio de color dinámico

---

## 👤 Autor

**Alexander Siguenza**  
Ejemplo adicional — Guía #02, Desarrollo de Software para Móviles

---

## 📄 Licencia
Uso educativo — Universidad Don Bosco.
