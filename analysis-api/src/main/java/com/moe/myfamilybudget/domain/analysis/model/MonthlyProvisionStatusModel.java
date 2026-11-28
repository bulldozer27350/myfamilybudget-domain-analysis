package com.moe.myfamilybudget.domain.analysis.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Détail mensuel du suivi d'une ligne périodique (PROV-07, PROV-08).
 *
 * @param monthISO           mois au format {@code YYYY-MM}
 * @param isDueMonth         {@code true} si c'est un mois d'échéance réelle
 * @param provisioned        si hors échéance : {@code true} si la case "mis de côté" est cochée
 * @param provisionAmount    montant mis de côté (+1/12e si coché, 0 sinon)
 * @param expenseAmount      montant décaissé réel attendu (montant par échéance si mois d'échéance, 0 sinon)
 * @param cumulativeBalance  solde cumulé de la provision après ce mois
 */
public record MonthlyProvisionStatusModel(
        String monthISO,
        boolean isDueMonth,
        boolean provisioned,
        BigDecimal provisionAmount,
        BigDecimal expenseAmount,
        BigDecimal cumulativeBalance
) {
    public MonthlyProvisionStatusModel {
        if (monthISO == null) monthISO = "";
        provisionAmount = provisionAmount != null ? provisionAmount.setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        expenseAmount = expenseAmount != null ? expenseAmount.setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
        cumulativeBalance = cumulativeBalance != null ? cumulativeBalance.setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP);
    }
}
