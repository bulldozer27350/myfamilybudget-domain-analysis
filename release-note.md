# Release Notes — Silo Analyse (domain-analysis)

Toutes les versions publiées de ce dépôt respectent la spécification [SemVer 2.0.0](https://semver.org/lang/fr/).

---

## [0.0.2-SNAPSHOT] - En cours

### Type de release
**Développement en cours** (feature PROV — charges périodiques et provisionnement)

### Résumé
Ajout du support des charges périodiques (`dueMonths`) et du suivi de provisionnement mensuel dans
le silo Analyse (PROV-05 à PROV-08). `AnalysisBudgetLine` accepte désormais la liste des mois
d'échéance ; `AnalyseInput` transporte les états de provision ; `AnalyseResultModel` expose un
rapport de suivi par ligne périodique.

### Changements par composant

#### `analysis-api`
- **`AnalysisBudgetLine`** : ajout du champ `dueMonths` (liste des mois d'échéance 1–12),
  constructeur rétro-compatible 4 arguments, et méthodes `isPeriodic()`, `isDueInMonth(int)`,
  `amountPerOccurrence()`.
- **`AnalysisProvision`** (nouveau) : record `(monthISO, budgetLineId, provisioned)` pour
  transporter l'état de provision de chaque ligne périodique mois par mois.
- **`AnalyseInput`** : ajout du champ `provisions` (`List<AnalysisProvision>`), constructeur
  rétro-compatible 7 arguments.
- **`AnalyseResultModel`** : ajout du champ `periodicProvisions` (`List<PeriodicProvisionReportModel>`),
  constructeur rétro-compatible 7 arguments.
- **`MonthlyProvisionStatusModel`** (nouveau) : détail mensuel d'une ligne périodique
  (`monthISO`, `isDueMonth`, `provisioned`, `provisionAmount`, `expenseAmount`, `cumulativeBalance`).
- **`PeriodicProvisionReportModel`** (nouveau) : rapport complet par ligne périodique
  (`lineId`, `label`, `monthlyRate`, `amountPerOccurrence`, `dueMonths`, `monthlyStatuses`, `currentBalance`).

#### `analysis-core`
- **`DefaultAnalyseCalculationService`** : calcul de `periodicProvisions` via la nouvelle méthode
  privée `computePeriodicProvisions()` — parcours de la fenêtre d'analyse, détection des mois
  d'échéance, calcul du solde cumulé de provision. 3 nouveaux tests (14 au total, 0 échec).

### Rétro-compatibilité & Compatibilité binaire
Toutes les API existantes sont préservées par des constructeurs rétro-compatibles. Le champ
`periodicProvisions` est vide par défaut si l'appelant n'a pas mis à jour ses entrées.

---

## [0.0.2-SNAPSHOT] - En cours

### Type de release
Maintenance (invisible pour vous)

### Résumé
Aucun changement visible dans cette version : mise à jour interne des outils de
publication de ce dépôt uniquement.

---

## [0.0.1] - 2026-11-07

### Type de release
**Version initiale** (mise en place et validation de la structure autonome multi-dépôts)

### Résumé
Première version stable du silo Analyse (`domain-analysis`), regroupant `analysis-api` et `analysis-core` avec import du BOM centralisé, cycle de build autonome et configuration de déploiement GitHub Packages.

### Changements par composant
- **`analysis-api`** : contrats, modèles, interface de service (aucun changement métier).
- **`analysis-core`** : moteur de calcul pur, sans Spring ni JPA.

### Rétro-compatibilité & Compatibilité binaire
Non applicable : version initiale, aucune version antérieure publiée.
