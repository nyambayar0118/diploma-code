package mn.diploma.routeplanner.recommendation;

import java.util.List;

import org.springframework.stereotype.Component;

/**
 * Дүрэмд суурилсан эрэмбэлэгч: оноо = w1 * сонирхлын жин + w2 * ойр байдал + w3 * цагийн тохирц,
 * энд ойр байдал = 1 - зай / хайлтын радиус, жингүүд нь хэрэглэгчийн 1–5 үнэлгээг нормчилсон утга (ХСШ11).
 */
@Component
public class RuleBasedRanker implements Ranker {

    @Override
    public void score(List<Candidate> candidates, RecommendationContext ctx) {
        for (Candidate c : candidates) {
            double closeness = 1.0 - Math.min(1.0, c.distanceM / ctx.radiusM());
            c.score = ctx.weights().score(c.interestWeight, closeness, c.timePrior);
        }
    }

    @Override
    public String name() {
        return "RULE_BASED";
    }
}
