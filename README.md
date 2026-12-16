# Tempo

Chronomètre de parties de jeux de société pour Android (banque de temps par joueur, temps admin, phases, annulation, bilan).

## Organisation

- `app/src/main/assets/www/index.html` : l'interface, reprise du prototype HTML validé (seules les polices passent en local et deux fichiers d'intégration sont ajoutés).
- `app/src/main/assets/www/native.js` / `native.css` : pont avec Android (vibrations, écran allumé pendant la partie, bouton retour, plein écran).
- `app/src/main/java/.../MainActivity.kt` : coquille native (WebView accélérée, portrait, barres système sombres).

## Obtenir l'APK

Chaque push lance le workflow **APK Android** (GitHub Actions). Sur `main`, il publie une release `v1.0.N` avec le fichier `Tempo-1.0.N.apk`.

## Signature

Les APK sont signés avec la clé fixe `signing/tempo-release.jks` (mot de passe dans `signing/keystore.properties`), conservée dans ce dépôt privé : chaque nouvelle version s'installe par-dessus l'ancienne sans perdre réglages ni partie en cours. Ne pas rendre le dépôt public sans retirer cette clé.

Si les secrets `TEMPO_KEYSTORE_B64`, `TEMPO_KEYSTORE_PASSWORD` et `TEMPO_KEY_ALIAS` sont renseignés dans GitHub, ils prennent le dessus.
