package androidx.room;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;
import mx.C7402j;
import mx.C7404l;
import mx.C7412t;
import mx.InterfaceC7403k;
import p081d2.C3790r;
import p243jn.AbstractC6161j;
import p255k1.C6255b;
import p274l1.C6519d;
import p295lx.AbstractC7022x;
import p447sq.C9481a;
import p463ty.C9911j;
import py.InterfaceC8354g;

/* JADX INFO: renamed from: androidx.room.j0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0651j0 extends AbstractC6403h implements Function2 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3193a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0651j0(int i11, Object obj, Class cls, String str, String str2, int i12, int i13) {
        super(i11, i12, cls, obj, str, str2);
        this.f3193a = i13;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3193a) {
            case 0:
                return AbstractC6161j.m13953a((RoomDatabase) this.receiver, (Continuation) obj2, (Function1) obj);
            case 1:
                return AbstractC6161j.m13953a((RoomDatabase) this.receiver, (Continuation) obj2, (Function1) obj);
            case 2:
                return Boolean.valueOf(C3790r.m11123c((C3790r) this.receiver, (C6255b) obj, (C6519d) obj2));
            case 3:
                AbstractC7022x p3 = (AbstractC7022x) obj;
                AbstractC7022x p11 = (AbstractC7022x) obj2;
                AbstractC6405j.m14278f(p3, "p0");
                AbstractC6405j.m14278f(p11, "p1");
                ((C7412t) this.receiver).getClass();
                InterfaceC7403k.f31033b.getClass();
                C7404l c7404l = C7402j.f31032b;
                return Boolean.valueOf(c7404l.m15938b(p3, p11) && !c7404l.m15938b(p11, p3));
            case 4:
                AbstractC7022x p12 = (AbstractC7022x) obj;
                AbstractC7022x p13 = (AbstractC7022x) obj2;
                AbstractC6405j.m14278f(p12, "p0");
                AbstractC6405j.m14278f(p13, "p1");
                return Boolean.valueOf(((C7404l) this.receiver).m15937a(p12, p13));
            case 5:
                byte[] p14 = (byte[]) obj;
                byte[] p15 = (byte[]) obj2;
                AbstractC6405j.m14278f(p14, "p0");
                AbstractC6405j.m14278f(p15, "p1");
                return ((C9481a) this.receiver).m18620a(p14, p15);
            default:
                InterfaceC8354g p16 = (InterfaceC8354g) obj;
                int iIntValue = ((Number) obj2).intValue();
                AbstractC6405j.m14278f(p16, "p0");
                C9911j c9911j = (C9911j) this.receiver;
                c9911j.getClass();
                boolean z9 = !p16.mo17480n(iIntValue) && p16.mo17479m(iIntValue).mo17474h();
                c9911j.f40585b = z9;
                return Boolean.valueOf(z9);
        }
    }
}
