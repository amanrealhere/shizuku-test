package ae;

import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p172g9.AbstractC5116s;
import p525wd.InterfaceC11447g;
import p611zd.AbstractC13124b;

/* JADX INFO: renamed from: ae.a */
/* JADX INFO: loaded from: classes.dex */
public final class C0242a implements InterfaceC11447g {

    /* JADX INFO: renamed from: a */
    public final AtomicReference f729a = new AtomicReference();

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: a */
    public final String mo559a() {
        return "ja";
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: b */
    public final String mo560b() {
        return true != mo565g() ? "play-services-mlkit-text-recognition-japanese" : "text-recognition-japanese";
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: c */
    public final Executor mo561c() {
        return null;
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: d */
    public final int mo562d() {
        return 4;
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: e */
    public final String mo563e() {
        return "taser_tflite_gocrjapanese_and_latin_mbv2_aksara_layout_gcn_mobile";
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0242a) {
            return AbstractC5116s.m12598h(null, null);
        }
        return false;
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: f */
    public final String mo564f() {
        return "optional-module-text-japanese";
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: g */
    public final boolean mo565g() {
        return AbstractC13124b.m22600a("com.google.mlkit.dynamite.text.japanese", this.f729a);
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: h */
    public final int mo566h() {
        return mo565g() ? 24318 : 24332;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null});
    }

    @Override // p525wd.InterfaceC11447g
    /* JADX INFO: renamed from: i */
    public final String mo567i() {
        return true != mo565g() ? "com.google.android.gms.mlkit_ocr_japanese" : "com.google.mlkit.dynamite.text.japanese";
    }
}
