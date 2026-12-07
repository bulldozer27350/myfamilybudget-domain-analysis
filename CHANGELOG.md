# Changelog — Analyse

Toutes les évolutions notables de ce dépôt sont documentées dans ce fichier,
régénéré automatiquement par [git-cliff](https://git-cliff.org/) à partir des
messages de commit ([Conventional Commits](https://www.conventionalcommits.org/fr/),
voir `CONTRIBUTING.md`). Pour le résumé rédigé à la main par version
(type de release, rétro-compatibilité), voir `release-note.md`.

## [0.1.0] - 2026-12-07

### Ajouté

- Periodic provision tracking and AnalysisBudgetLine.dueMonths (PROV-05 to PROV-08) (ccd5fe5)


### Autres

- Ajout SRS/IRS avec methode de verification (I/A/D/T) et reprise en 0.0.2-SNAPSHOT (4c5490d)

- Factoriser le numéro de version du dépôt (12efe8f)

- Release 0.1.0 (e579ccb)


### Build

- Ajoute la configuration git-cliff (REL-040) (73badcb)

- Ajoute le script de suggestion de version (REL-050) (b459c47)

- Active le rapport XML japicmp necessaire a la suggestion (REL-050) (daa1b63)


### Corrigé

- Set updatePomFile=true for proper CI-friendly POM installation in m2 (26237fb)

- Committer CHANGELOG.md et version-suggestion.json des leur premiere generation (7f176f0)

- Accorder les droits d'ecriture au job build pour le push sur main (9f69545)


### Divers

- Met a jour version-suggestion.json (REL-050) [skip ci] (246e40e)

- Met a jour version-suggestion.json (REL-050) [skip ci] (ecb5f1d)


### Documentation

- Documente la convention Conventional Commits (REL-020) (b2420eb)

- Update release-note for 0.0.2-SNAPSHOT PROV feature (241930c)

- Ajouter la section 0.0.2 (aucun changement fonctionnel) (e3a3a68)


### Intégration continue

- Valide les messages de commit sur les pull requests (REL-020) (77ef415)

- Active japicmp (comparaison API binaire a la derniere version publiee, REL-030) (95d6dc1)

- Genere et publie CHANGELOG.md a chaque release (REL-040) (1693093)

- Calcule et publie la suggestion de version a chaque merge sur main (REL-050) (e36eab5)


## [0.0.1] - 2026-11-07

### Autres

- Apply patch: 0004-silos-settings-goals-analysis.patch via AutoPatcher (023cae9)

- Apply patch: myfamilybudget-domain-analysis-0001-ci-release-workflow.patch via AutoPatcher (ab872b9)

- Ajout d'une section sur le processus de release dans le readme (492e26f)

- Release 0.0.1 (61737a3)


<!-- genere automatiquement par git-cliff, ne pas editer a la main -->
