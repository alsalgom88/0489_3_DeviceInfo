# 📱 DeviceInfo – Aplicació Android XML + Kotlin  
Projecte desenvolupat com a part del mòdul **DAM0489 – Programació multimèdia i dispositius mòbils**.  
Aquesta aplicació mostra informació real del dispositiu Android utilitzant **Kotlin**, **XML** i **Android Studio 2025.1.3**.

---

## 🎯 Objectiu de l’exercici

L’objectiu principal és que l’alumnat aprengui a:

- Utilitzar **layouts XML** i vincular-los amb Kotlin.
- Fer servir **findViewById()** per accedir a elements de la UI.
- Gestionar esdeveniments amb **OnClickListener**.
- Obtenir informació del dispositiu amb la classe **Build** del SDK d’Android.
- Construir un text dinàmic i mostrar-lo a la pantalla.
- Aplicar estils, temes i colors des de fitxers XML.

Aquesta pràctica introdueix conceptes fonamentals del desenvolupament Android natiu.

---

## 🚀 Funcionalitats de l’app

- Mostra:
  - 📱 El **model** del dispositiu  
  - 🏭 La **marca**  
  - ⚙️ La **versió d’Android**  
  - 🧩 El **nivell de l’API (SDK)**  

- Té una interfície senzilla creada amb:
  - `ConstraintLayout`
  - `TextView`
  - `Button`

- Ús de **resources XML**:
  - `strings.xml`
  - `colors.xml`
  - `dimens.xml`
  - `styles.xml`

- Colors adaptats a **Material 3**.
- Botó d’acció per actualitzar la informació.

---

## 🧩 Com funciona l’aplicació?

### 🔹 1. L’usuari obre l’app  
Apareix un títol i un botó *Mostrar informació*.

### 🔹 2. Quan prem el botó  
L’app obté dades del sistema utilitzant la classe `Build`:

| Propietat | Significat |
|----------|------------|
| `Build.MODEL` | Model del dispositiu |
| `Build.MANUFACTURER` | Marca / fabricant |
| `Build.VERSION.RELEASE` | Versió d’Android (ex: 14) |
| `Build.VERSION.SDK_INT` | API Level (ex: 34) |

### 🔹 3. La informació es mostra al TextView  
Sense necessitat de recarregar la pantalla.

---

## 🗂️ Estructura del projecte

```

app/
└── src/
└── main/
├── java/com/example/deviceinfo/MainActivity.kt
├── res/
│     ├── layout/activity_main.xml
│     ├── values/colors.xml
│     ├── values-night/colors.xml
│     ├── values/strings.xml
│     ├── values-es/strings.xml
│     ├── values-en/strings.xml
│     ├── values/dimens.xml
│     ├── values/styles.xml
│     └── values/themes.xml

````

---

## 🖼️ Captura de pantalla

Aquesta és la vista del resultat final en un dispositiu/emulador Android:

![Resultat DeviceInfo](img/Captura1.png)

---

## 📄 Codi principal (MainActivity.kt)

```kotlin
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtDeviceInfo = findViewById<TextView>(R.id.txtDeviceInfo)
        val btnShowInfo = findViewById<Button>(R.id.btnShowInfo)

        btnShowInfo.setOnClickListener {
            val info = """
                ${getString(R.string.label_model)}: ${Build.MODEL}
                ${getString(R.string.label_brand)}: ${Build.MANUFACTURER}
                ${getString(R.string.label_android_version)}: ${Build.VERSION.RELEASE}
                ${getString(R.string.label_api_level)}: ${Build.VERSION.SDK_INT}
            """.trimIndent()

            txtDeviceInfo.text = info
        }
    }
}
````

---

## 🎨 Disseny XML (activity_main.xml)

```xml
<ConstraintLayout ...>

    <TextView
        android:id="@+id/txtTitle"
        android:text="@string/title_main"
        style="@style/TitleText" />

    <Button
        android:id="@+id/btnShowInfo"
        android:text="@string/btn_show_info"
        style="@style/AppButton" />

    <TextView
        android:id="@+id/txtDeviceInfo"
        android:text="@string/initial_message" />

</ConstraintLayout>
```

---

## 🤓 Conceptes tècnics importants

### **Build.MODEL**

Retorna el model del dispositiu (ex.: *Pixel 7*, *Samsung SM-A52*).

### **Build.MANUFACTURER**

Marca del fabricant (Google, Samsung, Xiaomi…).

### **Build.VERSION.RELEASE**

Versió comercial d’Android.

### **Build.VERSION.SDK_INT**

Número d’API que utilitza Android per identificar funcionalitats del sistema.

### **findViewById**

Permet enllaçar XML ↔ Kotlin (mètode clàssic abans de ViewBinding/Compose).

### **ConstraintLayout**

El layout més flexible per projectes Android moderns, recomanat per Google.

---

## ▶️ Com executar l’app

1. Clona el repositori:

   ```bash
   git clone https://github.com/tuusuario/DeviceInfo
   ```
2. Obre’l amb **Android Studio Narwhal 3 Feature Drop (2025.1.3)**
3. Executa l’app en:

   * Emulador
   * Dispositiu real

---

## 📝 Llicència

MIT License.

---

---

## Posada en marxa

| Component | Versió configurada |
|---|---|
| Android SDK (target) | 36 |
| Android SDK mínim | 24 |
| Kotlin | 2.0.21 |
| Android Gradle Plugin | 8.13.2 |
| Gradle Wrapper | 8.13 |

1. Clona el repositori amb `git clone https://github.com/alsalgom88/0489_3_DeviceInfo.git`.
2. Obre la carpeta del projecte amb Android Studio.
3. Instal·la l’SDK indicat i sincronitza el projecte amb Gradle. Utilitza un JDK compatible amb l’Android Gradle Plugin.
4. Selecciona un emulador o dispositiu compatible i executa la configuració `app`.

Per comprovar la compilació des del directori arrel:

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

A Windows, substitueix `./gradlew` per `gradlew.bat`. Les versions provenen dels fitxers de configuració del repositori; la compilació s’ha de verificar localment.

## Estructura i bones pràctiques

- `app/src/main/`: codi i recursos de l’aplicació.
- `app/build.gradle.kts`: configuració del mòdul Android.
- `gradle/libs.versions.toml`: catàleg de dependències.
- No pugis credencials, claus de signatura ni configuracions locals amb dades personals.

## Recursos relacionats

Consulta la [col·lecció de projectes del mòdul 0489](https://github.com/alsalgom88?tab=repositories&q=0489) i la [documentació oficial d’Android](https://developer.android.com/).
