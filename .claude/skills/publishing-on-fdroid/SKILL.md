---
name: publishing-on-fdroid
description: >-
  Mène une version de l'appli LeapMultix jusqu'à F-Droid : jeu figé dans le sous-module, numéro de
  version, fête à embarquer, nouveautés, construction reproductible, signature par le propriétaire,
  étiquette et version GitHub, puis vérification sur F-Droid. À utiliser quand le propriétaire veut
  sortir une version sur F-Droid, quand le jeu a une nouvelle version à y porter, quand la
  construction F-Droid échoue ou diffère, ou pour savoir où en est F-Droid. Pas pour Google Play :
  skill `publishing-on-google-play`.
---

# Publier LeapMultix sur F-Droid

Le détail de chaque script est dans `DEVELOPPEMENT.md` (« Construire la variante F-Droid », « Publier
une version sur F-Droid ») : le lire d'abord. Ce skill donne l'ordre, les contrôles et ce qui revient au
propriétaire.

## Comment ça marche

F-Droid voit une nouvelle étiquette git, reconstruit l'appli depuis ce dépôt, et compare son APK à celui
de la version GitHub du même nom. Identiques : il publie le nôtre, avec la signature du propriétaire.
**La recette de F-Droid (`fdroiddata`, sur GitLab) ne change pas d'une version à l'autre** : tout ce qui
varie est ici, au commit de l'étiquette.

## Règles, toujours

- **La clé est au propriétaire** : ne jamais ouvrir le `.jks`, ne jamais voir ni demander son mot de
  passe. Il lance lui-même `scripts/sign-fdroid.sh`. Cette clé n'est pas celle de Google Play et ne peut
  pas être remplacée : perdue, plus aucune mise à jour F-Droid.
- **L'étiquette et la version GitHub attendent son accord** : F-Droid les lit sans autre signal.
- **Rien qui ne soit libre** : Lucie n'entre jamais dans cette variante, aucune bibliothèque de Google.
- **Même version que Google Play si possible** : le jeu doit d'abord être en ligne sur le site.

## Procédure (copier la liste et la cocher)

```
- [ ] 1. Le jeu : version en ligne sur le site, commit choisi
- [ ] 2. Dépôt : sous-module, version.txt, fête, voix, nouveautés
- [ ] 3. Construction et contrôles
- [ ] 4. Essai dans l'appli (émulateur)
- [ ] 5. PR fusionnée, APK reconstruit depuis main
- [ ] 6. Signature (propriétaire)
- [ ] 7. Étiquette et version GitHub (son accord)
- [ ] 8. Vérifier sur F-Droid
```

1. **Le jeu** : `git -C jeu fetch && git -C jeu checkout <commit de main>`, celui dont `sw.js` porte la
   version en ligne.
2. **Le dépôt** :
   - `scripts/fdroid/version.txt` : v141 donne `versionCode=14100` et `versionName=v141` ;
   - `FETES` dans `scripts/prepare-fdroid.sh` : la fête qui arrive **après** la sortie. F-Droid met
     quelques jours, une fête proche peut passer avant ;
   - `fastlane/metadata/android/{fr-FR,en-US}/changelogs/<versionCode>.txt`, 500 caractères au plus ;
   - une voix refaite dans le jeu : nouvelle archive Opus dans `leapmultix-voix-libres`
     (`outils/archiver_opus.py`), puis `scripts/fdroid/voices.json` ;
   - `sharp` : même version que dans `jeu/package-lock.json`, sinon les images changent.
3. **Construire** : `scripts/build-fdroid.sh`. Il s'arrête de lui-même si la version contredit le jeu, si
   une bibliothèque de Google ou l'accès à Internet revient, si une voix manque ou est en trop.
   Si `prepare-fdroid.sh`, les dépendances ou Gradle ont changé, rejouer aussi la construction dans l'image
   de F-Droid (`DEVELOPPEMENT.md`) : elle doit donner le même `sha256sum`.
4. **Essayer l'APK** dans un émulateur : accueil d'un personnage, une partie, voix, retour. Ce qui marche
   dans le navigateur peut être défectueux dans l'appli.
5. **Fusionner**, puis reconstruire depuis `main` : l'APK signé doit venir du commit étiqueté.
6. **Signer** : le propriétaire lance `scripts/sign-fdroid.sh <clé .jks>`. L'empreinte affichée doit être
   celle d'`AllowedAPKSigningKeys` dans la recette.
7. **Publier** : étiquette `v141` sur le commit de `main`, version GitHub du même nom, avec
   `leapmultix-fdroid-v141.apk`. Ce nom exact : la recette le calcule.
8. **Vérifier** quelques jours après : <https://f-droid.org/api/v1/packages/org.jls42.leapmultix.fdroid>.
   Version absente : <https://monitor.f-droid.org> donne le journal de construction.

Une correction de l'appli avec le même jeu : `versionCode=14001`, `versionName=v140.1`, étiquette `v140.1`.

## Quand toucher à la recette

Seulement si la façon de construire change : version de Node, nouvelle étape, dossier déplacé, autre clé.
C'est alors une demande sur GitLab, relue par F-Droid, avec le compte du propriétaire et son accord.
