# ⚡ INSTALL MAVEN - PASO A PASO (Windows PowerShell)

## 🚀 OPCIÓN MÁS FÁCIL - Usar Chocolatey

Si tienes Chocolatey instalado, ejecuta esto:

```powershell
choco install maven -y
```

Luego cierra PowerShell completamente y reabre.

Verifica con:
```powershell
mvn --version
```

Si ves la versión de Maven → ✅ LISTO!

---

## 📥 INSTALACIÓN MANUAL (Si no tienes Chocolatey)

### Paso 1: Descargar Maven

1. Ve a: https://maven.apache.org/download.cgi
2. Descarga: **apache-maven-3.9.6-bin.zip** (Binary archive)
3. Guarda en tu carpeta de descargas

### Paso 2: Extrae el ZIP

1. Click derecho en apache-maven-3.9.6-bin.zip
2. Selecciona: "Extraer todo..."
3. **Extrae a:** `C:\Program Files\Maven\`

Resultado:
```
C:\Program Files\Maven\apache-maven-3.9.6\
├── bin\
├── conf\
├── lib\
└── ...
```

### Paso 3: Agrega a la variable de entorno PATH

**OPCIÓN A: Usando GUI (MÁS FÁCIL)**

1. Presiona: `Win + R`
2. Escribe: `sysdm.cpl`
3. Presiona: Enter

En la ventana que se abre:

4. Haz click en pestaña: **"Opciones avanzadas"** (o "Advanced")
5. Haz click en botón: **"Variables de entorno"** (Environment Variables)
6. En la sección "Variables del sistema" (System variables):
   - Haz click en: **Nuevo** (New)
   - Nombre de variable: `MAVEN_HOME`
   - Valor de la variable: `C:\Program Files\Maven\apache-maven-3.9.6`
   - Haz click: OK

7. Ahora busca la variable: `Path`
   - Selecciónala
   - Haz click: **Editar** (Edit)
   - Haz click: **Nuevo** (New)
   - Agrega: `%MAVEN_HOME%\bin`
   - Haz click: OK

8. Haz click: OK para cerrar todas las ventanas

**OPCIÓN B: Usando PowerShell (Para expertos)**

Abre PowerShell como Administrador y ejecuta:

```powershell
# Establece MAVEN_HOME
[Environment]::SetEnvironmentVariable("MAVEN_HOME", "C:\Program Files\Maven\apache-maven-3.9.6", "Machine")

# Agrega al PATH
$currentPath = [Environment]::GetEnvironmentVariable("Path", "Machine")
$newPath = $currentPath + ";C:\Program Files\Maven\apache-maven-3.9.6\bin"
[Environment]::SetEnvironmentVariable("Path", $newPath, "Machine")

Write-Host "Maven configurado! Reinicia PowerShell."
```

### Paso 4: Reinicia PowerShell

- **Cierra completamente** PowerShell (todas las ventanas)
- **Reabre** PowerShell

### Paso 5: Verifica la instalación

Ejecuta:
```powershell
mvn --version
```

Deberías ver algo como:
```
Apache Maven 3.9.6
Maven home: C:\Program Files\Maven\apache-maven-3.9.6
Java version: 11.0.x
```

Si ves esto → ✅ **¡MAVEN ESTÁ INSTALADO!**

---

## ✅ AHORA PRUEBA TU PROYECTO

```powershell
cd d:\Demo
mvn clean install
```

---

## 🆘 PROBLEMAS COMUNES

### Problema: "mvn: comando no encontrado"
**Solución:**
- Cierra PowerShell COMPLETAMENTE
- Reabre PowerShell
- Si sigue sin funcionar, reinicia tu computadora

### Problema: "JAVA_HOME no configurado"
**Solución:**
```powershell
# Verifica dónde está Java
where java

# Deberías ver algo como: C:\Program Files\Java\jdk-11.0.x\bin\java.exe

# Entonces configura JAVA_HOME (en PowerShell como Admin):
[Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Java\jdk-11.0.x", "Machine")
```

### Problema: "Acceso denegado"
**Solución:**
- Asegúrate de ejecutar PowerShell **como Administrador**

---

## 📋 CHECKLIST

- [ ] Descargué Maven o instalé con Chocolatey
- [ ] Extraje Maven a C:\Program Files\Maven\ (si instalación manual)
- [ ] Agregué MAVEN_HOME a variables de entorno
- [ ] Agregué %MAVEN_HOME%\bin al PATH
- [ ] Cerré y reabrí PowerShell
- [ ] Ejecuté `mvn --version` y vi la versión
- [ ] Ejecuté `cd d:\Demo && mvn clean install`

---

## 📞 VERIFICACIÓN RÁPIDA

Ejecuta esto para verificar todo:

```powershell
# Verificar Java
java --version

# Verificar Maven
mvn --version

# Ir a tu proyecto
cd d:\Demo

# Construir
mvn clean install
```

Si todo funciona → ✅ **¡LISTO!**

---

**Sigue estos pasos y funcionará!** 🚀

Cualquier duda, pregunta ahora.
