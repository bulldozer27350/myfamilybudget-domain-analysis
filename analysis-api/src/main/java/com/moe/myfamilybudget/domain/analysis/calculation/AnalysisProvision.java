package com.moe.myfamilybudget.domain.analysis.calculation;

/**
 * État d'une provision de ligne budgétaire pour un mois (PROV-07).
 *
 * @param monthISO     mois au format {@code YYYY-MM}
 * @param budgetLineId identifiant de la ligne budgétaire
 * @param provisioned  {@code true} si la somme mensuelle a été mise de côté
 */
public record AnalysisProvision(String monthISO, String budgetLineId, boolean provisioned) {
    public AnalysisProvision {
        if (monthISO == null) monthISO = "";
        if (budgetLineId == null) budgetLineId = "";
    }
}
