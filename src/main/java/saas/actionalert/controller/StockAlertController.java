package saas.actionalert.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;
import saas.actionalert.domain.StockAlert;
import saas.actionalert.domain.User; // Certifique-Review se o nome da sua classe de usuário é User ou Usuario
import saas.actionalert.dto.AlertResponse;
import saas.actionalert.dto.CreateAlertRequest;
import saas.actionalert.service.StockAlertService;
import saas.actionalert.repository.UserRepository; // Importe o seu repositório de usuário

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
public class StockAlertController {

    private final StockAlertService stockAlertService;
    private final UserRepository userRepository; // Adicionamos o repositório para buscar o usuário real

    @PostMapping
    public ResponseEntity<AlertResponse> create(
            @RequestBody CreateAlertRequest request,
            @AuthenticationPrincipal OAuth2User principal) { // Pegamos o usuário logado do Google

        // 1. Pegamos o email do Google
        String email = principal.getAttribute("email");
        String name = principal.getAttribute("name");

        // 2. Buscamos o usuário no banco ou criamos se for o primeiro acesso dele
        User user = userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User newUser = new User();
                    newUser.setEmail(email);
                    newUser.setName(name);
                    return userRepository.save(newUser);
                });

        // 3. Agora usamos o ID REAL do usuário em vez do 1L temporário
        StockAlert alert = stockAlertService.createAlert(
                user.getId(),
                request.symbol(),
                request.targetPrice(),
                request.condition()
        );

        return ResponseEntity
                .created(URI.create("/api/alerts/" + alert.getId()))
                .body(new AlertResponse(alert));
    }

    @GetMapping
    public ResponseEntity<List<AlertResponse>> getAllActive(){
        List<StockAlert> alerts = stockAlertService.getAllActiveAlerts();
        List<AlertResponse> response = alerts.stream()
                .map(AlertResponse::new)
                .toList();
        return ResponseEntity.ok(response);
    }
}