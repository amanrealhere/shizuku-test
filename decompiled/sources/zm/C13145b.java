package zm;

import android.content.ContentValues;
import android.content.Context;
import android.os.Trace;
import android.text.TextUtils;
import com.google.protobuf.C1832g6;
import com.samsung.android.sivs.p073ai.sdkcommon.translation.TranslationConst;
import com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3292a;
import com.samsung.context.sdk.samsunganalytics.internal.sender.C3295d;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import no.C7570a;
import no.InterfaceC7572c;
import org.tensorflow.lite.C7965d;
import p016an.C0275a;
import p088d9.C3977g;
import p124en.EnumC4277d;
import p143f9.C4678k;
import p359ow.C8055d;
import p474u9.AbstractC10217o7;
import p474u9.AbstractC10227p7;
import p474u9.AbstractC10237q7;
import p499v8.C10725d;
import p522w9.AbstractC11358vd;
import p578y9.AbstractC12344cc;

/* JADX INFO: renamed from: zm.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C13145b extends AbstractC3292a {

    /* JADX INFO: renamed from: e */
    public final C1832g6 f48371e;

    /* JADX INFO: renamed from: f */
    public boolean f48372f;

    /* JADX INFO: renamed from: g */
    public int f48373g;

    public C13145b(Context context, C4678k c4678k) {
        super(context, c4678k);
        this.f48372f = false;
        this.f48373g = 0;
        if (AbstractC12344cc.f46649a == 2) {
            C8055d c8055d = new C8055d(this);
            C1832g6 c1832g6 = new C1832g6();
            c1832g6.f7589a = false;
            c1832g6.f7590b = false;
            c1832g6.f7591c = context;
            c1832g6.f7593e = new ServiceConnectionC13144a(c1832g6, c8055d);
            this.f48371e = c1832g6;
            c1832g6.m4047j();
        }
    }

    @Override // com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3292a
    /* JADX INFO: renamed from: c */
    public final int mo10005c(Map map) {
        C4678k c4678k = (C4678k) this.f18769b;
        Context context = (Context) this.f18768a;
        Trace.beginSection("DMALogSender send");
        if (AbstractC12344cc.f46649a == 3) {
            ContentValues contentValues = new ContentValues();
            if (!AbstractC10237q7.m19502e(context)) {
                AbstractC10237q7.m19498a(context, contentValues, c4678k);
            } else if (!AbstractC10227p7.m19491b(context).getBoolean("sendCommonSuccess", false)) {
                m22606g();
            }
            if (map.containsKey("pd")) {
                String str = (String) map.get("pd");
                if (!TextUtils.isEmpty(str)) {
                    contentValues.put("pd", str);
                }
                map.remove("pd");
            }
            if (map.containsKey("ps")) {
                String str2 = (String) map.get("ps");
                if (!TextUtils.isEmpty(str2)) {
                    contentValues.put("ps", str2);
                }
                map.remove("ps");
            }
            boolean z9 = Boolean.parseBoolean((String) map.remove("is"));
            c4678k.getClass();
            contentValues.put("tcType", (Integer) 0);
            contentValues.put("agree", Integer.valueOf(((C8055d) c4678k.f22892b).m17122C() ? 1 : 0));
            contentValues.put(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648");
            contentValues.put("logType", AbstractC3292a.m10003a(map).m10008a());
            contentValues.put("timeStamp", Long.valueOf((String) map.get("ts")));
            mo10006d(map);
            contentValues.put("body", AbstractC10237q7.m19503f(map, EnumC4277d.ONE_DEPTH));
            if (!AbstractC10237q7.m19502e(context)) {
                contentValues.put("networkType", (Integer) (-1));
                contentValues.put("isSummary", Boolean.valueOf(z9));
            }
            C3977g c3977g = (C3977g) this.f18771d;
            C7965d c7965d = new C7965d(context, 2, contentValues);
            c3977g.getClass();
            C3977g.m11414h(c7965d);
        } else {
            C1832g6 c1832g6 = this.f48371e;
            if (c1832g6.f7589a) {
                Trace.endSection();
                return -8;
            }
            if (this.f48373g != 0) {
                Trace.endSection();
                return this.f48373g;
            }
            m10004b(map);
            if (!c1832g6.f7590b) {
                c1832g6.m4047j();
            } else if (((InterfaceC7572c) c1832g6.f7592d) != null) {
                m22605f();
                if (this.f48372f) {
                    m22606g();
                    this.f48372f = false;
                }
            }
        }
        Trace.endSection();
        return this.f48373g;
    }

    @Override // com.samsung.context.sdk.samsunganalytics.internal.sender.AbstractC3292a
    /* JADX INFO: renamed from: d */
    public final Map mo10006d(Map map) {
        map.put("tz", String.valueOf(AbstractC10237q7.m19500c()));
        return map;
    }

    /* JADX INFO: renamed from: f */
    public final void m22605f() {
        if (AbstractC12344cc.f46649a == 2 && this.f48373g == 0) {
            LinkedBlockingQueue linkedBlockingQueueM587j = ((C0275a) this.f18770c).m587j(0);
            while (!linkedBlockingQueueM587j.isEmpty()) {
                C3977g c3977g = (C3977g) this.f18771d;
                InterfaceC7572c interfaceC7572c = (InterfaceC7572c) this.f48371e.f7592d;
                C4678k c4678k = (C4678k) this.f18769b;
                C3295d c3295d = (C3295d) linkedBlockingQueueM587j.poll();
                C10725d c10725d = new C10725d(16, false);
                c10725d.f42839b = c3295d;
                c10725d.f42840c = interfaceC7572c;
                c10725d.f42841d = c4678k;
                c3977g.getClass();
                C3977g.m11414h(c10725d);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m22606g() {
        Trace.beginSection("DMALogSender sendCommon");
        C4678k c4678k = (C4678k) this.f18769b;
        c4678k.getClass();
        HashMap map = new HashMap();
        Context context = (Context) this.f18768a;
        map.put("av", AbstractC11358vd.m20605b(context));
        map.put("uv", (String) c4678k.f22895e);
        map.put("v", "6.05.079");
        EnumC4277d enumC4277d = EnumC4277d.ONE_DEPTH;
        String strM19503f = AbstractC10237q7.m19503f(map, enumC4277d);
        HashMap map2 = new HashMap();
        String strM19503f2 = null;
        if (!TextUtils.isEmpty(null)) {
            map2.put("auid", null);
            map2.put("at", String.valueOf(c4678k.f22894d));
            strM19503f2 = AbstractC10237q7.m19503f(map2, enumC4277d);
        }
        if (AbstractC12344cc.f46649a == 3) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("tcType", (Integer) 0);
            contentValues.put(TranslationConst.KEY_TEXT_TRANSLATION_REQUEST.TID, "414-399-1005648");
            contentValues.put("data", strM19503f);
            contentValues.put("did", strM19503f2);
            C3977g c3977g = (C3977g) this.f18771d;
            C7965d c7965d = new C7965d(context, 1, contentValues);
            c3977g.getClass();
            C3977g.m11414h(c7965d);
        } else {
            try {
                this.f48373g = ((C7570a) ((InterfaceC7572c) this.f48371e.f7592d)).m16100m(strM19503f, strM19503f2);
            } catch (Exception e2) {
                AbstractC10217o7.m19482h("failed to send app common" + e2.getMessage());
                this.f48373g = -9;
            }
        }
        Trace.endSection();
    }
}
