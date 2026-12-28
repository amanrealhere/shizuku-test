package p040c0;

import android.view.DragEvent;
import androidx.compose.p017ui.focus.C0298a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.C6415t;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.Job;
import p003a2.AbstractC0053r0;
import p003a2.AbstractC0055s0;
import p003a2.InterfaceC0039k0;
import p021ay.AbstractC0878d0;
import p041c1.C1321f;
import p041c1.C1322g;
import p041c1.C1323h;
import p042c2.AbstractC1426f;
import p042c2.EnumC1411a2;
import p042c2.InterfaceC1415b2;
import p081d2.C3790r;
import p081d2.ViewOnDragListenerC3752h1;
import p108e0.C4098b1;
import p108e0.C4104d1;
import p108e0.C4120j;
import p163g0.C4968l0;
import p163g0.C4972n0;
import p180h0.C5217q;
import p207i1.C5597e;
import p255k1.C6274u;
import p403qr.C8642l;
import p450t0.C9619a1;
import p450t0.InterfaceC9679t0;
import p522w9.AbstractC11093ha;
import p522w9.AbstractC11247pd;

/* JADX INFO: renamed from: c0.a */
/* JADX INFO: loaded from: classes.dex */
public final class C1265a extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f5254b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5255c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5256d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f5257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1265a(Object obj, Object obj2, Object obj3, int i11) {
        super(1);
        this.f5254b = i11;
        this.f5255c = obj;
        this.f5256d = obj2;
        this.f5257e = obj3;
    }

    /* JADX WARN: Type inference failed for: r7v33, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.k] */
    /* JADX WARN: Type inference failed for: r8v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.k] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue;
        switch (this.f5254b) {
            case 0:
                C1287l c1287l = (C1287l) obj;
                C1271d c1271d = (C1271d) this.f5255c;
                AbstractC1273e.m3012j(c1287l, c1271d.f5271c);
                C9619a1 c9619a1 = c1287l.f5319e;
                Object objM2998a = C1271d.m2998a(c1271d, c9619a1.getValue());
                if (!AbstractC6405j.m14274b(objM2998a, c9619a1.getValue())) {
                    c1271d.f5271c.f5333b.setValue(objM2998a);
                    ((C1291n) this.f5256d).f5333b.setValue(objM2998a);
                    c1287l.f5323i.setValue(Boolean.FALSE);
                    c1287l.f5318d.invoke();
                    ((Ref$BooleanRef) this.f5257e).f28135a = true;
                }
                return Unit.f28134a;
            case 1:
                C1321f c1321f = (C1321f) this.f5257e;
                C1323h c1323h = (C1323h) this.f5255c;
                LinkedHashMap linkedHashMap = c1323h.f5454b;
                Object obj2 = this.f5256d;
                if (!linkedHashMap.containsKey(obj2)) {
                    c1323h.f5453a.remove(obj2);
                    linkedHashMap.put(obj2, c1321f);
                    return new C1322g(c1321f, c1323h, obj2);
                }
                throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                C4120j c4120j = (C4120j) this.f5255c;
                float f11 = c4120j.f21085h2 ? 1.0f : -1.0f;
                C4104d1 c4104d1 = c4120j.f21083V1;
                C4098b1 c4098b1 = (C4098b1) this.f5257e;
                long jM11548d = c4104d1.m11548d(c4104d1.m11551g(f11 * fFloatValue));
                C4104d1 c4104d2 = c4098b1.f21013a;
                float fM11550f = c4104d1.m11550f(c4104d1.m11548d(C4104d1.m11545a(c4104d2, c4104d2.f21032h, jM11548d, 1))) * f11;
                if (Math.abs(fM11550f) < Math.abs(fFloatValue)) {
                    ((Job) this.f5256d).mo2419e(AbstractC0878d0.m2359a("Scroll animation cancelled because scroll was not consumed (" + fM11550f + " < " + fFloatValue + ')', null));
                }
                return Unit.f28134a;
            case 3:
                AbstractC0055s0 abstractC0055s0 = (AbstractC0055s0) this.f5256d;
                AbstractC0053r0 abstractC0053r0 = (AbstractC0053r0) obj;
                InterfaceC0039k0 interfaceC0039k0 = (InterfaceC0039k0) this.f5257e;
                C4968l0 c4968l0 = (C4968l0) this.f5255c;
                if (c4968l0.f23509j2) {
                    AbstractC0053r0.m129f(abstractC0053r0, abstractC0055s0, interfaceC0039k0.mo119T(c4968l0.f23506Z), interfaceC0039k0.mo119T(c4968l0.f23505V1));
                } else {
                    AbstractC0053r0.m127d(abstractC0053r0, abstractC0055s0, interfaceC0039k0.mo119T(c4968l0.f23506Z), interfaceC0039k0.mo119T(c4968l0.f23505V1));
                }
                return Unit.f28134a;
            case 4:
                AbstractC0055s0 abstractC0055s1 = (AbstractC0055s0) this.f5255c;
                InterfaceC0039k0 interfaceC0039k1 = (InterfaceC0039k0) this.f5256d;
                C4972n0 c4972n0 = (C4972n0) this.f5257e;
                AbstractC0053r0.m127d((AbstractC0053r0) obj, abstractC0055s1, interfaceC0039k1.mo119T(c4972n0.f23523Z.m12400b(interfaceC0039k1.getLayoutDirection())), interfaceC0039k1.mo119T(c4972n0.f23523Z.m12402d()));
                return Unit.f28134a;
            case 5:
                AbstractC0053r0 abstractC0053r1 = (AbstractC0053r0) obj;
                ArrayList arrayList = (ArrayList) this.f5255c;
                C5217q c5217q = (C5217q) this.f5256d;
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    C5217q c5217q2 = (C5217q) arrayList.get(i11);
                    if (c5217q2 != c5217q) {
                        c5217q2.m12679b(abstractC0053r1);
                    }
                }
                if (c5217q != null) {
                    c5217q.m12679b(abstractC0053r1);
                }
                ((InterfaceC9679t0) this.f5257e).getValue();
                return Unit.f28134a;
            case 6:
                InterfaceC1415b2 interfaceC1415b2 = (InterfaceC1415b2) obj;
                C5597e c5597e = (C5597e) interfaceC1415b2;
                if (((ViewOnDragListenerC3752h1) ((C3790r) AbstractC1426f.m3138w((C5597e) this.f5256d)).getDragAndDropManager()).f20035b.contains(c5597e)) {
                    DragEvent dragEvent = (DragEvent) ((C8642l) this.f5257e).f36396b;
                    if (AbstractC11093ha.m20397a(c5597e, AbstractC11247pd.m20526a(dragEvent.getX(), dragEvent.getY()))) {
                        ((C6415t) this.f5255c).f28155a = interfaceC1415b2;
                        return EnumC1411a2.CancelTraversal;
                    }
                }
                return EnumC1411a2.ContinueTraversal;
            default:
                C6274u c6274u = (C6274u) obj;
                if (AbstractC6405j.m14274b(c6274u, (C6274u) this.f5255c)) {
                    zBooleanValue = false;
                } else {
                    if (AbstractC6405j.m14274b(c6274u, ((C0298a) this.f5256d).f1402d)) {
                        throw new IllegalStateException("Focus search landed at the root.");
                    }
                    zBooleanValue = ((Boolean) ((AbstractC6406k) this.f5257e).invoke(c6274u)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1265a(ArrayList arrayList, C5217q c5217q, boolean z9, InterfaceC9679t0 interfaceC9679t0) {
        super(1);
        this.f5254b = 5;
        this.f5255c = arrayList;
        this.f5256d = c5217q;
        this.f5257e = interfaceC9679t0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1265a(C6274u c6274u, C0298a c0298a, Function1 function1) {
        super(1);
        this.f5254b = 7;
        this.f5255c = c6274u;
        this.f5256d = c0298a;
        this.f5257e = (AbstractC6406k) function1;
    }
}
