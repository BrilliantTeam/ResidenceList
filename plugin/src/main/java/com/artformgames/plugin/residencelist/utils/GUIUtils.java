package com.artformgames.plugin.residencelist.utils;

import cc.carm.lib.easyplugin.gui.GUIType;
import com.artformgames.plugin.residencelist.conf.PluginConfig;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

public class GUIUtils {

    private GUIUtils() {
        throw new UnsupportedOperationException();
    }

    public static GUIType detailsType() {
        return PluginConfig.SETTINGS.ENABLE_RATING.getNotNull() ? GUIType.SIX_BY_NINE : GUIType.THREE_BY_NINE;
    }

    public static int[] rateSlots() {
        if (!PluginConfig.SETTINGS.ENABLE_RATING.getNotNull()) return new int[0];
        return IntStream.rangeClosed(28, 52).filter(slot -> slot % 9 != 0 && slot % 9 != 8).toArray();
    }

    public static List<String> sortContent(String content) {
        return sortContent(content, PluginConfig.SETTINGS.LETTERS_PRE_LINE.getNotNull());
    }

    public static List<String> sortContent(String content, int lineLength) {
        List<String> lore = new ArrayList<>();
        if (content == null || content.isBlank()) return lore;

        content = content.replaceAll(Pattern.quote("§"), "&");// Prevent color problems

        int length = content.length();
        int lines = length / lineLength + (length % lineLength == 0 ? 0 : 1);
        for (int i = 0; i < lines; i++) {
            int start = i * lineLength;
            int end = Math.min((i + 1) * lineLength, length);
            lore.add(content.substring(start, end));
        }

        return lore;
    }

}
