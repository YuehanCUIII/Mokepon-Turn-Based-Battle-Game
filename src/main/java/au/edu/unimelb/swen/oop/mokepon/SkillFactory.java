package au.edu.unimelb.swen.oop.mokepon;

import java.util.ArrayList;
import java.util.List;
// Creates Skill objects from the exact skill names provided by game data.
public final class SkillFactory {

    private SkillFactory() {}

    public static List<Skill> createSkills(List<String> skillNames) {

        if (skillNames == null) {
            throw new IllegalArgumentException(
                "Skill name list cannot be null.");
        }

        List<Skill> skills = new ArrayList<>();

        for (String skillName : skillNames) {
            skills.add(createSkill(skillName));
        }

        return List.copyOf(skills);
    }


    public static Skill createSkill(String skillName) {

        if (skillName == null || skillName.isBlank()) {
            throw new IllegalArgumentException(
                "Skill name cannot be null or blank."
            );
        }

        switch (skillName) {
            case "Bite": return new Bite();

            case "Tackle": return new Tackle();

            case "Bunker": return new Bunker();

            case "Wait": return new Wait();

            case "Aim": return new Aim();

            case "Swole": return new Swole();

            case "Nimble": return new Nimble();

            case "Lance": return new Lance();

            case "Stun": return new Stun();

            case "Pocket Sand": return new PocketSand();

            default:
                throw new IllegalArgumentException(
                    "Unknown skill name: " + skillName);

        }
    }

}
