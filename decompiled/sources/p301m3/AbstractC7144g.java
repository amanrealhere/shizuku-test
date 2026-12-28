package p301m3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p004a3.C0080h;
import p005a4.AbstractC0098j;
import p005a4.C0094f;
import p005a4.C0096h;
import p005a4.C0097i;
import p005a4.C0100l;
import p005a4.CallableC0095g;
import p005a4.ExecutorC0103o;
import p005a4.RunnableC0089a;
import p005a4.RunnableC0090b;
import p005a4.RunnableC0104p;
import p261kb.RunnableC6343c;
import p276l3.AbstractC6550b;
import p276l3.C6553e;
import p276l3.C6554f;
import p276l3.C6555g;
import p276l3.InterfaceC6552d;
import p367p5.C8164u0;
import p522w9.AbstractC11001cd;
import p600z.C12938f0;
import tm.C9809a;

/* JADX INFO: renamed from: m3.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7144g {

    /* JADX INFO: renamed from: a */
    public static final C7145h f30407a;

    /* JADX INFO: renamed from: b */
    public static final C8164u0 f30408b;

    /* JADX INFO: renamed from: c */
    public static Paint f30409c;

    static {
        Trace.beginSection(AbstractC11001cd.m20352a("TypefaceCompat static init"));
        C7145h c7145h = new C7145h();
        new ConcurrentHashMap();
        f30407a = c7145h;
        f30408b = new C8164u0(16);
        f30409c = null;
        Trace.endSection();
    }

    /* JADX INFO: renamed from: a */
    public static Typeface m15482a(Context context, C0100l[] c0100lArr, int i11) {
        Trace.beginSection(AbstractC11001cd.m20352a("TypefaceCompat.createFromFontInfo"));
        try {
            C7145h c7145h = f30407a;
            c7145h.getClass();
            Typeface typefaceBuild = null;
            try {
                FontFamily fontFamilyM15491c = c7145h.m15491c(c0100lArr, context.getContentResolver());
                if (fontFamilyM15491c != null) {
                    typefaceBuild = new Typeface.CustomFallbackBuilder(fontFamilyM15491c).setStyle(C7145h.m15488b(fontFamilyM15491c, i11).getStyle()).build();
                }
            } catch (Exception e2) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
            }
            Trace.endSection();
            return typefaceBuild;
        } catch (Throwable th2) {
            Trace.endSection();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x02ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:131:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static Typeface m15483b(Context context, InterfaceC6552d interfaceC6552d, Resources resources, int i11, String str, int i12, int i13, AbstractC6550b abstractC6550b, boolean z9) {
        Typeface typefaceBuild;
        FontFamily fontFamilyBuild;
        int i14 = 3;
        int i15 = -3;
        Typeface typefaceBuild2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        if (interfaceC6552d instanceof C6555g) {
            C6555g c6555g = (C6555g) interfaceC6552d;
            String str2 = c6555g.f28697d;
            int i16 = 1;
            if (TextUtils.isEmpty(str2) || (typefaceBuild = m15486e(str2)) == null) {
                ArrayList arrayList = c6555g.f28694a;
                if (arrayList.size() != 1) {
                    int i17 = 0;
                    while (true) {
                        if (i17 >= arrayList.size()) {
                            Typeface.CustomFallbackBuilder customFallbackBuilder = null;
                            int i18 = 0;
                            while (true) {
                                if (i18 < arrayList.size()) {
                                    C0094f c0094f = (C0094f) arrayList.get(i18);
                                    if (i18 == arrayList.size() - 1 && TextUtils.isEmpty(c0094f.f251f)) {
                                        customFallbackBuilder.setSystemFallback(c0094f.f250e);
                                    } else {
                                        String str3 = c0094f.f250e;
                                        String str4 = c0094f.f251f;
                                        Font fontM15487f = m15487f(m15486e(str3));
                                        if (fontM15487f == null) {
                                            Log.w("TypefaceCompat", "Unable identify the primary font for " + c0094f.f250e + ". Falling back to provider font.");
                                        } else {
                                            if (TextUtils.isEmpty(str4)) {
                                                try {
                                                    fontFamilyBuild = new FontFamily.Builder(new Font.Builder(fontM15487f).setFontVariationSettings(str4).build()).build();
                                                } catch (IOException unused) {
                                                    Log.e("TypefaceCompat", "Failed to clone Font instance. Fall back to provider font.");
                                                }
                                            } else {
                                                fontFamilyBuild = new FontFamily.Builder(fontM15487f).build();
                                            }
                                            if (customFallbackBuilder == null) {
                                                customFallbackBuilder = new Typeface.CustomFallbackBuilder(fontFamilyBuild);
                                            } else {
                                                customFallbackBuilder.addCustomFallback(fontFamilyBuild);
                                            }
                                            i18++;
                                        }
                                    }
                                }
                                typefaceBuild = customFallbackBuilder.build();
                                break;
                            }
                        }
                        if (m15486e(((C0094f) arrayList.get(i17)).f250e) != null) {
                            i17++;
                        }
                        typefaceBuild = null;
                        break;
                    }
                }
                typefaceBuild = m15486e(((C0094f) arrayList.get(0)).f250e);
            }
            if (typefaceBuild != null) {
                if (abstractC6550b != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC6343c(i14, abstractC6550b, typefaceBuild));
                }
                f30408b.m17294l(m15485d(resources, i11, str, i12, i13), typefaceBuild);
                return typefaceBuild;
            }
            Object[] objArr6 = !z9 ? abstractC6550b != null : c6555g.f28696c != 0;
            int i19 = z9 ? c6555g.f28695b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            C9809a c9809a = new C9809a(26, (boolean) (objArr5 == true ? 1 : 0));
            c9809a.f40245b = abstractC6550b;
            ArrayList arrayList2 = c6555g.f28694a;
            ExecutorC0103o executorC0103o = new ExecutorC0103o(handler, 0);
            C0080h c0080h = new C0080h(i16, c9809a, executorC0103o);
            if (objArr6 != true) {
                String strM303a = AbstractC0098j.m303a(i13, arrayList2);
                Typeface typeface = (Typeface) AbstractC0098j.f262a.m17290h(strM303a);
                if (typeface != null) {
                    executorC0103o.execute(new RunnableC0089a((int) (objArr2 == true ? 1 : 0), (Object) c9809a, (Object) typeface));
                    typefaceBuild2 = typeface;
                } else {
                    C0096h c0096h = new C0096h(objArr == true ? 1 : 0, c0080h);
                    synchronized (AbstractC0098j.f264c) {
                        try {
                            C12938f0 c12938f0 = AbstractC0098j.f265d;
                            ArrayList arrayList3 = (ArrayList) c12938f0.get(strM303a);
                            if (arrayList3 != null) {
                                arrayList3.add(c0096h);
                            } else {
                                ArrayList arrayList4 = new ArrayList();
                                arrayList4.add(c0096h);
                                c12938f0.put(strM303a, arrayList4);
                                CallableC0095g callableC0095g = new CallableC0095g(strM303a, context, arrayList2, i13, 1);
                                ThreadPoolExecutor threadPoolExecutor = AbstractC0098j.f263b;
                                C0096h c0096h2 = new C0096h(i16, strM303a);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                RunnableC0104p runnableC0104p = new RunnableC0104p();
                                runnableC0104p.f280b = callableC0095g;
                                runnableC0104p.f281c = c0096h2;
                                runnableC0104p.f282d = handler2;
                                threadPoolExecutor.execute(runnableC0104p);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } else {
                if (arrayList2.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                C0094f c0094f2 = (C0094f) arrayList2.get(0);
                C8164u0 c8164u0 = AbstractC0098j.f262a;
                String strM303a2 = AbstractC0098j.m303a(i13, List.of(c0094f2));
                Typeface typeface2 = (Typeface) AbstractC0098j.f262a.m17290h(strM303a2);
                if (typeface2 != null) {
                    executorC0103o.execute(new RunnableC0089a((int) (objArr4 == true ? 1 : 0), (Object) c9809a, (Object) typeface2));
                    typefaceBuild2 = typeface2;
                } else if (i19 == -1) {
                    C0097i c0097iM304b = AbstractC0098j.m304b(strM303a2, context, List.of(c0094f2), i13);
                    c0080h.m260D(c0097iM304b);
                    typefaceBuild2 = c0097iM304b.f260a;
                } else {
                    try {
                        try {
                            try {
                                C0097i c0097i = (C0097i) AbstractC0098j.f263b.submit(new CallableC0095g(strM303a2, context, c0094f2, i13, 0)).get(i19, TimeUnit.MILLISECONDS);
                                c0080h.m260D(c0097i);
                                typefaceBuild2 = c0097i.f260a;
                            } catch (InterruptedException e2) {
                                throw e2;
                            }
                        } catch (ExecutionException e11) {
                            throw new RuntimeException(e11);
                        } catch (TimeoutException unused2) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused3) {
                        ((ExecutorC0103o) c0080h.f203c).execute(new RunnableC0090b(i15, (int) (objArr3 == true ? 1 : 0), c0080h.f202b));
                    }
                }
            }
        } else {
            C6553e c6553e = (C6553e) interfaceC6552d;
            f30407a.getClass();
            try {
                FontFamily.Builder builder = null;
                for (C6554f c6554f : c6553e.f28688a) {
                    try {
                        try {
                            try {
                                Font fontBuild = new Font.Builder(resources, c6554f.f28693e).setWeight(c6554f.f28689a).setSlant(c6554f.f28690b ? 1 : 0).setTtcIndex(c6554f.f28692d).setFontVariationSettings(c6554f.f28691c).build();
                                if (builder == null) {
                                    builder = new FontFamily.Builder(fontBuild);
                                } else {
                                    builder.addFont(fontBuild);
                                }
                            } catch (IOException unused4) {
                            }
                        } catch (Exception e12) {
                            e = e12;
                            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
                            if (abstractC6550b != null) {
                                if (typefaceBuild2 != null) {
                                    new Handler(Looper.getMainLooper()).post(new RunnableC6343c(i14, abstractC6550b, typefaceBuild2));
                                } else {
                                    abstractC6550b.m14609a(-3);
                                }
                            }
                            if (typefaceBuild2 != null) {
                                f30408b.m17294l(m15485d(resources, i11, str, i12, i13), typefaceBuild2);
                            }
                            return typefaceBuild2;
                        }
                    } catch (IOException unused5) {
                    }
                }
                if (builder != null) {
                    FontFamily fontFamilyBuild2 = builder.build();
                    typefaceBuild2 = new Typeface.CustomFallbackBuilder(fontFamilyBuild2).setStyle(C7145h.m15488b(fontFamilyBuild2, i13).getStyle()).build();
                }
            } catch (Exception e13) {
                e = e13;
            }
            if (abstractC6550b != null) {
                if (typefaceBuild2 != null) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC6343c(i14, abstractC6550b, typefaceBuild2));
                } else {
                    abstractC6550b.m14609a(-3);
                }
            }
        }
        if (typefaceBuild2 != null) {
            f30408b.m17294l(m15485d(resources, i11, str, i12, i13), typefaceBuild2);
        }
        return typefaceBuild2;
    }

    /* JADX INFO: renamed from: c */
    public static Typeface m15484c(Resources resources, int i11, String str, int i12, int i13) {
        Typeface typefaceBuild;
        f30407a.getClass();
        try {
            Font fontBuild = new Font.Builder(resources, i11).build();
            typefaceBuild = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception e2) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e2);
            typefaceBuild = null;
        }
        if (typefaceBuild != null) {
            f30408b.m17294l(m15485d(resources, i11, str, i12, i13), typefaceBuild);
        }
        return typefaceBuild;
    }

    /* JADX INFO: renamed from: d */
    public static String m15485d(Resources resources, int i11, String str, int i12, int i13) {
        return resources.getResourcePackageName(i11) + '-' + str + '-' + i12 + '-' + i11 + '-' + i13;
    }

    /* JADX INFO: renamed from: e */
    public static Typeface m15486e(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static Font m15487f(Typeface typeface) {
        if (f30409c == null) {
            f30409c = new Paint();
        }
        f30409c.setTextSize(10.0f);
        f30409c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f30409c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
