package com.example.memo.singleton;

public class MemoSettings {
    private static final MemoSettings INSTANCE = new MemoSettings();
    private int pageSize = 10;

    private MemoSettings() {}

    public static MemoSettings getInstance() {
        return INSTANCE;
    }

    public static void main(String[] args) {
        var first = MemoSettings.getInstance();
        var second = MemoSettings.getInstance();

        System.out.println(first == second); // true
        first.pageSize = 20;
        System.out.println(second.pageSize); // 20
    }
}
