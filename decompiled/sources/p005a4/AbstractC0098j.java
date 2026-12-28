package p005a4;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p301m3.AbstractC7144g;
import p301m3.C7145h;
import p367p5.C8164u0;
import p522w9.AbstractC11001cd;
import p600z.C12938f0;

/* JADX INFO: renamed from: a4.j */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0098j {

    /* JADX INFO: renamed from: a */
    public static final C8164u0 f262a = new C8164u0(16);

    /* JADX INFO: renamed from: b */
    public static final ThreadPoolExecutor f263b;

    /* JADX INFO: renamed from: c */
    public static final Object f264c;

    /* JADX INFO: renamed from: d */
    public static final C12938f0 f265d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new ThreadFactoryC0102n(0));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f263b = threadPoolExecutor;
        f264c = new Object();
        f265d = new C12938f0(0);
    }

    /* JADX INFO: renamed from: a */
    public static String m303a(int i11, List list) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < list.size(); i12++) {
            sb2.append(((C0094f) list.get(i12)).f252g);
            sb2.append("-");
            sb2.append(i11);
            if (i12 < list.size() - 1) {
                sb2.append(";");
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static C0097i m304b(String str, Context context, List list, int i11) {
        int i12;
        Typeface typefaceM15482a;
        C8164u0 c8164u0 = f262a;
        Trace.beginSection(AbstractC11001cd.m20352a("getFontSync"));
        try {
            Typeface typeface = (Typeface) c8164u0.m17290h(str);
            if (typeface != null) {
                C0097i c0097i = new C0097i(typeface);
                Trace.endSection();
                return c0097i;
            }
            try {
                C0099k c0099kM300a = AbstractC0093e.m300a(context, list);
                List list2 = (List) c0099kM300a.f268c;
                int i13 = c0099kM300a.f267b;
                if (i13 == 0) {
                    C0100l[] c0100lArr = (C0100l[]) list2.get(0);
                    if (c0100lArr == null || c0100lArr.length == 0) {
                        i12 = 1;
                    } else {
                        int length = c0100lArr.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 >= length) {
                                i12 = 0;
                                break;
                            }
                            int i15 = c0100lArr[i14].f274f;
                            if (i15 != 0) {
                                if (i15 >= 0) {
                                    i12 = i15;
                                    break;
                                }
                                i12 = -3;
                                break;
                            }
                            i14++;
                        }
                    }
                } else {
                    if (i13 != 1) {
                        i12 = -3;
                        break;
                    }
                    i12 = -2;
                }
                if (i12 != 0) {
                    C0097i c0097i2 = new C0097i(i12);
                    Trace.endSection();
                    return c0097i2;
                }
                if (list2.size() > 1) {
                    C7145h c7145h = AbstractC7144g.f30407a;
                    Trace.beginSection(AbstractC11001cd.m20352a("TypefaceCompat.createFromFontInfoWithFallback"));
                    try {
                        typefaceM15482a = AbstractC7144g.f30407a.m15490a(context, list2, i11);
                        Trace.endSection();
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                } else {
                    typefaceM15482a = AbstractC7144g.m15482a(context, (C0100l[]) list2.get(0), i11);
                }
                if (typefaceM15482a == null) {
                    C0097i c0097i3 = new C0097i(-3);
                    Trace.endSection();
                    return c0097i3;
                }
                c8164u0.m17294l(str, typefaceM15482a);
                C0097i c0097i4 = new C0097i(typefaceM15482a);
                Trace.endSection();
                return c0097i4;
            } catch (PackageManager.NameNotFoundException unused) {
                C0097i c0097i5 = new C0097i(-1);
                Trace.endSection();
                return c0097i5;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            throw th3;
        }
    }
}
