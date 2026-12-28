package bt;

import androidx.fragment.app.C0422a2;
import java.io.IOException;
import java.io.Writer;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C6413r;
import p131ey.C4425x;
import p131ey.InterfaceC4390k;
import p522w9.AbstractC11267qe;
import p610zc.C13107k;
import p610zc.C13111o;
import p610zc.C13112p;
import ru.EnumC9174a;

/* JADX INFO: renamed from: bt.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C1200d implements InterfaceC4390k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5096a = 0;

    /* JADX INFO: renamed from: b */
    public int f5097b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5098c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f5099d;

    public C1200d(C6413r c6413r, int i11, InterfaceC4390k interfaceC4390k) {
        this.f5098c = c6413r;
        this.f5097b = i11;
        this.f5099d = interfaceC4390k;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p131ey.InterfaceC4390k
    /* JADX INFO: renamed from: h */
    public final Object mo2071h(Object obj, Continuation continuation) throws IOException {
        Writer c0422a2;
        Writer c0422a3;
        C4425x c4425x;
        switch (this.f5096a) {
            case 0:
                Writer writer = (Writer) this.f5098c;
                int i11 = this.f5097b;
                this.f5097b = i11 + 1;
                if (i11 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                if (i11 > 0) {
                    writer.write(44);
                }
                C13107k c13107k = ((C1202f) this.f5099d).f5104a;
                if (obj == null) {
                    C13112p c13112p = C13112p.f48317a;
                    if (writer != null) {
                        c0422a2 = writer;
                    } else {
                        try {
                            c0422a2 = new C0422a2(writer);
                        } catch (IOException e2) {
                            throw new C13111o(e2);
                        }
                    }
                    c13107k.m22578k(c13112p, c13107k.m22576i(c0422a2));
                    break;
                } else {
                    Class<?> cls = obj.getClass();
                    if (writer != null) {
                        c0422a3 = writer;
                    } else {
                        try {
                            c0422a3 = new C0422a2(writer);
                        } catch (IOException e11) {
                            throw new C13111o(e11);
                        }
                    }
                    c13107k.m22579l(obj, cls, c13107k.m22576i(c0422a3));
                    break;
                }
                writer.flush();
                return Unit.f28134a;
            default:
                if (continuation instanceof C4425x) {
                    c4425x = (C4425x) continuation;
                    int i12 = c4425x.f21938s;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        c4425x.f21938s = i12 - Integer.MIN_VALUE;
                    } else {
                        c4425x = new C4425x(this, continuation);
                    }
                } else {
                    c4425x = new C4425x(this, continuation);
                }
                Object obj2 = c4425x.f21936e;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = c4425x.f21938s;
                Unit unit = Unit.f28134a;
                if (i13 == 0) {
                    AbstractC11267qe.m20542b(obj2);
                    C6413r c6413r = (C6413r) this.f5098c;
                    int i14 = c6413r.f28153a;
                    if (i14 >= this.f5097b) {
                        InterfaceC4390k interfaceC4390k = (InterfaceC4390k) this.f5099d;
                        c4425x.f21938s = 1;
                        if (interfaceC4390k.mo2071h(obj, c4425x) == enumC9174a) {
                            return enumC9174a;
                        }
                    } else {
                        c6413r.f28153a = i14 + 1;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj2);
                }
                return unit;
        }
    }

    public C1200d(Writer writer, C1202f c1202f) {
        this.f5098c = writer;
        this.f5099d = c1202f;
    }
}
