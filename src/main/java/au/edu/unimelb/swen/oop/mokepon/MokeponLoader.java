package au.edu.unimelb.swen.oop.mokepon;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

// Reads each Mokepon's name, image path, type, statistics, and skills
// from game properties and creates a list of Mokepon objects.
public final class MokeponLoader {

    private MokeponLoader() {}

    public static List<Mokepon> load(Properties properties) {

        List<Mokepon> mokepons = new ArrayList<>();

        for (int i = 0; ; i++) {
            String prefix = "mokepon." + i + ".";
            String name = properties.getProperty(prefix + "name");

            if (name == null) {
                break;
            }

            String imagePath = properties.getProperty(prefix + "image");
            MokeponType type = MokeponType.valueOf(properties.getProperty(prefix + "type"));
            int hp = Integer.parseInt(properties.getProperty(prefix + "hp"));
            int energy = Integer.parseInt(properties.getProperty(prefix + "energy"));
            int strength = Integer.parseInt(properties.getProperty(prefix + "strength"));
            int accuracy = Integer.parseInt(properties.getProperty(prefix + "accuracy"));
            int defence = Integer.parseInt(properties.getProperty(prefix + "defence"));
            int dodge = Integer.parseInt(properties.getProperty(prefix + "dodge"));

            List<String> skills = Arrays.asList(properties.
                getProperty(prefix + "skills").split("\\|"));

            Mokepon mokepon = new Mokepon(name, imagePath, type, hp, energy,
                strength, accuracy, defence, dodge, skills);

            mokepons.add(mokepon);

        }

        return mokepons;

    }

}

