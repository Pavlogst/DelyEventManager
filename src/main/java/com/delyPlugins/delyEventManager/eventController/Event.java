package com.delyPlugins.delyEventManager.eventController;

import java.util.ArrayList;
import java.util.List;

public class Event {
    private final String name;
    private final String id;
    private final int duration;
    private final String xPlaceholder;
    private final String yPlaceholder;
    private final String zPlaceholder;
    private final List<String> commandsOnStart;

    public Event(String name, int duration, String xPlaceholder, String yPlaceholder, String zPlaceholder, String id, List<String> commandsOnStart) {
        this.name = name;
        this.id = id;
        this.duration = duration;
        this.xPlaceholder = xPlaceholder;
        this.yPlaceholder = yPlaceholder;
        this.zPlaceholder = zPlaceholder;
        this.commandsOnStart = commandsOnStart;
    }
    public String getName() {
        return name;
    }
    public int getDuration() {
        return duration;
    }
    public String getXPlaceholder() {
        return xPlaceholder;
    }
    public String getYPlaceholder() {
        return yPlaceholder;
    }
    public String getId(){
        return id;
    }
    public String getZPlaceholder() {
        return zPlaceholder;
    }
    public List<String> getCommandsOnStart() {
        return commandsOnStart;
    }

}
