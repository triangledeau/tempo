# Tempo

Chronomètre de parties de jeux de société pour Android (banque de temps par joueur, temps admin, phases, annulation, bilan).

## Organisation

- `app/src/main/assets/www/index.html` : l'interface, reprise du prototype HTML validé (seules les polices passent en local et deux fichiers d'intégration sont ajoutés).
- `app/src/main/assets/www/native.js` / `native.css` : pont avec Android (vibrations, écran allumé pendant la partie, bouton retour, plein écran).
- `app/src/main/java/.../MainActivity.kt` : coquille native (WebView accélérée, portrait, barres système sombres).

## Obtenir l'APK

Chaque push lance le workflow **APK Android** (GitHub Actions). Sur `main`, il publie une release `v1.0.N` avec le fichier `Tempo-1.0.N.apk`.

## Signature

Pour que chaque nouvelle version s'installe par-dessus l'ancienne (sans perdre réglages et partie en cours), renseigner dans *Settings > Secrets and variables > Actions* :

- `TEMPO_KEYSTORE_B64` : le keystore encodé en base64
- `TEMPO_KEYSTORE_PASSWORD` : son mot de passe (aussi celui de la clé)
- `TEMPO_KEY_ALIAS` : l'alias de la clé

Sans ces secrets, l'APK est signé avec une clé de debug jetable : il s'installe, mais une mise à jour demandera de désinstaller l'ancienne version.
