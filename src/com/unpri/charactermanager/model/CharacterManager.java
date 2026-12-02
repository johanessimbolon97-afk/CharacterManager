package com.unpri.charactermanager.model;

import java.util.ArrayList;

public class CharacterManager {
    private final ArrayList<Character> characters = new ArrayList<>();

    public void addCharacter(Character character) {
        characters.add(character);
    }

    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }
}
