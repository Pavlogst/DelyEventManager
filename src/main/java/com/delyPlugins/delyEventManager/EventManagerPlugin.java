package com.delyPlugins.delyEventManager;

import com.delyPlugins.delyEventManager.eventController.Event;
import com.delyPlugins.delyEventManager.eventController.EventManager;
import com.delyPlugins.delyEventManager.eventController.EventUtil;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class EventManagerPlugin extends JavaPlugin {


    public EventManager eventManager;
    public EventUtil eventUtil;
    public static EventManagerPlugin instance;
    @Override
    public void onEnable() {
        saveDefaultConfig();
        instance = this;
        eventUtil = new EventUtil(this, getConfig().getConfigurationSection("global").getInt("countdown"));
        eventManager = new EventManager(getConfig().getConfigurationSection("events"));
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            eventUtil.tick();
        }, 0L, 20L);
        getLogger().info("DelyEventManager включён!");
    }
    @Override
    public void onDisable() {
        getLogger().info("DelyEventManager выключён!");

    }

    public EventManager getEventManager() {
        return eventManager;
    }
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        if (command.getName().equalsIgnoreCase("event")) {

            if (args.length == 0) {
                sender.sendMessage("§e/event delay");
                return true;
            }

            if (args[0].equalsIgnoreCase("delay")) {

                List<String> messages;

                if (eventUtil.isEventActive()) {
                    Event event = eventUtil.getActiveEvent();
                    messages = getConfig().getStringList("messages.activeEvent");

                    for (String message : messages) {

                        message = message.replace("%cordinates%",
                                event.getXPlaceholder() + " " +
                                        event.getYPlaceholder() + " " +
                                        event.getZPlaceholder());

                        message = message.replace("%eventName%", event.getName());
                        message = message.replace("%time%", String.valueOf(eventUtil.getTimeLeft()));

                        if (sender instanceof org.bukkit.entity.Player player) {
                            message = PlaceholderAPI.setPlaceholders(player, message);
                        }

                        message = ColorUtil.colorize(message);
                        sender.sendMessage(message);
                    }

                } else {

                    messages = getConfig().getStringList("messages.noEvent");

                    for (String message : messages) {
                        message = message.replace("%eventDelay%",
                                String.valueOf(eventUtil.getCountdown()));

                        message = ColorUtil.colorize(message);
                        sender.sendMessage(message);
                    }
                }

                return true;
            }

            return true;
        }

        if (command.getName().equalsIgnoreCase("delyEventManager")) {

            if (args.length == 0) {
                sender.sendMessage("§eИспользование:");
                sender.sendMessage("§f/delyEventManager reload");
                sender.sendMessage("§f/delyEventManager start %event%");
                return true;
            }

            if (args[0].equalsIgnoreCase("reload")) {

                if (!sender.hasPermission("delyEventManager.admin")) {
                    sender.sendMessage("§cУ вас нет прав на использование этой команды.");
                    return true;
                }

                reloadPlugin();
                sender.sendMessage("§aПлагин успешно перезагружен!");
                return true;
            }
            if (args[0].equalsIgnoreCase("start")) {

                if (!sender.hasPermission("delyEventManager.admin")) {
                    sender.sendMessage("§cУ вас нет прав на использование этой команды.");
                    return true;
                }
                if (args.length < 2) {
                    sender.sendMessage("§cИспользование: /delyEventManager start <event>");
                    return true;
                }

                String eventName = args[1];
                Event event = eventManager.getEvent(eventName);
                if (event == null) {
                    sender.sendMessage("§cБрух такого ивента нету...");
                    return true;
                }
                if(eventUtil.isEventActive()) {
                    sender.sendMessage("§cБро ивент уже идёт ничего не могу сделать");
                    return true;
                }
                eventUtil.startEvent(event);
                sender.sendMessage("§aИвент успешно запущен!");
                return true;
            }
            sender.sendMessage("§cНеизвестная подкоманда!");
            return true;
        }

        return false;
    }

    public void reloadPlugin() {
        reloadConfig();
        Bukkit.getScheduler().cancelTasks(this);
        eventUtil = new EventUtil(this, getConfig().getConfigurationSection("global").getInt("countdown"));
        eventManager = new EventManager(getConfig().getConfigurationSection("events"));
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            eventUtil.tick();
        }, 0L, 20L);    }
}
