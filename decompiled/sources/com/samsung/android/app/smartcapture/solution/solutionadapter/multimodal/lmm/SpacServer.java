package com.samsung.android.app.smartcapture.solution.solutionadapter.multimodal.lmm;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Base64;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineErrorCode;
import com.samsung.android.app.smartcapture.solution.feature.pipeline.PipelineException;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayOutputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7315c0;
import mu.AbstractC7329l;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import nu.C7654d;
import p035bp.C1184a;
import p035bp.C1186c;
import p035bp.C1187d;
import p035bp.C1188e;
import p035bp.C1189f;
import p035bp.EnumC1185b;
import p083d4.C3903p0;
import p505vo.C10769a;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import p534wx.C11556d;
import p534wx.InterfaceC11562j;
import p557xo.C12047k;
import p557xo.C12048l;
import p557xo.C12050n;
import p557xo.C12051o;
import p557xo.C12052p;
import p557xo.C12053q;
import p557xo.C12054r;
import p557xo.C12058v;
import p566xx.AbstractC12165o;
import p591yo.C12819c;
import ro.C8965b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/solution/solutionadapter/multimodal/lmm/SpacServer;", "", "<init>", "()V", "solution_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class SpacServer {

    /* JADX INFO: renamed from: a */
    public static final SpacServer f17500a = new SpacServer();

    /* JADX INFO: renamed from: b */
    public static final LoggerBase f17501b;

    /* JADX INFO: renamed from: c */
    public static final String f17502c;

    /* JADX INFO: renamed from: d */
    public static final String f17503d;

    /* JADX INFO: renamed from: e */
    public static final List f17504e;

    /* JADX INFO: renamed from: f */
    public static final Duration f17505f;

    /* JADX INFO: renamed from: g */
    public static final Map f17506g;

    /* JADX INFO: renamed from: h */
    public static volatile C8965b f17507h;

    static {
        Logger.f13199a.getClass();
        f17501b = Logger.Companion.m6513b("SpacServer");
        f17502c = C12058v.f45901b.f45902a;
        f17503d = "gemma-4-31b";
        f17504e = AbstractC7333p.m15780j("addevent.ppd.samsungspac.com", "addevent.ppd.samsungspac.net");
        f17505f = Duration.ofSeconds(10L);
        f17506g = AbstractC7315c0.m15648b(new Pair("enable_thinking", Boolean.FALSE));
    }

    private SpacServer() {
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC11562j m8233a(Context context, Bitmap bitmap, String str, String str2) {
        Bitmap bitmapCreateScaledBitmap;
        Object objM20541a;
        AbstractC6405j.m14278f(context, "context");
        f17501b.mo6511c("inference", new Object[0]);
        C8965b c8965b = f17507h;
        if (c8965b == null) {
            synchronized (this) {
                try {
                    c8965b = f17507h;
                    if (c8965b == null) {
                        try {
                            C1186c c1186c = new C1186c();
                            EnumC1185b value = EnumC1185b.ERROR;
                            c1186c.f5043d = value;
                            c1186c.f5044e = new C1188e(null, null, null, null);
                            c1186c.f5045f = new C1184a();
                            c1186c.f5047h = new C1189f(100, 0L, false);
                            c1186c.f5040a = "SmartCapture";
                            c1186c.f5041b = "40fxi2cbjl";
                            List value2 = f17504e;
                            AbstractC6405j.m14278f(value2, "value");
                            c1186c.f5042c = value2;
                            c1186c.f5048i = AbstractC7329l.m15681O(new String[]{f17502c, f17503d});
                            if (!AbstractC6405j.m14274b(Build.TYPE, "user")) {
                                value = EnumC1185b.DEBUG;
                            }
                            AbstractC6405j.m14278f(value, "value");
                            c1186c.f5043d = value;
                            c1186c.f5044e = new C1188e(null, null, null, f17505f);
                            C1187d c1187dM2862a = c1186c.m2862a();
                            Context applicationContext = context.getApplicationContext();
                            AbstractC6405j.m14277e(applicationContext, "getApplicationContext(...)");
                            objM20541a = C10769a.m20106a(applicationContext, c1187dM2862a);
                        } catch (Throwable th2) {
                            objM20541a = AbstractC11267qe.m20541a(th2);
                        }
                        Throwable thM14262a = Result.m14262a(objM20541a);
                        if (thM14262a != null) {
                            f17501b.mo6510b("SpacClient initialization failed : ".concat(AbstractC11229oe.m20519b(thM14262a)), new Object[0]);
                        }
                        Throwable thM14262a2 = Result.m14262a(objM20541a);
                        if (thM14262a2 != null) {
                            throw new PipelineException(PipelineErrorCode.NETWORK, thM14262a2);
                        }
                        f17507h = (C8965b) objM20541a;
                        c8965b = (C8965b) objM20541a;
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        C7654d c7654dM15775e = AbstractC7333p.m15775e();
        if (bitmap != null) {
            f17500a.getClass();
            int iMax = Math.max(bitmap.getWidth(), bitmap.getHeight());
            if (iMax <= 1024) {
                bitmapCreateScaledBitmap = bitmap;
            } else {
                float f11 = 1024.0f / iMax;
                int width = (int) (bitmap.getWidth() * f11);
                if (width < 1) {
                    width = 1;
                }
                int height = (int) (bitmap.getHeight() * f11);
                if (height < 1) {
                    height = 1;
                }
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, true);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 85, byteArrayOutputStream);
            if (bitmapCreateScaledBitmap != bitmap) {
                bitmapCreateScaledBitmap.recycle();
            }
            String url = "data:image/jpeg;base64," + Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            AbstractC6405j.m14278f(url, "url");
            c7654dM15775e.add(new C12047k(url));
        }
        if (!AbstractC12165o.m21648C(str2)) {
            c7654dM15775e.add(new C12048l(str2));
        }
        C7654d c7654dM15773c = AbstractC7333p.m15773c(c7654dM15775e);
        if (c7654dM15773c.isEmpty()) {
            return C11556d.f44658a;
        }
        String packageName = context.getPackageName();
        AbstractC6405j.m14277e(packageName, "getPackageName(...)");
        C12819c c12819c = new C12819c(packageName);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(new C12053q(new C12052p()));
        ArrayList arrayList3 = new ArrayList();
        arrayList3.clear();
        arrayList3.addAll(c7654dM15773c);
        arrayList.add(new C12054r(new C12051o(AbstractC7332o.m15762v0(arrayList3))));
        Integer numValueOf = Integer.valueOf(SpenSettingSelectionInfo.FIND_TYPE_TABLE);
        Double dValueOf = Double.valueOf(0.0d);
        Map mapM15648b = AbstractC7315c0.m15648b(new Pair("chat_template_kwargs", f17506g));
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("`messages` is required, but was not set");
        }
        return new C3903p0(new SpacServer$inference$1(c8965b, new C12050n(str, arrayList, c12819c, numValueOf, dValueOf, mapM15648b, AbstractC7332o.m15762v0(arrayList2)), null));
    }
}
