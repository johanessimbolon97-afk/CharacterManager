package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {
    private final ArrayList<Character> characters = new ArrayList<>();
    private int nextId = 1;

    public int getNextId() {
        return nextId++;
    }

    public void addCharacter(Character character) {
        characters.add(character);
    }

    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }
}
