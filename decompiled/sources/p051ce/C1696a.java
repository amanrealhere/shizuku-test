package p051ce;

import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p172g9.AbstractC5116s;
import p525wd.InterfaceC11447g;
import p611zd.AbstractC13124b;

/* JADX INFO: renamed from: ce.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1696a implements InterfaceC11447g {

    /* JADX INFO: renamed from: c */
    public static final C1696a f6717c = new C1696a();

    /* JADX INFO: renamed from: a */
    public final AtomicReference f6718a = new AtomicReference();

    /* JADX INFO: renamed from: b */
    public final String f6719b = "taser_tflite_gocrlatin_mbv2_scriptid_aksara_layout_gcn_mobile";

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: a */
    public final String mo559a() {
        return "en";
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: b */
    public final String mo560b() {
        return true != mo565g() ? "play-services-mlkit-text-recognition" : "text-recognition";
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: c */
    public final Executor mo561c() {
        return null;
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: d */
    public final int mo562d() {
        return 1;
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: e */
    public final String mo563e() {
        return this.f6719b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1696a) {
            return AbstractC5116s.m12598h(null, null);
        }
        return false;
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: f */
    public final String mo564f() {
        return "optional-module-text-latin";
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: g */
    public final boolean mo565g() {
        return AbstractC13124b.m22600a("com.google.mlkit.dynamite.text.latin", this.f6718a);
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: h */
    public final int mo566h() {
        return mo565g() ? 24317 : 24306;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null});
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: i */
    public final String mo567i() {
        return true != mo565g() ? "com.google.android.gms.vision.ocr" : "com.google.mlkit.dynamite.text.latin";
    }
}
