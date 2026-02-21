package com.delyPlugins.delyEventManager.eventController;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EventManager {
    public List<Event> eventList = new ArrayList<>();
    public EventManager(ConfigurationSection events) {
        if (events != null) {
            eventList.clear();

            for (String key : events.getKeys(false)) {
                ConfigurationSection i = events.getConfigurationSection(key);
                if (i == null) continue;

                String id = key;
                String name = i.getString("eventName");
                int duration = i.getInt("duration");
                ConfigurationSection place = i.getConfigurationSection("placeholders");
                String xPlaceholder = place.getString("x");
                String yPlaceholder = place.getString("y");
                String zPlaceholder = place.getString("z");
                List<String> commandsOnStart = i.getStringList("commands_on_start");
                Event event = new Event(name, duration, xPlaceholder, yPlaceholder, zPlaceholder, id, commandsOnStart);
                eventList.add(event);
            }
        }
    }

    public Event getEvent(String id) {
        for (Event event : eventList) {
            if(event.getId().equals(id)){
                return event;
            }
        }
        return null;
    }
    public Event getRandomEvent() {
        Random rand = new Random();
        return eventList.get(rand.nextInt(eventList.size()));
    }
}
