package com.samsung.android.ocr;

import com.samsung.android.sdk.scs.base.ResultException;
import com.samsung.android.sdk.scs.base.tasks.TaskCompletionSource;
import com.samsung.android.sdk.scs.base.utils.Log;
import com.samsung.android.sdk.scs.p071ai.language.service.LanguageServiceExecutor;
import j10.C5988d;
import j20.AbstractC5996a0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6407l;
import kotlin.jvm.internal.C6417v;
import p099dq.AbstractC4012c;
import p224iv.InterfaceC5847k;
import p240jc.AbstractC6133j;
import p240jc.C6132i;
import p299m1.C7064p;
import p410qz.C8783q;

/* JADX INFO: renamed from: com.samsung.android.ocr.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC2834b {
    /* JADX INFO: renamed from: A */
    public static void m8480A(String str, String str2, String str3, Throwable th2) {
        AbstractC4012c.m11454f(str3, str + str2, th2);
    }

    /* JADX INFO: renamed from: B */
    public static void m8481B(StringBuilder sb2, float f11, String str, float f12, String str2) {
        sb2.append(f11);
        sb2.append(str);
        sb2.append(f12);
        sb2.append(str2);
    }

    /* JADX INFO: renamed from: C */
    public static void m8482C(HashMap map, C8783q c8783q) {
        map.put(c8783q, new C5988d(15));
    }

    /* JADX INFO: renamed from: D */
    public static void m8483D(C6132i c6132i, C6132i c6132i2, C6132i c6132i3, C6132i c6132i4, C6132i c6132i5) {
        AbstractC6133j.m13916a(c6132i);
        AbstractC6133j.m13916a(c6132i2);
        AbstractC6133j.m13916a(c6132i3);
        AbstractC6133j.m13916a(c6132i4);
        AbstractC6133j.m13916a(c6132i5);
    }

    /* JADX INFO: renamed from: a */
    public static float m8484a(float f11, float f12, float f13, float f14) {
        return ((f11 - f12) * f13) + f14;
    }

    /* JADX INFO: renamed from: b */
    public static int m8485b(int i11, int i12, int i13) {
        return (Integer.hashCode(i11) + i12) * i13;
    }

    /* JADX INFO: renamed from: c */
    public static int m8486c(int i11, int i12, int i13, int i14, int i15) {
        return Math.max(((i11 * i12) / i13) + i14, i15);
    }

    /* JADX INFO: renamed from: d */
    public static int m8487d(Number number, String str, String str2, String str3, String str4) {
        int iIntValue = number.intValue();
        AbstractC6405j.m14278f(str, str2);
        AbstractC6405j.m14278f(str3, str4);
        return iIntValue;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC5847k m8488e(Class cls, String str, String str2, int i11, C6417v c6417v) {
        return c6417v.mo14290e(new C6407l(cls, str, str2, i11));
    }

    /* JADX INFO: renamed from: f */
    public static AbstractC5996a0 m8489f(AbstractC5996a0 abstractC5996a0, AbstractC5996a0 abstractC5996a1, AbstractC5996a0 abstractC5996a2) {
        return abstractC5996a0.mo13724F().mo13730a(abstractC5996a1).mo13730a(abstractC5996a2);
    }

    /* JADX INFO: renamed from: g */
    public static ClassCastException m8490g(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    /* JADX INFO: renamed from: h */
    public static Object m8491h(int i11, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i11);
    }

    /* JADX INFO: renamed from: i */
    public static String m8492i(String str, String str2) {
        return str + str2;
    }

    /* JADX INFO: renamed from: j */
    public static String m8493j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* JADX INFO: renamed from: k */
    public static String m8494k(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* JADX INFO: renamed from: l */
    public static String m8495l(String str, C8783q c8783q) {
        return str + c8783q;
    }

    /* JADX INFO: renamed from: m */
    public static String m8496m(String str, C8783q c8783q, String str2) {
        return str + c8783q + str2;
    }

    /* JADX INFO: renamed from: n */
    public static String m8497n(StringBuilder sb2, boolean z9, char c11) {
        sb2.append(z9);
        sb2.append(c11);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: o */
    public static String m8498o(C6417v c6417v, Class cls, StringBuilder sb2) {
        sb2.append(c6417v.mo14287b(cls));
        return sb2.toString();
    }

    /* JADX INFO: renamed from: p */
    public static StringBuilder m8499p(String str, int i11, String str2, String str3, String str4) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i11);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
        return sb2;
    }

    /* JADX INFO: renamed from: q */
    public static StringBuilder m8500q(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        return sb2;
    }

    /* JADX INFO: renamed from: r */
    public static StringBuilder m8501r(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    /* JADX INFO: renamed from: s */
    public static StringBuilder m8502s(String str, String str2, String str3, int i11, int i12) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i11);
        sb2.append(str2);
        sb2.append(i12);
        sb2.append(str3);
        return sb2;
    }

    /* JADX INFO: renamed from: t */
    public static void m8503t(int i11, MOCRLang.C28321 c28321, String str, int i12, String str2) {
        c28321.put(str, Integer.valueOf(i11));
        c28321.put(str2, Integer.valueOf(i12));
    }

    /* JADX INFO: renamed from: u */
    public static void m8504u(int i11, TaskCompletionSource taskCompletionSource) {
        taskCompletionSource.setException(new ResultException(i11));
    }

    /* JADX INFO: renamed from: v */
    public static void m8505v(int i11, String str, TaskCompletionSource taskCompletionSource) {
        taskCompletionSource.setException(new ResultException(i11, str));
    }

    /* JADX INFO: renamed from: w */
    public static void m8506w(int i11, String str, String str2) {
        Log.m9291e(str2, str + i11);
    }

    /* JADX INFO: renamed from: x */
    public static void m8507x(long j11, String str, StringBuilder sb2) {
        sb2.append((Object) C7064p.m15313i(j11));
        sb2.append(str);
    }

    /* JADX INFO: renamed from: y */
    public static void m8508y(LanguageServiceExecutor languageServiceExecutor, StringBuilder sb2, String str) {
        sb2.append(languageServiceExecutor.isConnected());
        Log.m9293i(str, sb2.toString());
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ void m8509z(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }
}
