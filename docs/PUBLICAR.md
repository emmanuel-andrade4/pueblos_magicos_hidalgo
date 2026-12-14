# Publicar el APK gratis: Uptodown, APKPure y GitHub Releases

Revisado el **14/12/2026**. Las tiendas cambian sus reglas: antes de enviar, confirma en cada consola.

## ⚠️ Lee esto primero (dos noticias importantes)

**Regla de este proyecto: solo canales que no cobran.**

### Estado final (14/12/2026)

| Canal | ¿Gratis? | Estado |
|---|---|---|
| GitHub Releases | ✅ Sí (repositorio público) | ✅ **Publicado**: https://github.com/emmanuel-andrade4/pueblos_magicos_hidalgo/releases/tag/v1.0.0 |
| Uptodown | ✅ Sí, confirmado en su consola | ⏳ **Enviado a revisión** el 14/12/2026 |
| APKPure | ✅ No pidió pago | ⚠️ **No publicado**: app creada y APK verificado, pero la consola no permitió guardar la ficha ni publicar (botones desactivados en Opera y en Edge). Queda como «Unpublished». Se decidió no continuar. |
| ~~Aptoide Connect~~ | ❌ No: 69 USD/69 EUR al año para apps que no están en Google Play | **Descartado** |

Se decidió mantener **dos canales**: GitHub Releases y Uptodown, con el mismo APK, paquete, versión y llave.

1. **Por qué se descartó Aptoide.** Su documentación dice que, para apps que **no están en Google Play**,
   la revisión solo ocurre con una **suscripción de 69 USD/69 EUR al año**. Solo sería gratis si la app ya
   estuviera en Google Play, y publicar en Google Play cuesta 25 USD una vez. Ninguna de las dos opciones es gratis.
   Fuentes: https://docs.connect.aptoide.com/docs/app-submission-faqs y https://docs.connect.aptoide.com/docs/subscription
2. **Verificación de desarrolladores de Google.** Según la documentación de Aptoide, desde el 30/09/2026 Google
   bloquea en Brasil, Indonesia, Singapur y Tailandia la instalación de apps de desarrolladores no verificados
   desde varias tiendas, y en **2027** lo extenderá «globalmente» (México incluido; sin fecha publicada).
   Para un estudiante existe la cuenta **Limited Distribution, gratis pero limitada a 20 dispositivos**;
   la distribución pública (Full Distribution) cuesta **25 USD una vez**. Ninguna de las páginas de
   Uptodown que pude leer la pide para subir la app: no pagues nada.
   Fuente: https://docs.connect.aptoide.com/docs/android-developer-verification (es un resumen de Aptoide; la regla oficial es de Google).
   Hoy (diciembre 2026) en México todavía se puede instalar normalmente.

## Regla de oro: lo mismo en todos los canales

| Qué | Valor |
|---|---|
| Archivo | El **mismo** `pueblos-magicos-hidalgo-v1.0.0.apk` descargado de GitHub Actions |
| Paquete | `com.pueblosmagicoshidalgo.guia` |
| Versión | `1.0.0` / versionCode `1` |
| Firma | Tu llave `release.jks` (la huella SHA-256 está en `firma.txt` junto al APK) |

Nunca vuelvas a compilar entre una tienda y otra: si cambias el APK, cambia su SHA-256.
Si pierdes la llave **no podrás publicar actualizaciones**: guarda `release.jks` y sus contraseñas en dos lugares seguros (no en GitHub).

---

## 1. Uptodown — Developers Console

**Gratis:** sí. La consola dice textualmente «Publish your apps in our catalog and reach a global audience for free».

