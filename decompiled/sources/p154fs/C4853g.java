package p154fs;

import com.samsung.android.ocr.AbstractC2834b;
import gt.AbstractC5163e;
import h50.InterfaceC5323a;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import nu.C7654d;
import p027b4.C0998f;
import p077ct.C3540a;
import p077ct.C3548i;
import p267ks.C6431d;
import p355os.C7973b0;
import p355os.C7977d0;
import p355os.C7983g0;
import p355os.C7990n;
import p355os.C7991o;
import p355os.InterfaceC8002z;
import p474u9.AbstractC10295w5;
import p522w9.AbstractC11267qe;
import p545x9.AbstractC11690d0;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: fs.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C4853g extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: e */
    public /* synthetic */ AbstractC5163e f23228e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C4855h f23229f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4853g(C4855h c4855h, Continuation continuation) {
        super(3, continuation);
        this.f23229f = c4855h;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C4853g c4853g = new C4853g(this.f23229f, (Continuation) obj3);
        c4853g.f23228e = (AbstractC5163e) obj;
        Unit unit = Unit.f28134a;
        c4853g.invokeSuspend(unit);
        return unit;
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        AbstractC11267qe.m20542b(obj);
        AbstractC5163e abstractC5163e = this.f23228e;
        String string = ((C6431d) abstractC5163e.f24158a).f28186a.toString();
        C4851f c4851f = new C4851f();
        C6431d c6431d = (C6431d) abstractC5163e.f24158a;
        C7990n c7990n = c6431d.f28188c;
        C7990n c7990n2 = c4851f.f23222a;
        AbstractC10295w5.m19554a(c7990n2, c7990n);
        this.f23229f.f23234a.invoke(c4851f);
        C7983g0 c7983g0M17046b = c4851f.f23223b.m17046b();
        C4841a c4841a = C4855h.f23232b;
        C7973b0 c7973b0 = c6431d.f28186a;
        if (AbstractC6405j.m14274b(c7973b0.f33849a, C7977d0.f33863c)) {
            C7977d0 c7977d0 = c7983g0M17046b.f33874a;
            AbstractC6405j.m14278f(c7977d0, "<set-?>");
            c7973b0.f33849a = c7977d0;
        }
        if (c7973b0.f33850b.length() <= 0) {
            C7973b0 c7973b1 = new C7973b0();
            AbstractC11690d0.m20973e(c7973b1, c7983g0M17046b);
            C7977d0 c7977d1 = c7973b0.f33849a;
            AbstractC6405j.m14278f(c7977d1, "<set-?>");
            c7973b1.f33849a = c7977d1;
            int i11 = c7973b0.f33851c;
            if (i11 != 0) {
                c7973b1.f33851c = i11;
            }
            List listM15773c = c7973b1.f33856h;
            List list = c7973b0.f33856h;
            if (!list.isEmpty()) {
                if (listM15773c.isEmpty() || ((CharSequence) AbstractC7332o.m15720H(list)).length() == 0) {
                    listM15773c = list;
                } else {
                    C7654d c7654d = new C7654d((list.size() + listM15773c.size()) - 1);
                    int size = listM15773c.size() - 1;
                    for (int i12 = 0; i12 < size; i12++) {
                        c7654d.add(listM15773c.get(i12));
                    }
                    c7654d.addAll(list);
                    listM15773c = AbstractC7333p.m15773c(c7654d);
                }
            }
            AbstractC6405j.m14278f(listM15773c, "<set-?>");
            c7973b1.f33856h = listM15773c;
            if (c7973b0.f33855g.length() > 0) {
                String str = c7973b0.f33855g;
                AbstractC6405j.m14278f(str, "<set-?>");
                c7973b1.f33855g = str;
            }
            C7990n c7990n3 = new C7990n(1);
            AbstractC10295w5.m19554a(c7990n3, c7973b1.f33857i);
            InterfaceC8002z value = c7973b0.f33857i;
            AbstractC6405j.m14278f(value, "value");
            c7973b1.f33857i = value;
            c7973b1.f33858j = new C0998f(value);
            for (Map.Entry entry : c7990n3.entries()) {
                String str2 = (String) entry.getKey();
                List list2 = (List) entry.getValue();
                if (!c7973b1.f33857i.contains(str2)) {
                    c7973b1.f33857i.mo2546I(str2, list2);
                }
            }
            AbstractC11690d0.m20972d(c7973b0, c7973b1);
        }
        C3548i c3548i = c4851f.f23224c;
        for (C3540a c3540a : AbstractC7332o.m15762v0(c3548i.m10776d().keySet())) {
            if (!c6431d.f28191f.m10774b(c3540a)) {
                c6431d.f28191f.m10778f(c3540a, c3548i.m10775c(c3540a));
            }
        }
        c6431d.f28188c.clear();
        c6431d.f28188c.m2698H0(new C7991o((Map) c7990n2.f4851b));
        InterfaceC5323a interfaceC5323a = AbstractC4857i.f23238a;
        StringBuilder sbM8501r = AbstractC2834b.m8501r("Applied DefaultRequest to ", string, ". New url: ");
        sbM8501r.append(c6431d.f28186a);
        interfaceC5323a.mo12798d(sbM8501r.toString());
        return Unit.f28134a;
    }
}
