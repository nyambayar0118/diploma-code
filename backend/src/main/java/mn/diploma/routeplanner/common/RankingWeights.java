package mn.diploma.routeplanner.common;

/**
 * Санал болголтын гурван хүчин зүйлийн жин (ХСШ11): сонирхол w1, ойр байдал w2, цагийн тохирц w3.
 * Хэрэглэгчийн бүртгэлийн асуулгад өгсөн 1–5 үнэлгээг нормчилж гаргана: w_k = r_k / (r1 + r2 + r3),
 * тул жингийн нийлбэр 1, аль ч жин 0 болохгүй (хамгийн багадаа 1/11).
 */
public record RankingWeights(double interest, double distance, double time) {

    /** Анхдагч үнэлгээ (5, 3, 2) -> жин (0.5, 0.3, 0.2): асуулгад хариулаагүй хэрэглэгч, зочинд ашиглана. */
    public static final int DEFAULT_INTEREST = 5;
    public static final int DEFAULT_DISTANCE = 3;
    public static final int DEFAULT_TIME = 2;
    public static final RankingWeights DEFAULT = fromRatings(DEFAULT_INTEREST, DEFAULT_DISTANCE, DEFAULT_TIME);

    public static RankingWeights fromRatings(int interest, int distance, int time) {
        double sum = interest + distance + time;
        return new RankingWeights(interest / sum, distance / sum, time / sum);
    }

    /** Ганц хэрэглэгчийн оноо: S = w1 * I + w2 * (1 - d / R) + w3 * T. */
    public double score(double interestWeight, double closeness, double timePrior) {
        return interest * interestWeight + distance * closeness + time * timePrior;
    }

    /**
     * Бүлгийн гишүүний хувийн оноо: зайг бүлгийн түвшинд торгуулиар тооцдог тул ойр байдлын гишүүнийг хасч,
     * үлдсэн хоёр жинг дахин нормчилно: s_u = (w1 * I + w3 * T) / (w1 + w3).
     */
    public double memberScore(double interestWeight, double timePrior) {
        return (interest * interestWeight + time * timePrior) / (interest + time);
    }
}