**Qué pude confirmar** (leyendo los textos de la propia consola en https://www.uptodown.dev, el 14/12/2026):
- Ícono **200×200**; imagen destacada **1024×500**; capturas verticales de mínimo **184×400** (horizontales 712×400), máximo **5 MB** cada una.
- La **clasificación de edad** y el **nombre del autor** son obligatorios antes de publicar.
- Hay campo de **URL de política de privacidad**.
- Revisan la **firma**: si la firma no coincide o la app ya existe en Uptodown, la rechazan.
- Se rechaza si no hay descripción de cómo funciona, capturas e ícono.
- La revisión «puede tardar unos días» y después de «Submit for review» no puedes cambiar los datos.
- Soporte solo en inglés o español.

**Qué NO pude confirmar:** si piden verificación de identidad, límites de tamaño del APK, reglas de targetSdk, y los textos exactos de los campos de descripción (la consola es una app web que solo muestra todo después de iniciar sesión).

**Pasos:**
1. Entra a https://www.uptodown.dev e inicia sesión (ofrece inicio con Google).
2. Completa tu perfil de autor (nombre del autor = el mismo en todos los canales).
3. Agrega una app nueva para Android y sube el APK.
4. Llena: nombre, descripción corta y larga (de `FICHA_TIENDA.md`), categoría, clasificación de edad, URL de privacidad.
5. Sube `icono_200.png`, las 5 capturas y una imagen destacada de 1024×500.
6. Pulsa **Submit for review**.

**Checklist Uptodown**
- [ ] Cuenta creada
- [ ] APK subido (mismo SHA-256 que en `SHA256SUMS.txt`)
- [ ] Nombre, descripciones, categoría y edad llenos
- [ ] Ícono 200×200, 5 capturas, imagen 1024×500
- [ ] URL de privacidad funcionando
- [ ] Enviado a revisión
- [ ] **Comprobante:** captura de pantalla de la consola con el estado «en revisión», guardada como `comprobantes/uptodown.png`, con la fecha visible + correo de confirmación (si llega)

---

## 2. APKPure — Developer Console

**Gratis:** sí hasta el envío (14/12/2026): crear cuenta, agregar la app, subir el APK y llenar la ficha no pidió pago.

**Qué pude confirmar** (pantallas de la consola vistas al enviar, 14/12/2026):
- Ícono **512×512, PNG de 32 bits con alfa**, máximo 1024 KB → `tiendas/icono_512.png`.
- Capturas: mínimo 2, JPEG o **PNG de 24 bits sin alfa**, lados entre 320 y 3840 px, el lado mayor no más del doble del menor → `tiendas/capturas_apkpure/` (1080×2160).
- Imagen destacada **1024×500**, JPEG o PNG de 24 bits sin alfa → `tiendas/destacada_1024x500.png`.
- Campos: tipo, categoría, clasificación de contenido, URL de privacidad, título, descripción corta (máx. 80), descripción, «What's new».
- Cada APK lo revisa a mano el equipo de APKPure antes de publicarse.
- La consola muestra «Android developer verification status». Según el artículo de APKPure
  https://apkpure.com/news/android-play-store-verification (14/10/2026), **«Not Verified» no impide subir ni publicar**;
  la verificación se hace con Google, no en APKPure. Hay una opción gratuita para estudiantes (*limited distribution*,
  sin documento, máximo 20 dispositivos). Sin verificación, la instalación puede bloquearse en dispositivos certificados
  de Brasil, Indonesia, Singapur y Tailandia (desde 30/09/2026) y en el resto del mundo desde 2027.
  (El artículo fue leído por el estudiante y pegado aquí; el sitio bloquea la lectura automática.)

**Pasos (como se hicieron):**
1. Entra a https://developer.apkpure.com y crea una cuenta.
2. Busca la opción para enviar/subir una app nueva y sube el **mismo** APK.
3. Si te piden probar que eres el dueño, usa la huella SHA-256 de `firma.txt`.
4. Llena textos de `FICHA_TIENDA.md`, sube `icono_512.png`, capturas y URL de privacidad.
5. Envía y espera la revisión.

**Si en algún paso te pide pago, tarjeta o suscripción: detente y no publiques en APKPure.** Anota en tu entrega
«APKPure descartado: pedía pago» con una captura de la pantalla de cobro como comprobante.

**Checklist APKPure**
- [ ] Confirmé en la consola que es gratis (si no lo es: captura y descartado)
- [ ] Confirmé formatos, tamaños de imágenes y verificación de propiedad
- [ ] Cuenta creada
- [ ] Mismo APK subido
- [ ] Textos, ícono, capturas, URL de privacidad
- [ ] Enviado
- [ ] **Comprobante:** captura con estado de revisión y fecha + correo, en `comprobantes/apkpure.png`

---

## 3. GitHub Releases (gratis, ya automatizado)

**Gratis:** sí, en un repositorio público. Es la descarga «oficial» del propio proyecto y sirve como respaldo
si una tienda tarda o rechaza la app.

**Pasos:**
1. En el repositorio, abre **Releases → Draft a new release**.
2. **Choose a tag** → escribe `v1.0.0` → *Create new tag*.
3. Título `v1.0.0` y pulsa **Publish release**.
4. El workflow corre solo y adjunta el APK, `SHA256SUMS.txt` y `firma.txt` (unos 5 minutos).
   Es la misma llave y la misma versión que subes a las tiendas.
   Si el APK no aparece: **Actions → Run workflow**, escribe la etiqueta (`v1.0.0`) en el campo «etiqueta» y ejecútalo.

**Checklist GitHub Releases**
- [ ] Release `v1.0.0` publicado
- [ ] El APK aparece en *Assets*
- [ ] **Comprobante:** enlace público del release + captura de la página

---

## Comprobantes de envío (para tu entrega)

Crea una carpeta `comprobantes/` **fuera** del repositorio o en un repositorio privado, con:
1. Captura de cada consola mostrando la app y su estado (en revisión / publicada) con la fecha.
2. Correos de confirmación de cada tienda (impresos a PDF).
3. `SHA256SUMS.txt` y `firma.txt` del APK enviado, para demostrar que fue el mismo archivo en todos los canales.
4. Cuando se publique: el enlace público de la app en cada tienda.
