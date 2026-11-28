package com.moe.myfamilybudget.domain.analysis.calculation;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/**
 * Ligne budgétaire active pour un mois, telle que le silo Analyse la lit (SILO-133) : aucun type du
 * silo Banque/Pointage ni du silo Budget. Composée et traduite en amont par l'application.
 *
 * @param id        identifiant de la ligne source, référencé par les rapprochements
 * @param label     libellé affichable
 * @param kind      nature de la ligne : {@code "charge"} (défaut), {@code "revenu"} ou {@code "placement"}
 * @param monthly   montant prévu pour le mois (2 décimales)
 * @param dueMonths liste des mois d'échéance (1 à 12), vide si échéance tous les mois
 */
public record AnalysisBudgetLine(
        String id,
        String label,
        String kind,
        BigDecimal monthly,
        List<Integer> dueMonths) {

    public AnalysisBudgetLine {
        if (id == null) id = "";
        if (label == null) label = "";
        if (kind == null) kind = "charge";
        monthly = monthly == null
                ? BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP)
                : monthly.setScale(2, RoundingMode.HALF_UP);
        dueMonths = dueMonths == null ? List.of() : List.copyOf(dueMonths);
    }

    public AnalysisBudgetLine(String id, String label, String kind, BigDecimal monthly) {
        this(id, label, kind, monthly, List.of());
    }

    public boolean isPeriodic() {
        return dueMonths != null && !dueMonths.isEmpty() && dueMonths.size() < 12;
    }

    public boolean isDueInMonth(int month1To12) {
        return dueMonths == null || dueMonths.isEmpty() || dueMonths.contains(month1To12);
    }

    public BigDecimal amountPerOccurrence() {
        BigDecimal effective = monthly != null ? monthly : BigDecimal.ZERO;
        int count = (dueMonths == null || dueMonths.isEmpty()) ? 12 : dueMonths.size();
        return effective.multiply(BigDecimal.valueOf(12))
                .divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
    }
}
