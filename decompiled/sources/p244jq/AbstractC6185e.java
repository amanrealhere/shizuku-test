package p244jq;

import com.google.protobuf.EnumC1814f0;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p234j5.C6099a;
import p513vy.C10852a0;
import p513vy.C10869j;
import p513vy.C10874m;
import p513vy.C10887z;
import p513vy.EnumC10856c0;
import p535wy.AbstractC11571b;

/* JADX INFO: renamed from: jq.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6185e {

    /* JADX INFO: renamed from: d */
    public static C10852a0 f27521d;

    /* JADX INFO: renamed from: a */
    public static final List f27518a = AbstractC7333p.m15780j(EnumC10856c0.HTTP_2, EnumC10856c0.HTTP_1_1);

    /* JADX INFO: renamed from: b */
    public static final List f27519b = AbstractC7333p.m15779i(EnumC10856c0.H2_PRIOR_KNOWLEDGE);

    /* JADX INFO: renamed from: c */
    public static final Object f27520c = new Object();

    /* JADX INFO: renamed from: e */
    public static final AtomicBoolean f27522e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public static final C6184d f27523f = new C6184d();

    /* JADX INFO: renamed from: a */
    public static C10852a0 m14000a() {
        C10887z c10887z = new C10887z();
        c10887z.f43359b = new C10869j(30L, TimeUnit.SECONDS);
        C10874m c10874m = new C10874m();
        synchronized (c10874m) {
            c10874m.f43304a = EnumC1814f0.EDITION_MAX_VALUE;
        }
        c10874m.m20257h();
        synchronized (c10874m) {
            c10874m.f43305b = EnumC1814f0.EDITION_MAX_VALUE;
        }
        c10874m.m20257h();
        c10887z.f43358a = c10874m;
        C6184d eventListener = f27523f;
        AbstractC6405j.m14278f(eventListener, "eventListener");
        byte[] bArr = AbstractC11571b.f44690a;
        c10887z.f43362e = new C6099a(29, eventListener);
        return new C10852a0(c10887z);
    }
}
