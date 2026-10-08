package au.edu.unimelb.swen.oop.mokepon;

// Defines the shared name, energy cost, and behavior of all skills
public abstract class Skill {

    private final String skillName;
    private final int energyCost;

    public Skill(String skillName, int energyCost) {

        this.skillName = skillName;
        this.energyCost = energyCost;

    }

    // Checks whether the user has enough energy to use this skill
    public boolean canUseEffect(Combatant user) {return user.canAfford(energyCost);}

    // Applies the skill's effect and returns its battle log message
    public abstract String skillEffect(Combatant user, Combatant target);

    public String getName() {return skillName;}
    public int getEnergyCost() {return energyCost;}

}
