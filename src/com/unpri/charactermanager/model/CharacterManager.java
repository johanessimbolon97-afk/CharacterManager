package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CharacterManager {

    public static final int MAX_ROSTER_SIZE = 20;

    private final List<Character> characters = new ArrayList<>();
    private int nextId = 1;

    public int getNextId() {
        return nextId++;
    }

    public List<Character> getAllCharacters() {
        return Collections.unmodifiableList(characters);
    }

    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }
        String normalized = name.trim();
        for (Character character : characters) {
            if (character.getName() != null
                    && character.getName().trim().equalsIgnoreCase(normalized)) {
                return true;
            }
        }
        return false;
    }

    public void addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null.");
        }
        if (characters.size() >= MAX_ROSTER_SIZE) {
            throw new IllegalStateException(
                    "Roster sudah penuh (maksimal " + MAX_ROSTER_SIZE + " karakter)."
            );
        }
        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                    "Nama karakter \"" + character.getName().trim() + "\" sudah digunakan."
            );
        }
        characters.add(character);
    }
}