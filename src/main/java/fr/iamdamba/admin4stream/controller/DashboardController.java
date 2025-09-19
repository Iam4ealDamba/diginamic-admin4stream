package fr.iamdamba.admin4stream.controller;

import fr.iamdamba.admin4stream.models.DashboardStatsModel;
import fr.iamdamba.admin4stream.models.NotificationModel;
import fr.iamdamba.admin4stream.services.DashboardService;
import fr.iamdamba.admin4stream.services.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;
    private final NotificationService notificationService;

    // Récupérer les statistiques globales
    @GetMapping("/stats")
    @PreAuthorize("hasAnyRole('ADMIN','MEMBER')")
    public ResponseEntity<DashboardStatsModel> getStats() {
        return ResponseEntity.ok(dashboardService.getDashboardStats());
    }

    // Récupérer les activités récentes (notifications)
    @GetMapping("/notifications")
    @PreAuthorize("hasAnyRole('ADMIN','MEMBER')")
    public ResponseEntity<List<NotificationModel>> getNotifications() {
        return ResponseEntity.ok(notificationService.getRecentNotifications());
    }

    // Ajouter une notification (appelée lors d’un ajout de film/série/membre)
    @PostMapping("/notifications")
    @PreAuthorize("hasAnyRole('ADMIN','MEMBER')")
    public ResponseEntity<NotificationModel> addNotification(@RequestBody NotificationModel notification) {
        return ResponseEntity.ok(notificationService.addNotification(notification));
    }
}
