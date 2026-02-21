package com.delyPlugins.delyEventManager.eventController;

import com.delyPlugins.delyEventManager.EventManagerPlugin;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class EventUtil {


    private Event activeEvent;
    private int timeLeft;
    private int countdown;
    private int globalCountdown;
    private final EventManagerPlugin plugin;


    public EventUtil(EventManagerPlugin plugin, int globalCountdown) {
        this.plugin = plugin;
        countdown = globalCountdown;
        this.globalCountdown = globalCountdown;
    }


    public boolean isEventActive() {
        return activeEvent != null;
    }

    public Event getActiveEvent() {
        return activeEvent;
    }

    public int getCountdown() {
        return countdown;
    }

    public int getTimeLeft() {
        return timeLeft;
    }



    public void startEvent(Event event) {
        if (isEventActive()) return;

        this.activeEvent = event;
        this.timeLeft = event.getDuration();

        for (String cmd : event.getCommandsOnStart()) {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), cmd);
        }
    }


    public void stopEvent() {
        this.activeEvent = null;
        countdown = globalCountdown;
    }

    public void tick() {
        if (isEventActive()) {
            timeLeft--;

            if (timeLeft <= 0) {
                stopEvent();
            }
            return;
        }
        countdown--;
        if (countdown <= 0) {
            Event random = EventManagerPlugin.instance.getEventManager().getRandomEvent();
            startEvent(random);
        }
    }
}
