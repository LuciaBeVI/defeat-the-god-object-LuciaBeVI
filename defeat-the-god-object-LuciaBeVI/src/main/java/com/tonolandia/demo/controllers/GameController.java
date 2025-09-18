package com.tonolandia.demo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tonolandia.demo.service.GameService;
import java.util.*;


@RestController
@RequestMapping("/api")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/party")
    public ResponseEntity<Map<String, Object>> createCharacter(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        String type = body.getOrDefault("type", "GUERRERO");

        var character = gameService.createCharacter(name, type);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("name", character.getName());
        response.put("type", character.getType());
        response.put("hp", character.getHp());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/combat/attack")
    public Map<String,String> attack(@RequestBody Map<String,String> body) {
        String attacker = body.get("attacker");
        String defender = body.get("defender");
        String mode = body.getOrDefault("mode", "AUTO");
        String log = gameService.attack(attacker, defender, mode);
        return Map.of("log", log);
    }

    @PostMapping("/combat/heal")
    public Map<String, String> heal(@RequestBody Map<String, Object> body) {
        String who = (String) body.get("name");
        int amount = (int) body.getOrDefault("amount", 0);
        String log = gameService.heal(who, amount);
        return Map.of("log", log);
    }


    @GetMapping("/status")
    public List<Map<String, Object>> getStatus() {
        return gameService.getStatus();
    }
}