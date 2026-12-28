package p129ew;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7313b0;
import mu.AbstractC7332o;
import p038bx.AbstractC1226e;
import p106dy.C4075x;
import p358ov.AbstractC8039i;
import p432rv.InterfaceC9190d;
import p432rv.InterfaceC9227u;
import p474u9.AbstractC10287v7;
import p488uv.C10444k0;
import p488uv.C10458r0;
import p545x9.AbstractC11725g;

/* JADX INFO: renamed from: ew.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4313d implements Function1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21591a;

    /* JADX INFO: renamed from: b */
    public static final C4313d f21585b = new C4313d(0);

    /* JADX INFO: renamed from: c */
    public static final C4313d f21586c = new C4313d(1);

    /* JADX INFO: renamed from: d */
    public static final C4313d f21587d = new C4313d(2);

    /* JADX INFO: renamed from: e */
    public static final C4313d f21588e = new C4313d(3);

    /* JADX INFO: renamed from: f */
    public static final C4313d f21589f = new C4313d(4);

    /* JADX INFO: renamed from: s */
    public static final C4313d f21590s = new C4313d(5);

    /* JADX INFO: renamed from: H */
    public static final C4313d f21584H = new C4313d(6);

    public /* synthetic */ C4313d(int i11) {
        this.f21591a = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC9190d interfaceC9190dM2941b;
        String strM21019b;
        boolean z9 = false;
        int i11 = 1;
        switch (this.f21591a) {
            case 0:
                InterfaceC9190d it = (InterfaceC9190d) obj;
                int i12 = AbstractC4315e.f21592l;
                AbstractC6405j.m14278f(it, "it");
                return Boolean.valueOf(AbstractC7332o.m15710A(AbstractC4320g0.f21602f, AbstractC11725g.m21019b(it)));
            case 1:
                InterfaceC9190d it2 = (InterfaceC9190d) obj;
                int i13 = AbstractC4315e.f21592l;
                AbstractC6405j.m14278f(it2, "it");
                if ((it2 instanceof InterfaceC9227u) && AbstractC7332o.m15710A(AbstractC4320g0.f21602f, AbstractC11725g.m21019b(it2))) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            case 2:
                InterfaceC9190d it3 = (InterfaceC9190d) obj;
                AbstractC6405j.m14278f(it3, "it");
                return Boolean.valueOf(AbstractC10287v7.m19550a(it3));
            case 3:
                return ((C10458r0) obj).getType();
            case 4:
                InterfaceC9190d it4 = (InterfaceC9190d) obj;
                AbstractC6405j.m14278f(it4, "it");
                return Boolean.valueOf(AbstractC10287v7.m19550a(AbstractC1226e.m2950k(it4)));
            case 5:
                InterfaceC9190d it5 = (InterfaceC9190d) obj;
                AbstractC6405j.m14278f(it5, "it");
                int i14 = AbstractC4311c.f21578l;
                C10444k0 c10444k0 = (C10444k0) it5;
                if (AbstractC8039i.m17081z(c10444k0) && AbstractC1226e.m2941b(c10444k0, new C4075x(i11, c10444k0)) != null) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
            default:
                InterfaceC9190d it6 = (InterfaceC9190d) obj;
                AbstractC6405j.m14278f(it6, "it");
                if (AbstractC8039i.m17081z(it6)) {
                    int i15 = AbstractC4315e.f21592l;
                    EnumC4314d0 enumC4314d0 = null;
                    if (AbstractC4320g0.f21601e.contains(it6.getName()) && (interfaceC9190dM2941b = AbstractC1226e.m2941b(it6, f21586c)) != null && (strM21019b = AbstractC11725g.m21019b(interfaceC9190dM2941b)) != null) {
                        if (AbstractC4320g0.f21598b.contains(strM21019b)) {
                            enumC4314d0 = EnumC4314d0.ONE_COLLECTION_PARAMETER;
                        } else {
                            enumC4314d0 = ((EnumC4318f0) AbstractC7313b0.m15637d(strM21019b, AbstractC4320g0.f21600d)) == EnumC4318f0.NULL ? EnumC4314d0.OBJECT_PARAMETER_GENERIC : EnumC4314d0.OBJECT_PARAMETER_NON_GENERIC;
                        }
                    }
                    if (enumC4314d0 != null) {
                        z9 = true;
                    }
                }
                return Boolean.valueOf(z9);
        }
    }
}
