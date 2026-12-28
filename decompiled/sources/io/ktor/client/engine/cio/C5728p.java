package io.ktor.client.engine.cio;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5797m0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p004a3.AbstractC0073a;
import p131ey.AbstractC4374e1;
import p233j4.InterfaceC6057g;
import p302m4.C7154f;
import p355os.C7998v;
import p404qs.AbstractC8695i;
import p447sq.C9481a;
import p461tq.AbstractC9875z0;
import p461tq.C9826d;
import p461tq.C9833f0;
import p461tq.C9839h0;
import p461tq.C9847l0;
import p461tq.C9850n;
import p461tq.C9874z;
import p522w9.AbstractC11267qe;
import p522w9.AbstractC11319ta;
import p566xx.AbstractC12165o;
import ps.AbstractC8259e;
import ps.C8262h;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: io.ktor.client.engine.cio.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C5728p extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ long f25973H;

    /* JADX INFO: renamed from: L */
    public Object f25974L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f25975M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Object f25976Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Object f25977X;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f25978e = 0;

    /* JADX INFO: renamed from: f */
    public int f25979f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ String f25980s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5728p(C7998v c7998v, long j11, String str, C8262h c8262h, InterfaceC5753h0 interfaceC5753h0, Continuation continuation) {
        super(2, continuation);
        this.f25975M = c7998v;
        this.f25973H = j11;
        this.f25980s = str;
        this.f25976Q = c8262h;
        this.f25977X = interfaceC5753h0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f25978e) {
            case 0:
                C5728p c5728p = new C5728p((C7998v) this.f25975M, this.f25973H, this.f25980s, (C8262h) this.f25976Q, (InterfaceC5753h0) this.f25977X, continuation);
                c5728p.f25974L = obj;
                return c5728p;
            default:
                return new C5728p((C9847l0) this.f25975M, (InterfaceC6057g) this.f25976Q, this.f25980s, this.f25973H, (C9481a) this.f25977X, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f25978e) {
            case 0:
                return ((C5728p) create((C5797m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C5728p) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0073  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0181  */
    /* JADX WARN: Code duplicated, block: B:78:0x0189  */
    /* JADX WARN: Code duplicated, block: B:81:0x0192  */
    /* JADX WARN: Code duplicated, block: B:85:0x0199  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b3  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
    
        if (r0 == r11) goto L25;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException, C9839h0, C9874z {
        long j11;
        Object objM20566a;
        boolean z9;
        Object objM11846m;
        C7154f c7154f;
        String str;
        Object objM19084c;
        String strM19052d;
        long j12;
        String str2;
        long j13;
        String str3;
        int i11 = this.f25978e;
        String str4 = this.f25980s;
        Unit unit = Unit.f28134a;
        Object obj2 = this.f25977X;
        Object obj3 = this.f25975M;
        Object obj4 = this.f25976Q;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f25979f;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return unit;
                }
                AbstractC11267qe.m20542b(obj);
                C7998v c7998v = (C7998v) obj3;
                C8262h c8262h = (C8262h) obj4;
                InterfaceC5753h0 interfaceC5753h0 = (InterfaceC5753h0) obj2;
                C5743c0 c5743c0 = ((C5797m0) this.f25974L).f26214a;
                this.f25979f = 1;
                if (str4 == null) {
                    j11 = this.f25973H;
                    if (j11 != -1) {
                        objM20566a = AbstractC11319ta.m20566a(interfaceC5753h0, c5743c0, j11, this);
                        if (objM20566a != EnumC9174a.COROUTINE_SUSPENDED) {
                            objM20566a = unit;
                        }
                    } else {
                        if (!(c8262h == null && c8262h.f34814a) || (c8262h == null && AbstractC6405j.m14274b(c7998v, C7998v.f33909f))) {
                            objM20566a = AbstractC11319ta.m20566a(interfaceC5753h0, c5743c0, Long.MAX_VALUE, this);
                            if (objM20566a != EnumC9174a.COROUTINE_SUSPENDED) {
                            }
                        } else {
                            c5743c0.mo13305b(new IllegalStateException("Failed to parse request body: request body length should be specified,\nchunked transfer encoding should be used or\nkeep-alive should be disabled (connection: close)"));
                        }
                        objM20566a = unit;
                    }
                } else {
                    if (AbstractC8695i.m17855a(str4, "chunked")) {
                        z9 = true;
                    } else if (AbstractC8695i.m17855a(str4, "identity")) {
                        z9 = false;
                    } else {
                        Iterator it = AbstractC12165o.m21661P(str4, new String[]{","}, 6).iterator();
                        z9 = false;
                        while (it.hasNext()) {
                            String lowerCase = AbstractC12165o.m21669X((String) it.next()).toString().toLowerCase(Locale.ROOT);
                            AbstractC6405j.m14277e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                            if (lowerCase.equals("chunked")) {
                                if (z9) {
                                    throw new IllegalArgumentException("Double-chunked TE is not supported: " + ((Object) str4));
                                }
                                z9 = true;
                            } else if (!lowerCase.equals("identity")) {
                                throw new IllegalArgumentException("Unsupported transfer encoding ".concat(lowerCase));
                            }
                        }
                    }
                    if (z9) {
                        objM20566a = AbstractC8259e.m17352a(interfaceC5753h0, c5743c0, this);
                        EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                        if (objM20566a != enumC9174a2) {
                            objM20566a = unit;
                        }
                        if (objM20566a != enumC9174a2) {
                            objM20566a = unit;
                        }
                    } else {
                        j11 = this.f25973H;
                        if (j11 != -1) {
                            objM20566a = AbstractC11319ta.m20566a(interfaceC5753h0, c5743c0, j11, this);
                            if (objM20566a != EnumC9174a.COROUTINE_SUSPENDED) {
                                objM20566a = unit;
                            }
                        } else {
                            if (c8262h == null && c8262h.f34814a) {
                                objM20566a = AbstractC11319ta.m20566a(interfaceC5753h0, c5743c0, Long.MAX_VALUE, this);
                                if (objM20566a != EnumC9174a.COROUTINE_SUSPENDED) {
                                    objM20566a = unit;
                                }
                            } else {
                                objM20566a = AbstractC11319ta.m20566a(interfaceC5753h0, c5743c0, Long.MAX_VALUE, this);
                                if (objM20566a != EnumC9174a.COROUTINE_SUSPENDED) {
                                    objM20566a = unit;
                                }
                            }
                        }
                    }
                }
                return objM20566a == enumC9174a ? enumC9174a : unit;
            default:
                C9481a c9481a = (C9481a) obj2;
                InterfaceC6057g interfaceC6057g = (InterfaceC6057g) obj4;
                C9847l0 c9847l0 = (C9847l0) obj3;
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f25979f;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    this.f25979f = 1;
                    if (AbstractC9875z0.m19100s(c9847l0, interfaceC6057g, str4, this) != enumC9174a3) {
                    }
                    return enumC9174a3;
                }
                if (i13 == 1) {
                    AbstractC11267qe.m20542b(obj);
                } else {
                    if (i13 == 2) {
                        C7154f c7154f2 = (C7154f) this.f25974L;
                        AbstractC11267qe.m20542b(obj);
                        c7154f = c7154f2;
                        objM11846m = obj;
                        str = (String) objM11846m;
                        if (str == null) {
                            this.f25974L = null;
                            this.f25979f = 3;
                            objM19084c = AbstractC9875z0.m19084c((C9847l0) obj3, (InterfaceC6057g) obj4, c7154f, this.f25973H, this);
                            break;
                        }
                        C9833f0 c9833f0 = C9833f0.f40334a;
                        strM19052d = C9833f0.m19052d(str);
                        C9850n c9850nM19091j = AbstractC9875z0.m19091j(str);
                        j12 = c9850nM19091j.f40394b;
                        str2 = c9850nM19091j.f40393a;
                        C9850n c9850nM19091j2 = AbstractC9875z0.m19091j(str4);
                        j13 = c9850nM19091j2.f40394b;
                        str3 = c9850nM19091j2.f40393a;
                        if (!str2.equals(str3)) {
                            throw new C9874z(AbstractC0073a.m162n("binding origin mismatch: trusted=", str2, " inclusion=", str3));
                        }
                        if (j12 != j13 && Arrays.equals(c9850nM19091j.f40395c, c9850nM19091j2.f40395c)) {
                            c9847l0.f40382f.m18988x0(str4, strM19052d);
                            return unit;
                        }
                        if (j12 <= j13) {
                            c9847l0.m19070a(str, str4, c9481a);
                        } else {
                            c9847l0.m19070a(str4, str, c9481a);
                        }
                        c9847l0.f40382f.m18988x0(str4, strM19052d);
                        return unit;
                    }
                    if (i13 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    objM19084c = obj;
                }
                str = (String) objM19084c;
                C9833f0 c9833f1 = C9833f0.f40334a;
                strM19052d = C9833f0.m19052d(str);
                C9850n c9850nM19091j3 = AbstractC9875z0.m19091j(str);
                j12 = c9850nM19091j3.f40394b;
                str2 = c9850nM19091j3.f40393a;
                C9850n c9850nM19091j4 = AbstractC9875z0.m19091j(str4);
                j13 = c9850nM19091j4.f40394b;
                str3 = c9850nM19091j4.f40393a;
                if (!str2.equals(str3)) {
                    throw new C9874z(AbstractC0073a.m162n("binding origin mismatch: trusted=", str2, " inclusion=", str3));
                }
                if (j12 != j13) {
                }
                if (j12 <= j13) {
                    c9847l0.m19070a(str, str4, c9481a);
                } else {
                    c9847l0.m19070a(str4, str, c9481a);
                }
                c9847l0.f40382f.m18988x0(str4, strM19052d);
                return unit;
                C7154f c7154fM19090i = AbstractC9875z0.m19090i(c9847l0.m19074e());
                C9826d c9826d = new C9826d(interfaceC6057g.getData(), c7154fM19090i, 2);
                this.f25974L = c7154fM19090i;
                this.f25979f = 2;
                objM11846m = AbstractC4374e1.m11846m(c9826d, this);
                if (objM11846m != enumC9174a3) {
                    c7154f = c7154fM19090i;
                    str = (String) objM11846m;
                    if (str == null) {
                        this.f25974L = null;
                        this.f25979f = 3;
                        objM19084c = AbstractC9875z0.m19084c((C9847l0) obj3, (InterfaceC6057g) obj4, c7154f, this.f25973H, this);
                        break;
                    }
                    C9833f0 c9833f2 = C9833f0.f40334a;
                    strM19052d = C9833f0.m19052d(str);
                    C9850n c9850nM19091j5 = AbstractC9875z0.m19091j(str);
                    j12 = c9850nM19091j5.f40394b;
                    str2 = c9850nM19091j5.f40393a;
                    C9850n c9850nM19091j6 = AbstractC9875z0.m19091j(str4);
                    j13 = c9850nM19091j6.f40394b;
                    str3 = c9850nM19091j6.f40393a;
                    if (!str2.equals(str3)) {
                        throw new C9874z(AbstractC0073a.m162n("binding origin mismatch: trusted=", str2, " inclusion=", str3));
                    }
                    if (j12 != j13) {
                    }
                    if (j12 <= j13) {
                        c9847l0.m19070a(str, str4, c9481a);
                    } else {
                        c9847l0.m19070a(str4, str, c9481a);
                    }
                    c9847l0.f40382f.m18988x0(str4, strM19052d);
                    return unit;
                }
                return enumC9174a3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5728p(C9847l0 c9847l0, InterfaceC6057g interfaceC6057g, String str, long j11, C9481a c9481a, Continuation continuation) {
        super(2, continuation);
        this.f25975M = c9847l0;
        this.f25976Q = interfaceC6057g;
        this.f25980s = str;
        this.f25973H = j11;
        this.f25977X = c9481a;
    }
}
