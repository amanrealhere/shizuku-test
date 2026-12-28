package com.samsung.android.app.smartcapture.baseutil.aliveshot.constants;

import android.os.Environment;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class AliveShotConstants {

    /* JADX INFO: renamed from: a */
    public static final String f12832a;

    /* JADX INFO: renamed from: b */
    public static final String f12833b;

    /* JADX INFO: renamed from: c */
    public static final String f12834c;

    static {
        String str = Environment.getExternalStorageDirectory() + "/.tempAlive/";
        f12832a = str;
        f12833b = Environment.getExternalStorageDirectory() + "/aliveDebug.txt";
        f12834c = AbstractC10177l0.m19441g(str, "debug_red_outline.png");
    }
}
