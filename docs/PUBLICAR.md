# Publicar el APK en Uptodown, Aptoide y APKPure

Revisado el **14/12/2026**. Las tiendas cambian sus reglas: antes de enviar, confirma en cada consola.

## ⚠️ Lee esto primero (dos noticias importantes)

1. **Aptoide Connect NO es gratis para este app.** Su propia documentación dice que, para apps que
   **no están en Google Play**, la revisión solo ocurre con una **suscripción de 69 USD/69 EUR al año**
   (reembolsable en 30 días si la app no se publica). Solo es gratis si la app ya está gratis en Google Play
   (Aptoide la copia automáticamente) — y publicar en Google Play cuesta 25 USD una vez.
   Fuentes: https://docs.connect.aptoide.com/docs/app-submission-faqs y https://docs.connect.aptoide.com/docs/subscription
2. **Verificación de desarrolladores de Google.** Según la documentación de Aptoide, desde el 30/09/2026 Google
   bloquea en Brasil, Indonesia, Singapur y Tailandia la instalación de apps de desarrolladores no verificados
   desde varias tiendas, y en **2027** lo extenderá «globalmente» (México incluido; sin fecha publicada).
   Para un estudiante existe la cuenta **Limited Distribution, gratis pero limitada a 20 dispositivos**;
   la distribución pública (Full Distribution) cuesta **25 USD una vez**.
   Fuente: https://docs.connect.aptoide.com/docs/android-developer-verification (es un resumen de Aptoide; la regla oficial es de Google).
   Hoy (diciembre 2026) en México todavía se puede instalar normalmente.

## Regla de oro: lo mismo en las tres tiendas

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
2. Completa tu perfil de autor (nombre del autor = el mismo en las tres tiendas).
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

## 2. Aptoide — Aptoide Connect

**Gratis:** **no** para este caso (ver arriba: 69 USD/año). Si decides pagar, estos son los pasos.

**Qué pude confirmar** (https://docs.connect.aptoide.com, 14/12/2026):
- Acepta **.apk firmado** (hasta 4 GB). **No** acepta .aab, .apks ni archivos comprimidos.
- Siempre hay que **probar la propiedad** de la app. Si no está en Google Play, se llena una «Application Ownership Request» (también necesita la suscripción activa).
- Cada versión nueva debe tener **versionCode mayor** y la **misma firma**.
- Pide países y canales de distribución, información de la app y un formulario de cumplimiento (anexo de la política de distribución).
- No acepta apps de pago (la tuya es gratis: está bien).
- Revisión manual de **7 a 10 días hábiles**.

**Qué NO pude confirmar:** tamaños exactos de ícono y capturas (las páginas «App Information» y «Localized Assets» no cargaron), y requisitos de targetSdk.

**Pasos:**
1. Crea cuenta en https://connect.aptoide.com (botón *Join Now*).
2. Engrane ⚙️ → **Subscription** → paga (solo si decidiste hacerlo).
3. **Add App** → Android → «¿Está en Google Play?» **No** → escribe `com.pueblosmagicoshidalgo.guia`.
4. Llena la solicitud de propiedad, sube el APK, elige países/canales, llena textos e imágenes (`icono_512.png` y capturas).
5. Pulsa **Submit**.

**Checklist Aptoide**
- [ ] Decidido si pagar o no la suscripción (69 USD/año)
- [ ] Cuenta creada y suscripción activa
- [ ] Solicitud de propiedad enviada
- [ ] Mismo APK subido
- [ ] Textos, ícono 512 y capturas
- [ ] Formulario de cumplimiento llenado
- [ ] Enviado
- [ ] **Comprobante:** captura de la pantalla de la app con estado de revisión + factura de la suscripción + correo de Aptoide, en `comprobantes/aptoide/`

---

## 3. APKPure — Developer Console

**Qué pude confirmar:** **nada.** El sitio `developer.apkpure.com` respondió **403 (acceso bloqueado al tráfico automático)**,
así que no pude leer sus reglas actuales. Todo lo siguiente debe confirmarse en la consola.

**Pasos generales (sin confirmar):**
1. Entra a https://developer.apkpure.com y crea una cuenta.
2. Busca la opción para enviar/subir una app nueva y sube el **mismo** APK.
3. Si te piden probar que eres el dueño, usa la huella SHA-256 de `firma.txt`.
4. Llena textos de `FICHA_TIENDA.md`, sube `icono_512.png`, capturas y URL de privacidad.
5. Envía y espera la revisión.

**Checklist APKPure**
- [ ] Confirmé en la consola si es gratis
- [ ] Confirmé formatos, tamaños de imágenes y verificación de propiedad
- [ ] Cuenta creada
- [ ] Mismo APK subido
- [ ] Textos, ícono, capturas, URL de privacidad
- [ ] Enviado
- [ ] **Comprobante:** captura con estado de revisión y fecha + correo, en `comprobantes/apkpure.png`

---

## Comprobantes de envío (para tu entrega)

Crea una carpeta `comprobantes/` **fuera** del repositorio o en un repositorio privado, con:
1. Captura de cada consola mostrando la app y su estado (en revisión / publicada) con la fecha.
2. Correos de confirmación de cada tienda (impresos a PDF).
3. `SHA256SUMS.txt` y `firma.txt` del APK enviado, para demostrar que fue el mismo archivo en las tres.
4. Cuando se publique: el enlace público de la app en cada tienda.
