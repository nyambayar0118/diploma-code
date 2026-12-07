package mn.diploma.routeplanner.monitoring;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/health: үндсэн сервер, өгөгдлийн сангийн (PostGIS-тэй) төлөв. Нийтэд нээлттэй энгийн шалгалт; дэлгэрэнгүй мэдээллийг
 * администраторын /api/admin/health, /api/admin/metrics өгнө.
 */
@RestController
public class HealthController {

    private final JdbcTemplate jdbc;

    public HealthController(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/api/health")
    public Map<String, Object> health() {
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("status", "UP");

        try {
            String postgis = jdbc.queryForObject("SELECT postgis_lib_version()", String.class);
            result.put("database", "UP");
            result.put("postgis", postgis);
        } catch (Exception e) {
            result.put("database", "DOWN");
        }

        return result;
    }
}
