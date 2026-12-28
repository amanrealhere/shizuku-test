package p079d0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import p021ay.AbstractC0878d0;
import p108e0.C4127l0;
import p134f0.C4462i;
import p134f0.C4463j;
import p134f0.C4464k;
import p134f0.C4465l;
import p134f0.InterfaceC4461h;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: d0.b */
/* JADX INFO: loaded from: classes.dex */
public final class C3628b extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ C4127l0 f19582H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ long f19583L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ C4462i f19584M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ C3669s f19585Q;

    /* JADX INFO: renamed from: e */
    public boolean f19586e;

    /* JADX INFO: renamed from: f */
    public int f19587f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f19588s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3628b(C4127l0 c4127l0, long j11, C4462i c4462i, C3669s c3669s, Continuation continuation) {
        super(2, continuation);
        this.f19582H = c4127l0;
        this.f19583L = j11;
        this.f19584M = c4462i;
        this.f19585Q = c3669s;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C3628b c3628b = new C3628b(this.f19582H, this.f19583L, this.f19584M, this.f19585Q, continuation);
        c3628b.f19588s = obj;
        return c3628b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3628b) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008d  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ad, code lost:
    
        if (r15.m11867a(r2, r17) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ca, code lost:
    
        if (r15.m11867a(r3, r17) == r1) goto L40;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4464k c4464k;
        Job jobM2345C;
        Object objM11558d;
        boolean z9;
        C4464k c4464k2;
        C4465l c4465l;
        C4465l c4465l2;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f19587f;
        C3669s c3669s = this.f19585Q;
        C4462i c4462i = this.f19584M;
        if (i11 == 0) {
            AbstractC11267qe.m20542b(obj);
            c4464k = null;
            jobM2345C = AbstractC0878d0.m2345C((CoroutineScope) this.f19588s, null, null, new C3625a(0, this.f19583L, c3669s, this.f19584M, null), 3);
            this.f19588s = jobM2345C;
            this.f19587f = 1;
            objM11558d = this.f19582H.m11558d(this);
            if (objM11558d != enumC9174a) {
            }
            return enumC9174a;
        }
        if (i11 == 1) {
            jobM2345C = (Job) this.f19588s;
            AbstractC11267qe.m20542b(obj);
            c4464k = null;
            objM11558d = obj;
        } else if (i11 == 2) {
            z9 = this.f19586e;
            AbstractC11267qe.m20542b(obj);
            c4464k = null;
            if (z9) {
                c4464k2 = new C4464k(this.f19583L);
                c4465l = new C4465l(c4464k2);
                this.f19588s = c4465l;
                this.f19587f = 3;
                if (c4462i.m11867a(c4464k2, this) != enumC9174a) {
                    c4465l2 = c4465l;
                    this.f19588s = c4464k;
                    this.f19587f = 4;
                }
                return enumC9174a;
            }
        } else if (i11 == 3) {
            c4465l2 = (C4465l) this.f19588s;
            AbstractC11267qe.m20542b(obj);
            c4464k = null;
            this.f19588s = c4464k;
            this.f19587f = 4;
        } else {
            if (i11 != 4 && i11 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            c4464k = null;
        }
        c3669s.f19729q2 = c4464k;
        return Unit.f28134a;
        boolean zBooleanValue = ((Boolean) objM11558d).booleanValue();
        if (!jobM2345C.mo2415a()) {
            C4464k c4464k3 = c3669s.f19729q2;
            if (c4464k3 != null) {
                InterfaceC4461h c4465l3 = zBooleanValue ? new C4465l(c4464k3) : new C4463j(c4464k3);
                this.f19588s = c4464k;
                this.f19587f = 5;
            }
            c3669s.f19729q2 = c4464k;
            return Unit.f28134a;
        }
        this.f19588s = c4464k;
        this.f19586e = zBooleanValue;
        this.f19587f = 2;
        if (AbstractC0878d0.m2370l(jobM2345C, this) != enumC9174a) {
            z9 = zBooleanValue;
            if (z9) {
                c4464k2 = new C4464k(this.f19583L);
                c4465l = new C4465l(c4464k2);
                this.f19588s = c4465l;
                this.f19587f = 3;
                if (c4462i.m11867a(c4464k2, this) != enumC9174a) {
                    c4465l2 = c4465l;
                    this.f19588s = c4464k;
                    this.f19587f = 4;
                }
            }
            c3669s.f19729q2 = c4464k;
            return Unit.f28134a;
        }
        return enumC9174a;
    }
}
