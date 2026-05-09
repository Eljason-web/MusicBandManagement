package org.example.commands;

import org.example.collection.Coordinates;
import org.example.collection.MusicBand;
import org.example.collection.MusicGenre;
import org.example.managers.CollectionManager;

import java.time.LocalDateTime;

public class UpdateId implements Commands{

    private final CollectionManager manager;

    public UpdateId(CollectionManager manager) {
        this.manager = manager;
    }

    @Override
    public void execute() {
        System.out.println(" Error: update requires arguments");
        System.out.println(" Usage: updated <id> {name:...,genre:...,year:...,members:...}");
    }

    @Override
    public void execute(String arg) {
        if (arg == null || arg.trim().isEmpty()) {
            execute();
            return;
        }

        try {

            String[] parts = arg.trim().split("\\s+, 2");
            if (parts.length < 2) {
                System.out.println(" Error: Missing element data");
                System.out.println(" Usage: update <id> {name:...,genre:...,year:...,members:...}");
                return;
            }

            int id;
            try {
                id = Integer.parseInt(parts[0].trim());
            } catch (NumberFormatException e) {
                System.out.println(" Error: ID must be a valid integer");
                return;
            }

            String elementData = parts[1].trim();
            MusicBand updatedBand = parseMusicBandId(id, elementData);

            String result = manager.updateMusicBandById(id, updatedBand);
            System.out.println(result);
        } catch (Exception e) {
            System.out.println(" Error: " + e.getMessage());
        }
    }

    private MusicBand parseMusicBandId(int id, String data) {
        data = data.replace("{","").replace("}","");

        String name = "Unknown";
        MusicGenre genre = MusicGenre.ROCK;
        int year = 2000;
        int members = 1;

        String[] fields = data.split(",");
        for (String field : fields) {
            String[] keyValue = field.trim().split(":",2);
            if(keyValue.length == 2) {
                String value = keyValue[1].trim();
                String key = keyValue [0].trim();

                switch (key){
                    case "name":
                        name = value;
                        break;
                    case "genre":
                        genre = MusicGenre.valueOf(value.toUpperCase());
                        break;
                    case "year":
                        year = Integer.parseInt(value);
                        break;
                    case "members":
                        members = Integer.parseInt(value);
                        break;
                }
            }

        }
        return new MusicBand(
                id,
                name,
                new Coordinates(0,0),
                LocalDateTime.now(),
                members,
                0,
                "Description"
        )

    }
}
