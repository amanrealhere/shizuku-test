package com.samsung.android.app.smartcapture.baseutil.image;

import android.content.Context;
import android.os.Build;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import androidx.room.C0633d0;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.baseutil.feature.Rune;
import com.samsung.android.app.smartcapture.baseutil.image.C2paEmbedder;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.livetranslation.text.RunnableC2794a;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IFormat;
import com.samsung.android.sdk.scs.base.tasks.Task;
import com.samsung.android.sdk.scs.base.tasks.Tasks;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.Action;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paAction;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paAssertion;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paClient;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paManifest;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.C2paResult;
import com.samsung.android.sdk.scs.p071ai.visual.c2pa.DigitalSourceType;
import com.samsung.android.sesl.visualeffect.lighteffects.guidinglight.RunnableC3098a;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import fi.RunnableC4741b;
import java.io.File;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.C6415t;
import lu.C6864m;
import lu.C6866o;
import mu.AbstractC7329l;
import mu.AbstractC7333p;
import p008a7.RunnableC0139k;
import p234j5.C6099a;
import p426rm.C8956d;
import p479ui.C10378c;
import p480uj.RunnableC10381b;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p534wx.AbstractC11564l;
import p563xu.AbstractC12102j;
import tj.C9808m;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/baseutil/image/C2paEmbedder;", "", "<init>", "()V", "baseutil_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class C2paEmbedder {

    /* JADX INFO: renamed from: a */
    public static final C2paEmbedder f13120a = new C2paEmbedder();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f13121b;

    /* JADX INFO: renamed from: c */
    public static final Set f13122c;

    /* JADX INFO: renamed from: d */
    public static final Handler f13123d;

    /* JADX INFO: renamed from: e */
    public static C2paClient f13124e;

    /* JADX INFO: renamed from: f */
    public static final RunnableC2794a f13125f;

    /* JADX INFO: renamed from: g */
    public static final C6866o f13126g;

    @Metadata(m14257k = 3, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13127a;

        static {
            int[] iArr = new int[C2paProvenance.values().length];
            try {
                iArr[C2paProvenance.AI_TRANSLATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C2paProvenance.AI_DRAWING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13127a = iArr;
        }
    }

    static {
        Logger.f13199a.getClass();
        f13121b = Logger.Companion.m6513b("C2paEmbedder");
        f13122c = AbstractC7329l.m15683Q(new String[]{"jpg", IFormat.FORMAT_JPEG, "png", "gif"});
        f13123d = new Handler(Looper.getMainLooper());
        f13125f = new RunnableC2794a(13);
        f13126g = AbstractC11248pe.m20529b(new C9808m(5));
    }

    private C2paEmbedder() {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0050  */
    /* JADX INFO: renamed from: a */
    public static String m6446a(C2paProvenance c2paProvenance) {
        Action.Builder builderSoftwareAgent = new Action.Builder().action(C2paAction.C2PA_CREATED).softwareAgent("Capture");
        int i11 = WhenMappings.f13127a[c2paProvenance.ordinal()];
        C2paAssertion c2paAssertionBuild = new C2paAssertion.Builder().actions(AbstractC7333p.m15779i(builderSoftwareAgent.digitalSourceType((i11 == 1 || i11 == 2) ? DigitalSourceType.TRAINED_ALGORITHMIC_MEDIA : DigitalSourceType.SCREEN_CAPTURE).build())).build();
        C2paManifest.Builder builder = new C2paManifest.Builder();
        String MODEL = Rune.f12991A;
        if (MODEL == null) {
            MODEL = Build.MODEL;
            AbstractC6405j.m14277e(MODEL, "MODEL");
        } else {
            if (MODEL.length() <= 0) {
                MODEL = null;
            }
            if (MODEL == null) {
                MODEL = Build.MODEL;
                AbstractC6405j.m14277e(MODEL, "MODEL");
            }
        }
        return builder.claimGenerator(MODEL).addAssertion(c2paAssertionBuild).build();
    }

    /* JADX INFO: renamed from: b */
    public static final void m6447b(Context context, String str, C2paProvenance type) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(type, "type");
        m6448c(context, str, type);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m6448c(Context context, String str, C2paProvenance type) {
        RunnableC2794a runnableC2794a = f13125f;
        Handler handler = f13123d;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(type, "type");
        f13120a.getClass();
        String strM6455k = m6455k(str);
        if (strM6455k == null) {
            return false;
        }
        if (!Looper.getMainLooper().isCurrentThread()) {
            try {
                return m6452h(context, strM6455k, type);
            } finally {
                handler.post(runnableC2794a);
            }
        }
        f13121b.mo6509a("C2PA embed skipped (" + type + "): blocking call on the main thread", new Object[0]);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static final void m6449e(Context context, String str, C2paProvenance type, Runnable runnable) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(type, "type");
        C2paEmbedder c2paEmbedder = f13120a;
        c2paEmbedder.getClass();
        String strM6455k = m6455k(str);
        if (strM6455k == null) {
            runnable.run();
        } else {
            c2paEmbedder.m6457d(context, strM6455k, type, new RunnableC3098a(6, runnable), 1);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m6450f(Context context, String str, C2paProvenance type) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(type, "type");
        m6451g(context, str, type, null);
    }

    /* JADX INFO: renamed from: g */
    public static final void m6451g(Context context, String str, C2paProvenance type, RunnableC10381b runnableC10381b) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(type, "type");
        C0633d0 c0633d0 = new C0633d0(1, runnableC10381b);
        f13120a.getClass();
        String strM6455k = m6455k(str);
        if (strM6455k == null) {
            c0633d0.invoke();
        } else {
            ((ExecutorService) f13126g.getValue()).execute(new RunnableC0139k(strM6455k, c0633d0, context, type, 9));
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6452h(Context context, String str, C2paProvenance c2paProvenance) throws InterruptedException {
        Object objM20541a;
        C2paClient c2paClient;
        C2paEmbedder c2paEmbedder = f13120a;
        int i11 = 0;
        while (i11 < 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C2paClient c2paClient2 = null;
            try {
                c2paClient = new C2paClient(context.getApplicationContext());
                try {
                    c2paEmbedder.getClass();
                    objM20541a = Boolean.valueOf(m6454j(c2paProvenance, (C2paResult) Tasks.await(c2paClient.embedManifestToFile(m6446a(c2paProvenance), str, null, null), 3000L, TimeUnit.MILLISECONDS), jCurrentTimeMillis));
                } catch (Throwable th2) {
                    th = th2;
                    c2paClient2 = c2paClient;
                    objM20541a = AbstractC11267qe.m20541a(th);
                    c2paClient = c2paClient2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (c2paClient != null) {
                try {
                    c2paClient.release();
                } catch (Throwable th4) {
                    AbstractC11267qe.m20541a(th4);
                }
            }
            Throwable thM14262a = Result.m14262a(objM20541a);
            if (thM14262a != null) {
                c2paEmbedder.getClass();
                boolean zM6453i = m6453i(thM14262a);
                LoggerBase loggerBase = f13121b;
                if ((!zM6453i && !(thM14262a instanceof TimeoutException)) || (i11 = i11 + 1) >= 2) {
                    loggerBase.mo6509a("C2PA embed error (" + c2paProvenance + "): " + thM14262a, new Object[0]);
                    break;
                }
                loggerBase.mo6509a("C2PA embed retry in 500ms (" + c2paProvenance + "): " + thM14262a, new Object[0]);
                Thread.sleep(500L);
            } else {
                Boolean bool = Boolean.FALSE;
                if (objM20541a instanceof C6864m) {
                    objM20541a = bool;
                }
                return ((Boolean) objM20541a).booleanValue();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m6453i(Throwable th2) {
        Iterator it = AbstractC11564l.m20814g(th2, new C8956d(25)).iterator();
        while (it.hasNext()) {
            if (((Throwable) it.next()) instanceof DeadObjectException) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6454j(C2paProvenance c2paProvenance, C2paResult c2paResult, long j11) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j11;
        LoggerBase loggerBase = f13121b;
        if (c2paResult == null || !c2paResult.isSuccess()) {
            loggerBase.mo6509a("C2PA embed failed (" + c2paProvenance + "): " + (c2paResult != null ? c2paResult.getError() : null), new Object[0]);
            return false;
        }
        loggerBase.mo6511c("C2PA embed success (" + c2paProvenance + ArcCommonLog.TAG_COMMA + jCurrentTimeMillis + "ms)", new Object[0]);
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static String m6455k(String str) {
        if (str == null) {
            return null;
        }
        Rune.f13043a.getClass();
        if (!((Boolean) Rune.f13080p0.getValue()).booleanValue()) {
            return null;
        }
        String lowerCase = AbstractC12102j.m21533c(new File(str)).toLowerCase(Locale.ROOT);
        AbstractC6405j.m14277e(lowerCase, "toLowerCase(...)");
        if (f13122c.contains(lowerCase)) {
            return str;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final void m6456l(Context context) {
        AbstractC6405j.m14278f(context, "context");
        Rune.f13043a.getClass();
        if (((Boolean) Rune.f13080p0.getValue()).booleanValue()) {
            f13123d.post(new RunnableC4741b(context, 5));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.os.Handler] */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r2v11, types: [ui.b] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Runnable] */
    /* JADX INFO: renamed from: d */
    public final void m6457d(Context context, String str, final C2paProvenance c2paProvenance, final RunnableC3098a runnableC3098a, int i11) {
        ?? r5;
        boolean z9;
        Object objM20541a;
        int i12;
        ?? r11;
        ?? r12 = f13123d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final C6415t c6415t = new C6415t();
        final long length = ((new File(str).length() / ((long) SpenSettingSelectionInfo.FIND_TYPE_MATH)) * 10) + 5000;
        Runnable runnable = new Runnable() { // from class: ui.b
            @Override // java.lang.Runnable
            public final void run() {
                C6415t c6415t2 = c6415t;
                C2paEmbedder c2paEmbedder = C2paEmbedder.f13120a;
                if (atomicBoolean.compareAndSet(false, true)) {
                    C2paEmbedder.f13121b.mo6509a("C2PA embed timeout (" + c2paProvenance + "): no response in " + length + "ms, saving without manifest", new Object[0]);
                    try {
                        C2paClient c2paClient = (C2paClient) c6415t2.f28155a;
                        if (c2paClient != null) {
                            c2paClient.release();
                        }
                    } catch (Throwable th2) {
                        AbstractC11267qe.m20541a(th2);
                    }
                    runnableC3098a.run();
                }
            }
        };
        try {
            c6415t.f28155a = new C2paClient(context.getApplicationContext());
            r12.postDelayed(runnable, length);
            Object obj = c6415t.f28155a;
            AbstractC6405j.m14275c(obj);
            Task<C2paResult> taskEmbedManifestToFile = ((C2paClient) obj).embedManifestToFile(m6446a(c2paProvenance), str, null, null);
            r5 = runnable;
            z9 = false;
            try {
                C10378c c10378c = new C10378c(atomicBoolean, r5, this, i11, c2paProvenance, runnableC3098a, jCurrentTimeMillis, c6415t, context, str);
                atomicBoolean = atomicBoolean;
                try {
                    objM20541a = taskEmbedManifestToFile.addOnCompleteListener(new C6099a(22, c10378c));
                    r11 = r5;
                    i12 = z9;
                } catch (Throwable th2) {
                    th = th2;
                    objM20541a = AbstractC11267qe.m20541a(th);
                    r11 = r5;
                    i12 = z9;
                }
            } catch (Throwable th3) {
                th = th3;
                atomicBoolean = atomicBoolean;
            }
        } catch (Throwable th4) {
            th = th4;
            r5 = runnable;
            z9 = false;
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a != null) {
            r12.removeCallbacks(r11);
            if (atomicBoolean.compareAndSet(i12, true)) {
                f13121b.mo6509a("C2PA embed error (" + c2paProvenance + "): " + thM14262a.getMessage(), new Object[i12]);
                try {
                    C2paClient c2paClient = (C2paClient) c6415t.f28155a;
                    if (c2paClient != null) {
                        c2paClient.release();
                    }
                } catch (Throwable th5) {
                    AbstractC11267qe.m20541a(th5);
                }
                runnableC3098a.run();
            }
        }
    }
}
