# Pueblos Mágicos de Hidalgo 🌵

App Android (Kotlin + Jetpack Compose + Material 3) que funciona **sem internet** e mostra os 9 Pueblos Mágicos de Hidalgo, México:
Huasca de Ocampo, Real del Monte, Mineral del Chico, Huichapan, Tecozautla, Zimapán, Zempoala, Acaxochitlán e Metztitlán.
A interface está em espanhol do México.

| Lista | Busca | Detalhe | Tema escuro | Acerca de |
|---|---|---|---|---|
| ![](docs/tiendas/capturas/01_lista.png) | ![](docs/tiendas/capturas/05_busqueda.png) | ![](docs/tiendas/capturas/02_detalle.png) | ![](docs/tiendas/capturas/03_lista_oscuro.png) | ![](docs/tiendas/capturas/04_acerca.png) |

*(Capturas geradas automaticamente a partir do app real, com Robolectric.)*

## O que o app faz

1. **Lista** dos 9 pueblos com **busca** (funciona sem acentos: «zimapan» encontra «Zimapán»).
2. **Detalhe**: ilustração própria, história, o que conhecer, haciendas/pulque (só quando há fonte confiável) e **fontes** com links.
3. **Favoritos** salvos no banco local (Room).
4. Tela **«Acerca de»** com créditos, privacidade e aviso de consumo responsável (pulque = álcool, só +18).
5. Tema claro/escuro/automático salvo com DataStore; layout lista+detalhe lado a lado em tablets.

Dados e o que não foi possível verificar: veja [`docs/FUENTES.md`](docs/FUENTES.md).

## Onde cada unidade do curso «Android Basics with Compose» foi aplicada

| Unidade | Tema | Onde está no projeto |
|---|---|---|
| **1** | Kotlin, primeiro app, composables (`Text`, layouts), ícone do app | Todo o código em Kotlin; `ui/lista/ListaScreen.kt` (Row/Column/Text); ícone adaptável próprio em `res/drawable/ic_launcher_*.xml` |
| **2** | Estado em Compose, `TextField`, classes e lambdas, **testes unitários** | Campo de busca em `ListaScreen.kt`; estado do texto; `FiltroBusquedaTest.kt` e `DatosPueblosTest.kt` |
| **3** | **LazyColumn**, Cards, **Material 3**: cores, tipografia, **tema escuro** | `LazyColumn` + `Card` em `ListaScreen.kt`; `ui/theme/Color.kt`, `Type.kt`, `Theme.kt` (claro e escuro) |
| **4** | **ViewModel + UiState**, **Navigation Compose**, **layout adaptável**, testes de UI | `ListaViewModel` / `ListaUiState`, `DetalleViewModel` / `DetalleUiState`; `NavHost` em `ui/PueblosApp.kt`; `WindowSizeClass` em `MainActivity.kt` (lista+detalhe em telas grandes); `PantallasUiTest.kt` |
| **6** | **Room** (Entity, DAO, Database), **Repository**, **DataStore**, `AppContainer` | `data/Pueblo.kt`, `PuebloDao.kt`, `PueblosDatabase.kt`, `PueblosRepository.kt`, `PreferenciasRepository.kt`, `AppContainer.kt`; `PuebloDaoTest.kt` |
| 5 | Internet (Retrofit, Coil) | **Não usada** — o app nem pede permissão de internet |
| 7 | WorkManager | **Não usada** |
| 8 | Views | **Não usada** |

**Diferenças em relação ao curso (honestidade):**
- O banco é «pré-carregado» inserindo os 9 pueblos na primeira execução (`OfflinePueblosRepository.precargarSiHaceFalta`), em vez de `createFromAsset` com um arquivo `.db`. É mais simples e não precisa de ferramentas extras. Os favoritos nunca são apagados.
- Os testes de interface e do Room rodam na pasta `src/test` com **Robolectric** (fora do curso) para rodar no GitHub Actions **sem emulador**.

## Versões

Kotlin 2.2.21 · AGP 8.13.2 · Gradle 8.14.3 · Compose BOM 2025.12.00 · Room 2.8.4 · DataStore 1.1.7 · Navigation 2.9.6 · `minSdk 26` · `targetSdk 36` · `compileSdk 36`.

---

## Passo a passo para iniciante (sem computador configurado)

Você só precisa de um navegador e de uma conta no GitHub.

### 1. Colocar o código no GitHub
Crie um repositório (pode ser público) e envie este projeto para ele. Ao enviar, o GitHub Actions roda sozinho
(aba **Actions**). O primeiro job, **«Pruebas unitarias y de interfaz»**, roda os 17 testes.

### 2. Criar a chave de assinatura (uma vez só) — usando o Codespaces, no navegador
> A chave prova que as atualizações são suas. **Nunca** coloque a chave ou as senhas no repositório,
> e **não tire print** do texto da chave nem da senha.

1. No seu repositório: botão verde **Code → Codespaces → Create codespace on main** (o plano gratuito é suficiente).
2. No terminal (parte de baixo da tela), cole um comando de cada vez.

**a) Criar a chave** — a senha é criada automaticamente; **anote a senha que aparecer** num lugar seguro:

```bash
SENHA=$(openssl rand -hex 16) && keytool -genkeypair -keystore /tmp/release.jks -alias pueblos -keyalg RSA -keysize 4096 -validity 10000 -storepass "$SENHA" -keypass "$SENHA" -dname "CN=Pueblos Magicos de Hidalgo" -noprompt && echo "SUA SENHA: $SENHA"
```

