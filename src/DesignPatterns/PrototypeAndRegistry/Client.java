package DesignPatterns.PrototypeAndRegistry;

public class Client {

    public static void main(String[] args) {

        Character character = new Character("1", "XYZ", 100, "SomeImage");

        HumanCharacter humanCharacter = new HumanCharacter("2", "Hume", 50, "some");

        PlantCharacter plantCharacter = new PlantCharacter("3", "Groot", 200, "image");

        // Registry

        // similar way we can create explicit HumanCharacterRegistry or PlantCharacterRegistry as well

        CharacterRegistry characterRegistry = new CharacterRegistry();
        characterRegistry.register("Normal", character);
        characterRegistry.register("Human", humanCharacter);
        characterRegistry.register("Plant", plantCharacter);

        System.out.println(characterRegistry.get("Human").getName());

        PlantCharacter plantCharacter1 = (PlantCharacter) characterRegistry.get("Plant");


        someMethod(character);
        someMethod(humanCharacter);
        someMethod(plantCharacter);


    }

    public static void someMethod(Character character){
//        Character character1 = new Character(character);
        // can you create copy of yourself and give it to character1
        Character character1 = character.copy();
        System.out.println(character1.getName());
    }
}
