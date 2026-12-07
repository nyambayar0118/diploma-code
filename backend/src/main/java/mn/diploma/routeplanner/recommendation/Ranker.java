package mn.diploma.routeplanner.recommendation;

import java.util.List;

/**
 * Санал болголтын 2-р шат: эрэмбэлэгч. Одоогоор {@link RuleBasedRanker}. Интерфэйсээр тусгаарласан тул цаашид
 * эрэмбэлэлтийг өгөгдлөөс сурдаг загвараар бусад классыг өөрчлөхгүйгээр солих боломжтой (СБШ04).
 */
public interface Ranker {

    /** Нэр дэвшигч бүрд {@code score} онооно (их байх тусам сайн). */
    void score(List<Candidate> candidates, RecommendationContext ctx);

    String name();

    /** Багцын бүртгэлд загварын хувилбар; дүрэмд суурилсан эрэмбэлэлтэд null. */
    default String modelVersion() {
        return null;
    }
}
