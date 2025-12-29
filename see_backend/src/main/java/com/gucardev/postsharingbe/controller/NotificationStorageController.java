package com.gucardev.postsharingbe.controller;

import com.gucardev.postsharingbe.model.Notification;
import com.gucardev.postsharingbe.service.NotificationStorageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RequestMapping("/notification")
@RestController
public class NotificationStorageController {

    private final NotificationStorageService notifService;


    public NotificationStorageController(NotificationStorageService notifService) {
        this.notifService = notifService;
    }

    // get notifications by user id
    @GetMapping("/{userID}")
    public ResponseEntity<List<Notification>> getNotificationsByUserID(@PathVariable String userID) {
        return ResponseEntity.ok(notifService.getNotificationsByUserID(userID));
    }

    // change status notification to read
    @PatchMapping("/read/{notifID}")
    public ResponseEntity<?> changeNotifStatusToRead(@PathVariable String notifID) {
        return ResponseEntity.ok(notifService.changeNotifStatusToRead(notifID));
    }

    @GetMapping("/system/memory")
    public Map<String, Object> getMemoryStats() {
        Map<String, Object> stats = new HashMap<>();

        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();
        MemoryUsage heapUsage = memoryBean.getHeapMemoryUsage();
        MemoryUsage nonHeapUsage = memoryBean.getNonHeapMemoryUsage();

        long heapUsed = heapUsage.getUsed();
        long heapCommitted = heapUsage.getCommitted();
        long heapMax = heapUsage.getMax();

        long nonHeapUsed = nonHeapUsage.getUsed();
        long nonHeapCommitted = nonHeapUsage.getCommitted();

        stats.put("heapUsedMB", bytesToMB(heapUsed));
        stats.put("heapCommittedMB", bytesToMB(heapCommitted));
        stats.put("heapMaxMB", bytesToMB(heapMax));
        stats.put("nonHeapUsedMB", bytesToMB(nonHeapUsed));
        stats.put("nonHeapCommittedMB", bytesToMB(nonHeapCommitted));

        Runtime runtime = Runtime.getRuntime();
        stats.put("availableProcessors", runtime.availableProcessors());
        stats.put("totalMemoryMB", bytesToMB(runtime.totalMemory()));
        stats.put("freeMemoryMB", bytesToMB(runtime.freeMemory()));
        stats.put("usedMemoryMB", bytesToMB(runtime.totalMemory() - runtime.freeMemory()));

        return stats;
    }

    private double bytesToMB(long bytes) {
        return Math.round((bytes / 1024.0 / 1024.0) * 100.0) / 100.0;
    }

}
