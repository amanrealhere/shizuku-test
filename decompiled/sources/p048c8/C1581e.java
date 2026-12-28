package p048c8;

import java.util.ArrayList;
import p031b8.C1078a;
import p031b8.C1079b;
import p087d8.AbstractC3957c;
import p498v7.C10703i;
import p498v7.C10718w;
import p543x7.C11636i;
import p543x7.InterfaceC11630c;

/* JADX INFO: renamed from: c8.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1581e implements InterfaceC1578b {

    /* JADX INFO: renamed from: a */
    public final String f6463a;

    /* JADX INFO: renamed from: b */
    public final EnumC1582f f6464b;

    /* JADX INFO: renamed from: c */
    public final C1078a f6465c;

    /* JADX INFO: renamed from: d */
    public final C1078a f6466d;

    /* JADX INFO: renamed from: e */
    public final C1078a f6467e;

    /* JADX INFO: renamed from: f */
    public final C1078a f6468f;

    /* JADX INFO: renamed from: g */
    public final C1079b f6469g;

    /* JADX INFO: renamed from: h */
    public final EnumC1598v f6470h;

    /* JADX INFO: renamed from: i */
    public final EnumC1599w f6471i;

    /* JADX INFO: renamed from: j */
    public final float f6472j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f6473k;

    /* JADX INFO: renamed from: l */
    public final C1079b f6474l;

    /* JADX INFO: renamed from: m */
    public final boolean f6475m;

    public C1581e(String str, EnumC1582f enumC1582f, C1078a c1078a, C1078a c1078a2, C1078a c1078a3, C1078a c1078a4, C1079b c1079b, EnumC1598v enumC1598v, EnumC1599w enumC1599w, float f11, ArrayList arrayList, C1079b c1079b2, boolean z9) {
        this.f6463a = str;
        this.f6464b = enumC1582f;
        this.f6465c = c1078a;
        this.f6466d = c1078a2;
        this.f6467e = c1078a3;
        this.f6468f = c1078a4;
        this.f6469g = c1079b;
        this.f6470h = enumC1598v;
        this.f6471i = enumC1599w;
        this.f6472j = f11;
        this.f6473k = arrayList;
        this.f6474l = c1079b2;
        this.f6475m = z9;
    }

    @Override // p048c8.InterfaceC1578b
    /* JADX INFO: renamed from: a */
    public final InterfaceC11630c mo2694a(C10718w c10718w, C10703i c10703i, AbstractC3957c abstractC3957c) {
        return new C11636i(c10718w, abstractC3957c, this);
    }
}
