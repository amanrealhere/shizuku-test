package p199hs;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import p021ay.AbstractC0878d0;
import p021ay.C0873b1;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12165o;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: hs.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C5459d {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25175f = AtomicIntegerFieldUpdater.newUpdater(C5459d.class, "requestLogged");

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f25176g = AtomicIntegerFieldUpdater.newUpdater(C5459d.class, "responseLogged");

    /* JADX INFO: renamed from: a */
    public final InterfaceC5462g f25177a;

    /* JADX INFO: renamed from: b */
    public final StringBuilder f25178b = new StringBuilder();

    /* JADX INFO: renamed from: c */
    public final StringBuilder f25179c = new StringBuilder();

    /* JADX INFO: renamed from: d */
    public final C0873b1 f25180d = AbstractC0878d0.m2362d();

    /* JADX INFO: renamed from: e */
    public final C0873b1 f25181e = AbstractC0878d0.m2362d();
    private volatile /* synthetic */ int requestLogged = 0;
    private volatile /* synthetic */ int responseLogged = 0;

    public C5459d(InterfaceC5462g interfaceC5462g) {
        this.f25177a = interfaceC5462g;
    }

    /* JADX INFO: renamed from: a */
    public final void m13004a() {
        C0873b1 c0873b1 = this.f25180d;
        if (f25175f.compareAndSet(this, 0, 1)) {
            try {
                String string = AbstractC12165o.m21669X(this.f25178b).toString();
                if (string.length() > 0) {
                    this.f25177a.mo4964m(string);
                }
            } finally {
                c0873b1.m2335q0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m13005b(AbstractC9529c abstractC9529c) {
        C5456a c5456a;
        if (abstractC9529c instanceof C5456a) {
            c5456a = (C5456a) abstractC9529c;
            int i11 = c5456a.f25161H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5456a.f25161H = i11 - Integer.MIN_VALUE;
            } else {
                c5456a = new C5456a(this, abstractC9529c);
            }
        } else {
            c5456a = new C5456a(this, abstractC9529c);
        }
        Object obj = c5456a.f25163f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5456a.f25161H;
        Unit unit = Unit.f28134a;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            if (f25176g.compareAndSet(this, 0, 1)) {
                c5456a.f25162e = this;
                c5456a.f25161H = 1;
                if (this.f25180d.mo2426l(c5456a) == enumC9174a) {
                    return enumC9174a;
                }
            }
            return unit;
        }
        if (i12 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this = c5456a.f25162e;
        AbstractC11267qe.m20542b(obj);
        String string = AbstractC12165o.m21669X(this.f25179c).toString();
        if (string.length() > 0) {
            this.f25177a.mo4964m(string);
        }
        return unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m13006c(String str, AbstractC9529c abstractC9529c) {
        C5457b c5457b;
        if (abstractC9529c instanceof C5457b) {
            c5457b = (C5457b) abstractC9529c;
            int i11 = c5457b.f25166L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5457b.f25166L = i11 - Integer.MIN_VALUE;
            } else {
                c5457b = new C5457b(this, abstractC9529c);
            }
        } else {
            c5457b = new C5457b(this, abstractC9529c);
        }
        Object obj = c5457b.f25169s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5457b.f25166L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c5457b.f25167e = this;
            c5457b.f25168f = str;
            c5457b.f25166L = 1;
            if (this.f25181e.mo2426l(c5457b) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c5457b.f25168f;
            this = c5457b.f25167e;
            AbstractC11267qe.m20542b(obj);
        }
        this.f25179c.append(str);
        return Unit.f28134a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m13007d(String str, AbstractC9529c abstractC9529c) {
        C5458c c5458c;
        if (abstractC9529c instanceof C5458c) {
            c5458c = (C5458c) abstractC9529c;
            int i11 = c5458c.f25171L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c5458c.f25171L = i11 - Integer.MIN_VALUE;
            } else {
                c5458c = new C5458c(this, abstractC9529c);
            }
        } else {
            c5458c = new C5458c(this, abstractC9529c);
        }
        Object obj = c5458c.f25174s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c5458c.f25171L;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            c5458c.f25172e = this;
            c5458c.f25173f = str;
            c5458c.f25171L = 1;
            if (this.f25180d.mo2426l(c5458c) == enumC9174a) {
                return enumC9174a;
            }
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = c5458c.f25173f;
            this = c5458c.f25172e;
            AbstractC11267qe.m20542b(obj);
        }
        this.f25177a.mo4964m(AbstractC12165o.m21669X(str).toString());
        return Unit.f28134a;
    }

    /* JADX INFO: renamed from: e */
    public final void m13008e(String str) {
        String string = AbstractC12165o.m21669X(str).toString();
        StringBuilder sb2 = this.f25179c;
        sb2.append(string);
        sb2.append('\n');
        this.f25181e.m2335q0();
    }
}
