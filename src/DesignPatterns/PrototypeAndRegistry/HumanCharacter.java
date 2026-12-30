package DesignPatterns.PrototypeAndRegistry;

public class HumanCharacter extends Character{

    public HumanCharacter(String id, String name, int power, String icon) {
        super(id, name, power, icon);
    }

    public HumanCharacter(HumanCharacter other) {
        super(other);
        // copy anything as well
    }

    @Override
    public HumanCharacter copy() {
        // doing explicit typecasting
        System.out.println("Human character copy is called");
        HumanCharacter humanCharacter = new HumanCharacter(this);
        return humanCharacter;
    }
}
