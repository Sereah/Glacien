package com.lunacattus.glacien.util;

import android.util.Log;

import androidx.annotation.NonNull;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Objects;

public class Logger {
    private static String baseTag = "";
    private static boolean showThread = false;

    private static final ThreadLocal<SimpleDateFormat> dateFormat = 
        ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()));

    private Logger() {}

    public static void initBaseTag(String tag) {
        initBaseTag(tag, true);
    }

    public static void initBaseTag(String tag, boolean show) {
        baseTag = tag;
        showThread = show;
    }

    public static void d(String message) { d("", message); }
    public static void d(String tag, String message) { log(message, LogLevel.DEBUG, tag); }

    public static void i(String message) { i("", message); }
    public static void i(String tag, String message) { log(message, LogLevel.INFO, tag); }

    public static void e(String message) { e("", message); }
    public static void e(String tag, String message) { log(message, LogLevel.ERROR, tag); }

    public static void box(String message) { box("", message, '='); }
    public static void box(String tag, String message) { box(tag, message, '='); }

    public static void box(String tag, String message, char borderChar) {
        String[] lines = message.split("\n");
        int padding = 2;
        int maxLen = 0;
        for (String line : lines) {
            maxLen = Math.max(maxLen, line.length());
        }

        int contentWidth = maxLen + padding * 2;
        String border = repeatChar(borderChar, contentWidth + 4);

        StringBuilder boxed = new StringBuilder();
        boxed.append("\n").append(border).append("\n");
        boxed.append(repeatChar(' ', contentWidth + 2)).append("\n");

        for (String line : lines) {
            String padded = repeatChar(' ', padding) + padEnd(line, maxLen) + repeatChar(' ', padding);
            boxed.append("  ").append(padded).append("  \n");
        }

        boxed.append(repeatChar(' ', contentWidth + 2)).append("\n");
        boxed.append(border).append("\n");

        log(boxed.toString(), LogLevel.INFO, tag);
    }

    @NonNull
    public static String getArray(byte[] bytes, int offset, int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = offset; i < length; i++) {
            String tmp = Integer.toHexString(255 & bytes[i]);
            if (tmp.length() == 1) sb.append("0");
            sb.append(tmp).append(" ");
        }
        return sb.toString().trim();
    }

    private static void log(String message, LogLevel level, String tag) {
        String timestamp = Objects.requireNonNull(dateFormat.get()).format(new Date());
        String threadName = Thread.currentThread().getName();
        
        StringBuilder tagBuilder = new StringBuilder(baseTag);
        tagBuilder.append(" [").append(timestamp).append("]");
        if (showThread) {
            tagBuilder.append(" [").append(threadName).append("]");
        }
        if (tag != null && !tag.isEmpty()) {
            tagBuilder.append(" [").append(tag).append("]");
        }

        String finalTag = tagBuilder.toString();
        switch (level) {
            case INFO: Log.i(finalTag, message); break;
            case WARN: Log.w(finalTag, message); break;
            case ERROR: Log.e(finalTag, message); break;
            case DEBUG: Log.d(finalTag, message); break;
            case VERBOSE: Log.v(finalTag, message); break;
        }
    }

    @NonNull
    private static String repeatChar(char c, int count) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) sb.append(c);
        return sb.toString();
    }

    private static String padEnd(@NonNull String str, int length) {
        if (str.length() >= length) return str;
        return str + repeatChar(' ', length - str.length());
    }

    private enum LogLevel { INFO, WARN, ERROR, DEBUG, VERBOSE }
}