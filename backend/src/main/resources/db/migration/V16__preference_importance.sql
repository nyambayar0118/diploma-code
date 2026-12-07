-- Газар сонгох шалгуурын ач холбогдлын 1–5 үнэлгээ (ХСШ11): сонирхол, ойр байдал, цагийн тохирц.
-- Санал болголтын жинг w_k = r_k / (r1 + r2 + r3) гэж нормчилж тооцно. Анхдагч (5, 3, 2) -> (0.5, 0.3, 0.2).
ALTER TABLE user_preferences
    ADD COLUMN importance_interest INT      NOT NULL DEFAULT 5 CHECK (importance_interest BETWEEN 1 AND 5),
    ADD COLUMN importance_distance INT      NOT NULL DEFAULT 3 CHECK (importance_distance BETWEEN 1 AND 5),
    ADD COLUMN importance_time     INT      NOT NULL DEFAULT 2 CHECK (importance_time BETWEEN 1 AND 5);
