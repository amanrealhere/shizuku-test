package androidx.room;

import android.database.SQLException;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import mu.C7341x;
import p522w9.AbstractC11267qe;
import p605z5.C13007j;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.room.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0649i1 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C0667o1 f3188H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f3189e;

    /* JADX INFO: renamed from: f */
    public int f3190f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f3191s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0649i1(C0667o1 c0667o1, Continuation continuation, int i11) {
        super(2, continuation);
        this.f3189e = i11;
        this.f3188H = c0667o1;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f3189e) {
            case 0:
                C0649i1 c0649i1 = new C0649i1(this.f3188H, continuation, 0);
                c0649i1.f3191s = obj;
                return c0649i1;
            default:
                C0649i1 c0649i2 = new C0649i1(this.f3188H, continuation, 1);
                c0649i2.f3191s = obj;
                return c0649i2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3189e) {
            case 0:
                return ((C0649i1) create((C13007j) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C0649i1) create((InterfaceC0631c1) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) {
        InterfaceC0631c1 interfaceC0631c1;
        switch (this.f3189e) {
            case 0:
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f3190f;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                    return obj;
                }
                AbstractC11267qe.m20542b(obj);
                C13007j c13007j = (C13007j) this.f3191s;
                this.f3190f = 1;
                Object objM2079a = C0667o1.m2079a(this.f3188H, c13007j, this);
                return objM2079a == enumC9174a ? enumC9174a : objM2079a;
            default:
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f3190f;
                try {
                    if (i12 != 0) {
                        if (i12 == 1) {
                            interfaceC0631c1 = (InterfaceC0631c1) this.f3191s;
                            AbstractC11267qe.m20542b(obj);
                        } else {
                            if (i12 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC11267qe.m20542b(obj);
                        }
                        return (Set) obj;
                    }
                    AbstractC11267qe.m20542b(obj);
                    interfaceC0631c1 = (InterfaceC0631c1) this.f3191s;
                    this.f3191s = interfaceC0631c1;
                    this.f3190f = 1;
                    obj = interfaceC0631c1.mo2063c(this);
                    if (obj == enumC9174a2) {
                        return enumC9174a2;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        EnumC0628b1 enumC0628b1 = EnumC0628b1.IMMEDIATE;
                        C0649i1 c0649i1 = new C0649i1(this.f3188H, null, 0);
                        this.f3191s = null;
                        this.f3190f = 2;
                        obj = interfaceC0631c1.mo2062b(enumC0628b1, c0649i1, this);
                        if (obj == enumC9174a2) {
                            return enumC9174a2;
                        }
                        return (Set) obj;
                    }
                } catch (SQLException unused) {
                }
                return C7341x.f30923a;
        }
    }
}
