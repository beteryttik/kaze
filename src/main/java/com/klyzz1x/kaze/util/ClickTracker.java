package com.klyzz1x.kaze.util;

import java.util.ArrayDeque;
import java.util.Deque;

/** CPS: клики в секунду, ЛКМ и ПКМ отдельно. */
public class ClickTracker {
    private static final Deque<Long> left = new ArrayDeque<>();
    private static final Deque<Long> right = new ArrayDeque<>();
    public static void onLeftClick() { push(left); }
    public static void onRightClick() { push(right); }
    private static void push(Deque<Long> q) {
        long now = System.currentTimeMillis();
        q.addLast(now);
        while (!q.isEmpty() && now - q.peekFirst() > 1000) q.removeFirst();
    }
    private static int rate(Deque<Long> q) {
        long now = System.currentTimeMillis();
        while (!q.isEmpty() && now - q.peekFirst() > 1000) q.removeFirst();
        return q.size();
    }
    public static int cps() { return rate(left); }
    public static int rightCps() { return rate(right); }
}
