package com.moe.myfamilybudget.domain.analysis.model;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Rapport de suivi de provision pour une ligne budgétaire périodique (PROV-07, PROV-08).
 *
 * @param lineId              identifiant de la ligne budgétaire
 * @param label               libellé affichable
 * @param monthlyRate         montant mensuel provisionné (1/12e)
 * @param amountPerOccurrence montant attendu lors d'une échéance réelle
 * @param dueMonths           mois d'échéance réelle (1 à 12)
 * @param monthlyStatuses     états mensuels successifs sur la fenêtre d'analyse
 * @param currentBalance      solde cumulé final
 */
public record PeriodicProvisionReportModel(
        String lineId,
        String label,
        BigDecimal monthlyRate,
        BigDecimal amountPerOccurrence,
        List<Integer> dueMonths,
        List<MonthlyProvisionStatusModel> monthlyStatuses,
        BigDecimal currentBalance
) {
    public PeriodicProvisionReportModel {
        if (lineId == null) lineId = "";
        if (label == null) label = "";
        monthlyRate = monthlyRate != null ? monthlyRate.setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        amountPerOccurrence = amountPerOccurrence != null ? amountPerOccurrence.setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        dueMonths = dueMonths != null ? List.copyOf(dueMonths) : List.of();
        monthlyStatuses = monthlyStatuses != null ? List.copyOf(monthlyStatuses) : List.of();
        currentBalance = currentBalance != null ? currentBalance.setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }
}
