package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.google.protobuf.q4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1950q4 {

    /* JADX INFO: renamed from: a */
    public static final Logger f7989a = Logger.getLogger(AbstractC1950q4.class.getName());

    /* JADX INFO: renamed from: b */
    public static final int[] f7990b = new int[0];

    /* JADX INFO: renamed from: c */
    public static final C1757a4[] f7991c = new C1757a4[0];

    /* JADX INFO: renamed from: d */
    public static final C1878k4[] f7992d = new C1878k4[0];

    /* JADX INFO: renamed from: e */
    public static final C1818f4[] f7993e = new C1818f4[0];

    /* JADX INFO: renamed from: f */
    public static final C1938p4[] f7994f = new C1938p4[0];

    /* JADX INFO: renamed from: g */
    public static final C1926o4[] f7995g = new C1926o4[0];

    /* JADX INFO: renamed from: h */
    public static final ConcurrentHashMap f7996h = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public static volatile C1947q1 f7997i = null;

    /* JADX INFO: renamed from: a */
    public static String m4488a(C1890l4 c1890l4, C1757a4 c1757a4, String str) {
        if (c1757a4 != null) {
            return c1757a4.f7411e + '.' + str;
        }
        String strM4247P = c1890l4.f7789c.m4247P();
        if (strM4247P.isEmpty()) {
            return str;
        }
        return strM4247P + '.' + str;
    }
}
