package p206i0;

import com.samsung.android.ocr.MOCRLang;
import p200hv.C5479h;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;
import p450t0.InterfaceC9698z1;
import p522w9.AbstractC11346v1;

/* JADX INFO: renamed from: i0.w */
/* JADX INFO: loaded from: classes.dex */
public final class C5582w implements InterfaceC9698z1 {

    /* JADX INFO: renamed from: a */
    public final C9619a1 f25525a;

    /* JADX INFO: renamed from: b */
    public int f25526b;

    public C5582w(int i11) {
        int i12 = (i11 / 30) * 30;
        this.f25525a = C9629d.m18748F(AbstractC11346v1.m20600g(Math.max(i12 - 100, 0), i12 + MOCRLang.THAI), C9664o0.f39924f);
        this.f25526b = i11;
    }

    @Override // p450t0.InterfaceC9698z1
    public final Object getValue() {
        return (C5479h) this.f25525a.getValue();
    }
}
