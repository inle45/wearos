# Rolex Watch Face for Wear OS

Un cadran Wear OS sophistiqué inspiré des montres Rolex avec chiffres arabes classiques et architecture avancée.

## Features

- 🎨 **Design Rolex Classique**: Cadran noir avec chiffres arabes (XII, III, VI, IX)
- ⏰ **Aiguilles Fluides**: Heures, minutes et secondes avec animations lisses
- 📱 **Mode Ambient**: Optimisé pour la batterie avec affichage simplifié
- 📊 **Complications**: Support pour date, batterie, jour et exercices
- 🎯 **Architecture Avancée**: Fully interactif avec support complet Wear OS 3+

## Architecture

### Structure du Projet

```
wearos/
├── app/                          # Module application mobile
│   ├── src/main/kotlin/
│   │   └── com/example/rolex/
│   │       └── MainActivity.kt
│   └── src/main/res/
│
├── wear/                         # Module Watch Face (principal)
│   ├── src/main/kotlin/com/example/rolex/wear/
│   │   ├── watchface/
│   │   │   ├── RolexWatchFaceService.kt   # Service principal
│   │   │   └── RolexEngine                 # Moteur de rendu
│   │   ├── rendering/
│   │   │   └── RolexWatchFaceRenderer.kt  # Logique de dessin
│   │   ├── complications/
│   │   │   └── ComplicationManager.kt     # Gestion des données
│   │   ├── config/
│   │   │   ├── WatchFaceConfig.kt         # Configuration globale
│   │   │   └── WatchFaceConfigActivity.kt # UI de configuration
│   │   └── utils/
│   │       └── TimeUtils.kt               # Utilitaires temporels
│   └── src/main/res/
│       ├── values/
│       │   ├── colors.xml   # Palette Rolex
│       │   ├── dimens.xml   # Dimensions
│       │   ├── strings.xml
│       │   └── styles.xml
│       ├── xml/
│       │   └── watch_face.xml
│       └── drawable/
│           └── preview_circular.xml
│
├── build.gradle.kts             # Configuration Gradle root
├── settings.gradle.kts          # Configuration modules
└── README.md
```

## Dépendances Clés

- **Wear OS 3+**: `androidx.wear:wear:1.3.0`
- **Watch Face API**: `androidx.wear.watchface:watchface:1.2.1`
- **Kotlin Coroutines**: `kotlinx-coroutines-android:1.7.3`
- **Android Gradle Plugin**: `8.2.0`
- **Kotlin**: `1.9.22`

## Setup & Build

### Prérequis
- Android Studio (2023.1+)
- Android SDK 34+
- Kotlin 1.9.22+
- Gradle 8.2+

### Cloner et Configurer

```bash
git clone http://local_proxy@127.0.0.1:40243/git/inle45/wearos
cd wearos
```

### Build APK

```bash
./gradlew clean build
```

### Run sur Émulateur

```bash
./gradlew installDebug
```

## Design Détails

### Couleurs Rolex
- **Cadran**: #1a1a1a (noir foncé classique)
- **Chiffres/Marqueurs**: #ffffff (blanc pur)
- **Accent Or**: #d4af37 (or classique Rolex)
- **Aiguilles**: Blanches et grises, seconde en rouge

### Éléments du Cadran
- **Chiffres Arabes**: XII, III, VI, IX positionnés classiquement
- **Graduations**: 60 petits traits (5 plus grands aux heures)
- **Fenêtre Date**: Affiche jour du mois en bas du cadran
- **Aiguilles**: 3 aiguilles (heures/minutes/secondes) avec mousqueton au centre

### Mode Ambient
- Désaturation complète
- Secondes masquées
- Moins d'animations pour économiser batterie
- Affichage simplifié

## Résources Utilisées

### Rendering
- `Canvas.drawText()` pour les chiffres arabes
- `Canvas.drawLine()` pour les aiguilles
- Transformations mathématiques pour rotations (sin/cos)

### Lifecycle
- `CanvasWatchFaceService` pour cycle de vie
- `WatchState` pour détection modes (ambient, low-bit, burn-in)
- `BroadcastReceiver` pour mises à jour temps système

### Performance
- Optimisation pour écrans petits (280-450px de diamètre)
- FPS adaptatif (60 normal, 1 ambient)
- Antialiasing activé par défaut

## Tests & Vérification

1. **Tests Locaux**
   ```bash
   ./gradlew test
   ```

2. **Vérification Visuelle**
   - Lancer sur émulateur Wear OS
   - Vérifier affichage correct de l'heure
   - Tester rotation des aiguilles
   - Vérifier mode ambient

3. **Complications**
   - Affichage de la date
   - Affichage de la batterie
   - Affichage du jour

## Points de Configuration Futur

- [ ] Design sunburst pattern sur cadran
- [ ] Secondes conditionnelles en ambient mode
- [ ] Variations de couleurs (or rose, gris, etc.)
- [ ] Tap interactivité pour complications
- [ ] Intégration météo

## Troubleshooting

### Le cadran n'apparaît pas
- Vérifier que l'APK est installé: `adb install -r wear/build/outputs/apk/debug/*.apk`
- Redémarrer l'émulateur Wear OS

### Temps incorrect
- Vérifier la synchronisation heure système
- Vérifier `TimeUtils.getHourAngle()`, `getMinuteAngle()`

### Performance faible
- Vérifier FPS_NORMAL vs FPS_AMBIENT
- Réduire complexité du rendu en mode ambient

## Licence

MIT

## Auteur

Créé pour Wear OS - 2026
