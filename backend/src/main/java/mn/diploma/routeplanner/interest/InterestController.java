package mn.diploma.routeplanner.interest;

import java.util.List;
import java.util.Set;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import mn.diploma.routeplanner.auth.AuthService;
import mn.diploma.routeplanner.common.TransportMode;
import jakarta.validation.constraints.NotNull;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import mn.diploma.routeplanner.auth.ConsentDataType;
import mn.diploma.routeplanner.auth.JwtService;
import mn.diploma.routeplanner.interest.InterestProfileService.OnboardingStatus;
import mn.diploma.routeplanner.interest.InterestProfileService.WeightDto;

/** Сонирхлын профайлын модулийн API (зохиомжийн "Сонирхлын загварчлалын модулиудын API" хүснэгт). */
@RestController
public class InterestController {

    /**
     * Бүртгэлийн асуулга: сонирхдог ангилал, зөвшөөрөл, ашигладаг тээврийн хэрэгсэл (ХСШ02), газар сонгох
     * шалгуурын 1–5 үнэлгээ (ХСШ11). Сүүлийн хоёр нь заавал биш; өгөөгүй бол анхдагч утга хэвээр үлдэнэ.
     */
    public record OnboardingRequest(@NotNull Set<String> categoryCodes, @NotNull Set<ConsentDataType> consents,
                                    Set<TransportMode> transportModes,
                                    @Min(1) @Max(5) Integer importanceInterest,
                                    @Min(1) @Max(5) Integer importanceDistance,
                                    @Min(1) @Max(5) Integer importanceTime) {
    }

    private final InterestProfileService interests;
    private final AuthService auth;

    public InterestController(InterestProfileService interests, AuthService auth) {
        this.interests = interests;
        this.auth = auth;
    }

    @GetMapping("/api/onboarding")
    public OnboardingStatus status(@AuthenticationPrincipal Jwt jwt) {
        return interests.status(JwtService.userId(jwt));
    }

    @PostMapping("/api/onboarding")
    public OnboardingStatus complete(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody OnboardingRequest req) {
        Long userId = JwtService.userId(jwt);
        OnboardingStatus status = interests.completeOnboarding(userId, req.categoryCodes(), req.consents());
        auth.applyOnboardingPreferences(userId, req.transportModes(),
                req.importanceInterest(), req.importanceDistance(), req.importanceTime());
        return status;
    }

    @GetMapping("/api/users/me/interests")
    public List<WeightDto> weights(@AuthenticationPrincipal Jwt jwt) {
        return interests.weights(JwtService.userId(jwt));
    }
}
