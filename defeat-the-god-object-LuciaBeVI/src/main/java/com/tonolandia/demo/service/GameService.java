package com.tonolandia.demo.service;

import com.tonolandia.demo.domain.*;
import java.util.*;
import com.tonolandia.demo.domain.Character;
import org.springframework.stereotype.Service;

@Service
public class GameService {

    private final Map<String, Character> characters = new HashMap<>();

    public Character createCharacter(String name, String type) {
        Character character;
        switch (type.toUpperCase()) {
            case "GUERRERO" -> character = new Warrior(name);
            case "MAGO" -> character = new Mage(name);
            default -> character = new Warrior(name);
        }
        characters.put(name, character);
        return character;
    }

    public String attack(String attackerName, String defenderName, String mode) {
        Character attacker = characters.get(attackerName);
        Character defender = characters.get(defenderName);

        if (attacker == null || defender == null) return "Uno de los personajes no existe";

        int damage = GameUtils.calculateDamage(attacker.getType(), mode);
        defender.receiveDamage(damage);

        return attackerName + " ataca a " + defenderName + " por " + damage +
                " (HP " + defenderName + "=" + defender.getHp() + ")";
    }

    public String heal(String targetName, int amount) {
        Character who = characters.get(targetName);
        if (who == null) return "Personaje no encontrado";

        who.heal(amount);
        return targetName + " se cura +" + amount + " (HP=" + who.getHp() + ")";
    }

    public List<Map<String, Object>> getStatus() {
        List<Map<String, Object>> list = new ArrayList<>();
        for (Character c : characters.values()) {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("name", c.getName());
            map.put("type", c.getType());
            map.put("hp", c.getHp());
            list.add(map);
        }
        return list;
    }
}