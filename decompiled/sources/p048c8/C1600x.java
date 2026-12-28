package p048c8;

import java.util.ArrayList;
import p031b8.C1078a;
import p031b8.C1079b;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11648u;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.x */
/* JADX INFO: loaded from: classes.dex */
public final class C1600x implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final String f6519a;

    /* JADX INFO: renamed from: b */
    public final C1079b f6520b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f6521c;

    /* JADX INFO: renamed from: d */
    public final C1078a f6522d;

    /* JADX INFO: renamed from: e */
    public final C1078a f6523e;

    /* JADX INFO: renamed from: f */
    public final C1079b f6524f;

    /* JADX INFO: renamed from: g */
    public final EnumC1598v f6525g;

    /* JADX INFO: renamed from: h */
    public final EnumC1599w f6526h;

    /* JADX INFO: renamed from: i */
    public final float f6527i;

    /* JADX INFO: renamed from: j */
    public final boolean f6528j;

    public C1600x(String str, C1079b c1079b, ArrayList arrayList, C1078a c1078a, C1078a c1078a2, C1079b c1079b2, EnumC1598v enumC1598v, EnumC1599w enumC1599w, float f11, boolean z9) {
        this.f6519a = str;
        this.f6520b = c1079b;
        this.f6521c = arrayList;
        this.f6522d = c1078a;
        this.f6523e = c1078a2;
        this.f6524f = c1079b2;
        this.f6525g = enumC1598v;
        this.f6526h = enumC1599w;
        this.f6527i = f11;
        this.f6528j = z9;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11648u(c10718w, abstractC3957c, this);
    }
}
