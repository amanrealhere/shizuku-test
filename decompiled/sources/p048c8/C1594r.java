package p048c8;

import android.graphics.Path;
import com.samsung.android.ocr.AbstractC2834b;
import p031b8.C1078a;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11634g;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.r */
/* JADX INFO: loaded from: classes.dex */
public final class C1594r implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final boolean f6504a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f6505b;

    /* JADX INFO: renamed from: c */
    public final String f6506c;

    /* JADX INFO: renamed from: d */
    public final C1078a f6507d;

    /* JADX INFO: renamed from: e */
    public final C1078a f6508e;

    /* JADX INFO: renamed from: f */
    public final boolean f6509f;

    public C1594r(String str, boolean z9, Path.FillType fillType, C1078a c1078a, C1078a c1078a2, boolean z11) {
        this.f6506c = str;
        this.f6504a = z9;
        this.f6505b = fillType;
        this.f6507d = c1078a;
        this.f6508e = c1078a2;
        this.f6509f = z11;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11634g(c10718w, abstractC3957c, this);
    }

    public final String toString() {
        return AbstractC2834b.m8497n(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f6504a, '}');
    }
}
