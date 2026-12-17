package com.example.memo.singleton;

public class MemoSettings {
    // 객체를 미리 생성하기
    // 클래스 외부접근 불가하게 설정 = private
    // 인스턴스와 관계없이 클래스에 하나만 존재 = static
    // 다른 객체를 참조하도록 재할당하는것 방지 = final
    // new MemoSettings() 실제 객체 하나를 생성!
    private static final MemoSettings INSTANCE = new MemoSettings();
    private int pageSize = 10;

    // 핵심포인트 -> 외부에서 객체 생성을 제한
    private MemoSettings() {}

    // 객체 없이 static으로, 객체를 하나 가져갈수있도록 메서드 제공하기
    public static MemoSettings getInstance() {
        return INSTANCE;
    }

    public static void main(String[] args) {
        var first = MemoSettings.getInstance();
        var second = MemoSettings.getInstance();

        // 동일객체인지 확인하기!
        // first, second, INSTANCE 모두 참조변수로, Heap의 MemoSetting객체 가리킴
        System.out.println(first == second); // true
        first.pageSize = 20;
        System.out.println(second.pageSize); // 20
    }
}
