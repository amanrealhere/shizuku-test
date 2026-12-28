package com.samsung.android.sdk.routines.p070v3.data;

/* JADX INFO: loaded from: classes2.dex */
public class RoutineInfo {

    /* JADX INFO: renamed from: a */
    public final String f17969a;

    /* JADX INFO: renamed from: b */
    public final String f17970b;

    public RoutineInfo(String str, String str2) {
        this.f17969a = str;
        this.f17970b = str2;
    }

    public static RoutineInfo newInstance(String routineId, String name) {
        return new RoutineInfo(routineId, name);
    }

    public String getId() {
        return this.f17969a;
    }

    public String getName() {
        return this.f17970b;
    }
}