**b) Abrir a chave em formato de texto (base64) no editor** — depois aperte **Ctrl+A** e **Ctrl+C** para copiar
(isso é o valor do secret `KEYSTORE_BASE64`, passo 3):

```bash
base64 -w 0 /tmp/release.jks > /tmp/release.b64 && code /tmp/release.b64
```

**c) Colocar a chave na pasta do projeto para baixar** (o `.gitignore` impede que ela vá para o GitHub):

```bash
cp /tmp/release.jks ./release.jks
```

No **Explorador** (lado esquerdo), clique com o botão direito em `release.jks` → **Download**.
Guarde em dois lugares (ex.: Google Drive pessoal e pendrive).

**d) Apagar as cópias do Codespace** (depois de baixar e de criar os secrets):

```bash
rm ./release.jks /tmp/release.jks /tmp/release.b64
```

> Dica: quando um programa pede senha no terminal, **nada aparece enquanto você digita** — é normal.
> Os comandos acima evitam isso porque não pedem senha.

> **Se perder a chave ou a senha, você não consegue mais atualizar o app nas lojas.** Guarde em dois lugares.

### 3. Guardar a chave no GitHub Secrets
No repositório: **Settings → Secrets and variables → Actions → New repository secret**. Crie 4 secrets:

| Nome | Valor |
|---|---|
| `KEYSTORE_BASE64` | o texto copiado no passo 2b |
| `KEYSTORE_PASSWORD` | a senha mostrada no passo 2a |
| `KEY_ALIAS` | `pueblos` |
| `KEY_PASSWORD` | a mesma senha |

### 4. Baixar o APK de release assinado
1. Aba **Actions → «Android (pruebas + APK firmado)» → Run workflow** (ou faça qualquer commit na `main`).
2. Quando ficar verde ✅, abra a execução e baixe o artefato **`apk-release-firmado`**. Dentro dele:
   - `pueblos-magicos-hidalgo-v1.0.0.apk` — o arquivo para as lojas
   - `SHA256SUMS.txt` — a «impressão digital» do arquivo
   - `firma.txt` — os dados do certificado (inclui a SHA-256 da sua chave)
3. (Opcional) Para gerar um **Release** com o APK anexado: crie uma tag `v1.0.0` (aba **Releases → Draft a new release → Choose a tag → v1.0.0 → Publish**). O workflow roda de novo e anexa os arquivos. Se o APK não aparecer no release, use **Actions → Run workflow**, escreva a tag (ex.: `v1.0.0`) no campo «etiqueta» e rode.

Se o job de release falhar com «Falta el secret KEYSTORE_BASE64», revise o passo 3.

### 5. Publicar a política de privacidade em uma URL
1. Edite `docs/privacidad.html` e troque `[ESCRIBE AQUÍ TU CORREO DE CONTACTO]` pelo seu e-mail de contato.
2. **Settings → Pages → Source: Deploy from a branch → Branch: `main` / pasta `/docs` → Save**.
3. Em 1–2 minutos ela fica em `https://SEU-USUARIO.github.io/SEU-REPOSITORIO/privacidad.html`.

### 6. Publicar nas lojas
Siga [`docs/PUBLICAR.md`](docs/PUBLICAR.md) e use os textos de [`docs/FICHA_TIENDA.md`](docs/FICHA_TIENDA.md).
**Canais usados (só gratuitos):** GitHub Releases (publicado) e Uptodown (em revisão). O APKPure foi tentado, mas o console não deixou salvar nem publicar; o Aptoide foi **descartado** porque cobra 69 USD/ano. Detalhes em `docs/PUBLICAR.md`.

### 7. Lançar uma atualização no futuro
Em `app/build.gradle.kts`, aumente `versionCode` (ex.: 2) e `versionName` (ex.: «1.0.1»), faça commit, baixe o novo APK
e envie o **mesmo** arquivo a todos os canais. A chave tem que ser a mesma.

---

## Para quem tem computador (opcional)

```bash
./gradlew testDebugUnitTest
```

```bash
./gradlew assembleDebug
```

```bash
./gradlew testDebugUnitTest -Pcapturas
```

O último gera as capturas e os ícones das lojas em `app/build/capturas/`.

## Estrutura

```
app/src/main/java/com/pueblosmagicoshidalgo/guia/
├── MainActivity.kt, PueblosApplication.kt
├── data/   Pueblo (Entity), PuebloDao, PueblosDatabase, repositórios, DataStore, DatosPueblos (dados + fontes)
└── ui/     PueblosApp (NavHost), lista/, detalle/, acerca/, componentes/ (ilustração), theme/
app/src/test/   testes (JUnit, coroutines-test, Robolectric, Compose UI test)
docs/           FUENTES.md, PUBLICAR.md, FICHA_TIENDA.md, privacidad.html, tiendas/ (ícones e capturas)
.github/workflows/android.yml   testes + APK de release assinado
```

## Créditos e licença

- Código: licença MIT (veja [`LICENSE`](LICENSE)).
- Textos: resumos próprios baseados na Wikipedia em espanhol ([CC BY-SA 4.0](https://creativecommons.org/licenses/by-sa/4.0/deed.es)) e nas fontes citadas em cada pueblo.
- Ilustrações e ícone: desenhos próprios feitos em código.
- Ícones da interface: Material Symbols (Apache 2.0).
- App não oficial, sem vínculo com o governo.
