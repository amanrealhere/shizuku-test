package f00;

import b50.AbstractC1064d;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;
import p410qz.AbstractC8774n;
import p410qz.AbstractC8792t;
import p410qz.AbstractC8803w1;
import p410qz.C8736a0;
import p410qz.C8762j;
import p410qz.InterfaceC8750f;
import p410qz.InterfaceC8753g;

/* JADX INFO: renamed from: f00.l0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4490l0 extends AbstractC8774n implements InterfaceC8750f {

    /* JADX INFO: renamed from: a */
    public final AbstractC8792t f22064a;

    public C4490l0(AbstractC8792t abstractC8792t) {
        if (!(abstractC8792t instanceof C8736a0) && !(abstractC8792t instanceof C8762j)) {
            throw new IllegalArgumentException("unknown object passed to Time");
        }
        this.f22064a = abstractC8792t;
    }

    /* JADX INFO: renamed from: r */
    public static C4490l0 m11906r(InterfaceC8753g interfaceC8753g) {
        if (interfaceC8753g == null || (interfaceC8753g instanceof C4490l0)) {
            return (C4490l0) interfaceC8753g;
        }
        if (interfaceC8753g instanceof C8736a0) {
            return new C4490l0((C8736a0) interfaceC8753g);
        }
        if (interfaceC8753g instanceof C8762j) {
            return new C4490l0((C8762j) interfaceC8753g);
        }
        throw new IllegalArgumentException("unknown object in factory: ".concat(interfaceC8753g.getClass().getName()));
    }

    @Override // p410qz.AbstractC8774n, p410qz.InterfaceC8753g
    /* JADX INFO: renamed from: f */
    public final AbstractC8792t mo2505f() {
        return this.f22064a;
    }

    /* JADX INFO: renamed from: q */
    public final Date m11907q() {
        try {
            AbstractC8792t abstractC8792t = this.f22064a;
            if (!(abstractC8792t instanceof C8736a0)) {
                return ((C8762j) abstractC8792t).m17981E();
            }
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMddHHmmssz", AbstractC8803w1.f36743a);
            simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "Z"));
            String strM17938C = ((C8736a0) abstractC8792t).m17938C();
            return simpleDateFormat.parse((strM17938C.charAt(0) < '5' ? "20" : "19").concat(strM17938C));
        } catch (ParseException e2) {
            throw AbstractC1064d.m2614B(e2, "invalid date string");
        }
    }

    /* JADX INFO: renamed from: s */
    public final String m11908s() {
        AbstractC8792t abstractC8792t = this.f22064a;
        if (!(abstractC8792t instanceof C8736a0)) {
            return ((C8762j) abstractC8792t).m17982G();
        }
        String strM17938C = ((C8736a0) abstractC8792t).m17938C();
        return strM17938C.charAt(0) < '5' ? "20".concat(strM17938C) : "19".concat(strM17938C);
    }

    public final String toString() {
        return m11908s();
    }
}
