package com.klyzz1x.kaze.util;

import java.util.ArrayDeque;
import java.util.Deque;

/** Свой счётчик FPS + история для спарклайна. */
public class FpsCounter {
    private static final Deque<Integer> history = new ArrayDeque<>();
    private static int current = 0;
    private static long lastFrame = System.nanoTime();
    private static long lastSecond = System.nanoTime();
    private static int frames = 0;

    public static void onFrame() {
        frames++;
        long now = System.nanoTime();
        if (now - lastSecond >= 1_000_000_000L) {
            current = frames;
            frames = 0;
            lastSecond = now;
            history.addLast(current);
            if (history.size() > 60) history.removeFirst();
        }
        lastFrame = now;
    }

    public static int get() { return current; }
    public static int[] history(int n) {
        Integer[] arr = history.toArray(new Integer[0]);
        int start = Math.max(0, arr.length - n);
        int[] out = new int[n];
        for (int i = 0; i < n; i++) out[i] = arr.length == 0 ? 0 : arr[Math.min(arr.length - 1, start + i)];
        return out;
    }
}
