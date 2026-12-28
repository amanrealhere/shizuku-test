package com.samsung.android.app.smartcapture.aiassist.util;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.C0436e0;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.vexfwk.sdk.watermark.VexFwkInvisibleWatermark;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6864m;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/util/InvisibleWatermarkEmbedder;", "", "<init>", "()V", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class InvisibleWatermarkEmbedder {

    /* JADX INFO: renamed from: a */
    public static final InvisibleWatermarkEmbedder f12438a = new InvisibleWatermarkEmbedder();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f12439b;

    /* JADX INFO: renamed from: c */
    public static volatile VexFwkInvisibleWatermark f12440c;

    /* JADX INFO: renamed from: d */
    public static volatile Boolean f12441d;

    static {
        Logger.f13199a.getClass();
        f12439b = Logger.Companion.m6513b("InvisibleWatermarkEmbedder");
    }

    private InvisibleWatermarkEmbedder() {
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6092b() {
        Object objM20541a;
        Boolean bool = f12441d;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            objM20541a = Boolean.valueOf(VexFwkInvisibleWatermark.INSTANCE.isAvailable());
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objM20541a instanceof C6864m) {
            objM20541a = obj;
        }
        Boolean bool2 = (Boolean) objM20541a;
        boolean zBooleanValue = bool2.booleanValue();
        f12441d = bool2;
        if (!zBooleanValue) {
            f12439b.mo6509a("watermark is not supported on this device", new Object[0]);
        }
        return bool2.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m6093a(Context context, Bitmap source) {
        Object objM20541a;
        LoggerBase loggerBase = f12439b;
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(source, "source");
        Context applicationContext = context.getApplicationContext();
        AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
        VexFwkInvisibleWatermark vexFwkInvisibleWatermarkM6094c = m6094c(applicationContext);
        Object obj = null;
        if (vexFwkInvisibleWatermarkM6094c == null) {
            return null;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            VexFwkInvisibleWatermark.Result result = (VexFwkInvisibleWatermark.Result) vexFwkInvisibleWatermarkM6094c.embed(source).get(10000L, TimeUnit.MILLISECONDS);
            if (result instanceof VexFwkInvisibleWatermark.Result.EmbedSuccess) {
                loggerBase.mo6511c("embed success (" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms)", new Object[0]);
                objM20541a = ((VexFwkInvisibleWatermark.Result.EmbedSuccess) result).getWatermarkedBitmap();
            } else {
                if (!(result instanceof VexFwkInvisibleWatermark.Result.Error)) {
                    throw new C0436e0(7);
                }
                loggerBase.mo6509a("embed failed: " + ((VexFwkInvisibleWatermark.Result.Error) result).getResultCode(), new Object[0]);
                objM20541a = null;
            }
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            obj = objM20541a;
        } else {
            loggerBase.mo6509a(AbstractC0073a.m163o("embed failed: ", thM14262a), new Object[0]);
            synchronized (f12438a) {
                try {
                    VexFwkInvisibleWatermark vexFwkInvisibleWatermark = f12440c;
                    if (vexFwkInvisibleWatermark != null) {
                        try {
                            vexFwkInvisibleWatermark.close();
                        } catch (Throwable th3) {
                            AbstractC11267qe.m20541a(th3);
                        }
                    }
                    f12440c = null;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        return (Bitmap) obj;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized VexFwkInvisibleWatermark m6094c(Context context) {
        Object objM20541a;
        VexFwkInvisibleWatermark vexFwkInvisibleWatermark = f12440c;
        if (vexFwkInvisibleWatermark != null) {
            return vexFwkInvisibleWatermark;
        }
        Object obj = null;
        if (!m6092b()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VexFwkInvisibleWatermark vexFwkInvisibleWatermark2 = new VexFwkInvisibleWatermark(context);
        try {
            Object obj2 = vexFwkInvisibleWatermark2.configure().get(10000L, TimeUnit.MILLISECONDS);
            f12440c = (VexFwkInvisibleWatermark) obj2;
            f12439b.mo6511c("configured (" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms)", new Object[0]);
            objM20541a = (VexFwkInvisibleWatermark) obj2;
        } catch (Throwable th2) {
            objM20541a = AbstractC11267qe.m20541a(th2);
        }
        Throwable thM14262a = Result.m14262a(objM20541a);
        if (thM14262a == null) {
            obj = objM20541a;
        } else {
            f12439b.mo6509a("configure failed: " + thM14262a, new Object[0]);
            try {
                vexFwkInvisibleWatermark2.close();
            } catch (Throwable th3) {
                AbstractC11267qe.m20541a(th3);
            }
        }
        return (VexFwkInvisibleWatermark) obj;
    }
}
