package DesignPatterns.PrototypeAndRegistry;

import java.util.HashMap;

public class CharacterRegistry {

    private HashMap<String, Character> characterRegistry;

    // Registry -> store a temple of Character/HumanCharacter/PlantCharacter to copy for other similar objects

    public CharacterRegistry(){
        characterRegistry = new HashMap<>();
    }

    public void register(String key, Character character){
        characterRegistry.put(key, character);
        System.out.println("Registered " + key + " Character into the Hashmap");
    }

    public Character get(String key){
        // we are not directly handing over the template created,
        // instead we will copy the template object using Prototype and send it to the client
        return characterRegistry.get(key).copy();
    }

    public void remove(String key){
        characterRegistry.remove(key);
    }
}
