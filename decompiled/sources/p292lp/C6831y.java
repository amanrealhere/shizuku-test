package p292lp;

import androidx.lifecycle.C0550m0;
import androidx.room.EnumC0628b1;
import com.sec.spac.core.data.local.p075db.model.LTTModel;
import io.ktor.utils.p222io.InterfaceC5793k0;
import io.ktor.utils.p222io.jvm.javaio.AbstractC5782e;
import io.ktor.utils.p222io.jvm.javaio.C5788k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import lu.C6866o;
import p115e8.C4206c;
import p522w9.AbstractC11267qe;
import p578y9.AbstractC12417gd;
import p605z5.C13012o;
import rs.C9155g;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: lp.y */
/* JADX INFO: loaded from: classes2.dex */
public final class C6831y extends AbstractC9534h implements Function1 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f29753H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f29754L;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f29755e = 1;

    /* JADX INFO: renamed from: f */
    public int f29756f;

    /* JADX INFO: renamed from: s */
    public Object f29757s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6831y(InterfaceC5793k0 interfaceC5793k0, C9155g c9155g, Continuation continuation) {
        super(1, continuation);
        this.f29753H = interfaceC5793k0;
        this.f29754L = c9155g;
    }

    /* JADX WARN: Type inference failed for: r3v6, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Continuation continuation) {
        switch (this.f29755e) {
            case 0:
                return new C6831y((Function0) this.f29757s, (C6815m0) this.f29753H, (String) this.f29754L, continuation);
            case 1:
                return new C6831y((InterfaceC5793k0) this.f29753H, (C9155g) this.f29754L, continuation);
            default:
                return new C6831y((C13012o) this.f29757s, (EnumC0628b1) this.f29753H, (Function2) this.f29754L, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.f29755e) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((C6831y) create(continuation)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [kotlin.jvm.functions.Function2, su.h] */
    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        Throwable th2;
        C5788k c5788k;
        int i11 = this.f29755e;
        Object obj2 = this.f29754L;
        Object obj3 = this.f29753H;
        switch (i11) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f29756f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    if (((Boolean) ((Function0) this.f29757s).invoke()).booleanValue()) {
                        C4206c c4206c = ((C6815m0) obj3).f29662b;
                        this.f29756f = 1;
                        obj = c4206c.m11601G(this);
                        if (obj == enumC9174a) {
                            return enumC9174a;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC11267qe.m20542b(obj);
                LTTModel lTTModel = (LTTModel) obj;
                boolean z9 = lTTModel != null && AbstractC6405j.m14274b(lTTModel.getLtt(), (String) obj2);
                return Boolean.valueOf(z9);
            case 1:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i13 = this.f29756f;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5788k = (C5788k) this.f29757s;
                    try {
                        AbstractC11267qe.m20542b(obj);
                        AbstractC12417gd.m21935a(c5788k, null);
                        return Unit.f28134a;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            AbstractC12417gd.m21935a(c5788k, th2);
                            throw th4;
                        }
                    }
                }
                AbstractC11267qe.m20542b(obj);
                InterfaceC5793k0 interfaceC5793k0 = (InterfaceC5793k0) obj3;
                C6866o c6866o = AbstractC5782e.f26169a;
                AbstractC6405j.m14278f(interfaceC5793k0, "<this>");
                C5788k c5788k2 = new C5788k(interfaceC5793k0);
                try {
                    C0550m0 c0550m0 = ((C9155g) obj2).f38011a;
                    this.f29757s = c5788k2;
                    this.f29756f = 1;
                    if (c0550m0.invoke(c5788k2, this) == enumC9174a2) {
                        return enumC9174a2;
                    }
                    c5788k = c5788k2;
                    AbstractC12417gd.m21935a(c5788k, null);
                    return Unit.f28134a;
                } catch (Throwable th5) {
                    th2 = th5;
                    c5788k = c5788k2;
                    throw th2;
                }
            default:
                EnumC9174a enumC9174a3 = EnumC9174a.COROUTINE_SUSPENDED;
                int i14 = this.f29756f;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                this.f29756f = 1;
                Object objM22524e = ((C13012o) this.f29757s).m22524e((EnumC0628b1) obj3, (AbstractC9534h) obj2, this);
                return objM22524e == enumC9174a3 ? enumC9174a3 : objM22524e;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6831y(Function0 function0, C6815m0 c6815m0, String str, Continuation continuation) {
        super(1, continuation);
        this.f29757s = function0;
        this.f29753H = c6815m0;
        this.f29754L = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6831y(C13012o c13012o, EnumC0628b1 enumC0628b1, Function2 function2, Continuation continuation) {
        super(1, continuation);
        this.f29757s = c13012o;
        this.f29753H = enumC0628b1;
        this.f29754L = (AbstractC9534h) function2;
    }
}
