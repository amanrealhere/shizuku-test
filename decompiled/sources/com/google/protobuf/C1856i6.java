package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import p004a3.C0076d;
import p004a3.C0080h;

/* JADX INFO: renamed from: com.google.protobuf.i6 */
/* JADX INFO: loaded from: classes.dex */
public class C1856i6 {

    /* JADX INFO: renamed from: a */
    public final C1757a4 f7654a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1759a6[] f7655b;

    /* JADX INFO: renamed from: c */
    public String[] f7656c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1784c6[] f7657d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f7658e = false;

    public C1856i6(C1757a4 c1757a4, String[] strArr) {
        this.f7654a = c1757a4;
        this.f7656c = strArr;
        this.f7655b = new InterfaceC1759a6[c1757a4.m3905n().size()];
        this.f7657d = new InterfaceC1784c6[c1757a4.m3907p().size()];
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1784c6 m4130a(C1856i6 c1856i6, C1926o4 c1926o4) {
        c1856i6.getClass();
        if (c1926o4.f7898s == c1856i6.f7654a) {
            return c1856i6.f7657d[c1926o4.f7894c];
        }
        throw new IllegalArgumentException("OneofDescriptor does not match message type.");
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC1759a6 m4131b(C1856i6 c1856i6, C1878k4 c1878k4) {
        c1856i6.getClass();
        if (c1878k4.f7728M != c1856i6.f7654a) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
        }
        if (c1878k4.f7734d.m4687U()) {
            throw new IllegalArgumentException("This type does not have extensions.");
        }
        return c1856i6.f7655b[c1878k4.f7733c];
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0035  */
    /* JADX INFO: renamed from: c */
    public C1856i6 mo4132c(Class cls, Class cls2) {
        String str;
        Class cls3;
        Class cls4;
        if (this.f7658e) {
            return this;
        }
        synchronized (this) {
            try {
                if (this.f7658e) {
                    return this;
                }
                int length = this.f7655b.length;
                int i11 = 0;
                while (i11 < length) {
                    C1878k4 c1878k4 = (C1878k4) this.f7654a.m3905n().get(i11);
                    C1926o4 c1926o4 = c1878k4.f7730X;
                    if (c1926o4 != null) {
                        int i12 = c1926o4.f7894c + length;
                        String[] strArr = this.f7656c;
                        if (i12 < strArr.length) {
                            str = strArr[i12];
                        } else {
                            str = null;
                        }
                    } else {
                        str = null;
                    }
                    if (c1878k4.m4213y()) {
                        if (c1878k4.m4203o() == EnumC1854i4.MESSAGE) {
                            if (c1878k4.m4209u()) {
                                new C1772b6(c1878k4, cls);
                                throw null;
                            }
                            this.f7655b[i11] = new C1808e6(this.f7656c[i11], cls, cls2);
                        } else if (c1878k4.m4203o() == EnumC1854i4.ENUM) {
                            this.f7655b[i11] = new C1796d6(c1878k4, this.f7656c[i11], cls, cls2);
                        } else {
                            this.f7655b[i11] = new C0080h(this.f7656c[i11], cls, cls2);
                        }
                        cls3 = cls;
                        cls4 = cls2;
                    } else if (c1878k4.m4203o() == EnumC1854i4.MESSAGE) {
                        cls3 = cls;
                        cls4 = cls2;
                        this.f7655b[i11] = new C1844h6(c1878k4, this.f7656c[i11], cls3, cls4, str, 0);
                    } else {
                        cls3 = cls;
                        cls4 = cls2;
                        if (c1878k4.m4203o() == EnumC1854i4.ENUM) {
                            this.f7655b[i11] = new C1820f6(c1878k4, this.f7656c[i11], cls3, cls4, str);
                        } else if (c1878k4.m4203o() == EnumC1854i4.STRING) {
                            this.f7655b[i11] = new C1844h6(c1878k4, this.f7656c[i11], cls3, cls4, str, 1);
                        } else {
                            this.f7655b[i11] = new C1832g6(c1878k4, this.f7656c[i11], cls3, cls4, str);
                        }
                    }
                    i11++;
                    cls = cls3;
                    cls2 = cls4;
                }
                Class cls5 = cls;
                Class cls6 = cls2;
                for (int i13 = 0; i13 < this.f7654a.m3907p().size(); i13++) {
                    C1757a4 c1757a4 = this.f7654a;
                    if (i13 < Collections.unmodifiableList(Arrays.asList(c1757a4.f7407Y).subList(0, c1757a4.f7408Z)).size()) {
                        this.f7657d[i13] = new C0076d(this.f7654a, this.f7656c[i13 + length], cls5, cls6);
                    } else {
                        this.f7657d[i13] = new C1772b6(this.f7654a, i13);
                    }
                }
                this.f7658e = true;
                this.f7656c = null;
                return this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
