package p048c8;

import android.graphics.Path;
import p031b8.C1078a;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11635h;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1580d implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final EnumC1582f f6455a;

    /* JADX INFO: renamed from: b */
    public final Path.FillType f6456b;

    /* JADX INFO: renamed from: c */
    public final C1078a f6457c;

    /* JADX INFO: renamed from: d */
    public final C1078a f6458d;

    /* JADX INFO: renamed from: e */
    public final C1078a f6459e;

    /* JADX INFO: renamed from: f */
    public final C1078a f6460f;

    /* JADX INFO: renamed from: g */
    public final String f6461g;

    /* JADX INFO: renamed from: h */
    public final boolean f6462h;

    public C1580d(String str, EnumC1582f enumC1582f, Path.FillType fillType, C1078a c1078a, C1078a c1078a2, C1078a c1078a3, C1078a c1078a4, boolean z9) {
        this.f6455a = enumC1582f;
        this.f6456b = fillType;
        this.f6457c = c1078a;
        this.f6458d = c1078a2;
        this.f6459e = c1078a3;
        this.f6460f = c1078a4;
        this.f6461g = str;
        this.f6462h = z9;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11635h(c10718w, c10703i, abstractC3957c, this);
    }
}
