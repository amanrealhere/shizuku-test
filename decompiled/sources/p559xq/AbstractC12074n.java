package p559xq;

import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import kotlin.jvm.internal.AbstractC6405j;
import p606z6.EnumC13024a;
import p606z6.EnumC13046l;
import p606z6.EnumC13048m;

/* JADX INFO: renamed from: xq.n */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC12074n {

    /* JADX INFO: renamed from: a */
    public static final C12073m f45959a;

    /* JADX INFO: renamed from: b */
    public static final C12073m f45960b;

    /* JADX INFO: renamed from: c */
    public static final C12073m f45961c;

    /* JADX INFO: renamed from: d */
    public static final C12073m f45962d;

    /* JADX INFO: renamed from: e */
    public static final C12073m f45963e;

    /* JADX INFO: renamed from: f */
    public static final C12073m f45964f;

    static {
        EnumC13024a backoffPolicy = EnumC13024a.EXPONENTIAL;
        f45959a = new C12073m(3, backoffPolicy, null, 99);
        f45960b = new C12073m(3, backoffPolicy, null, 99);
        f45961c = new C12073m(0, backoffPolicy, null, Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER);
        f45962d = new C12073m(0, backoffPolicy, null, LlmServiceConst.Error.Code.DEVICE_INIT_ERROR);
        EnumC13024a enumC13024a = EnumC13024a.LINEAR;
        EnumC13046l enumC13046l = EnumC13046l.UPDATE;
        f45963e = new C12073m(1, enumC13024a, enumC13046l, 66);
        f45964f = new C12073m(0, null, enumC13046l, 92);
        EnumC13046l periodicPolicy = EnumC13046l.KEEP;
        EnumC13048m oneTimePolicy = EnumC13048m.REPLACE;
        AbstractC6405j.m14278f(backoffPolicy, "backoffPolicy");
        AbstractC6405j.m14278f(periodicPolicy, "periodicPolicy");
        AbstractC6405j.m14278f(oneTimePolicy, "oneTimePolicy");
    }
}
