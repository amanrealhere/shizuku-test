package np;

import com.sec.spac.core.data.local.C3298b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: np.k1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C7605k1 extends AbstractC9534h implements Function3 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ boolean f31847H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ C7608l1 f31848L;

    /* JADX INFO: renamed from: e */
    public int f31849e;

    /* JADX INFO: renamed from: f */
    public /* synthetic */ String f31850f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ byte[] f31851s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7605k1(boolean z9, C7608l1 c7608l1, Continuation continuation) {
        super(3, continuation);
        this.f31847H = z9;
        this.f31848L = c7608l1;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C7605k1 c7605k1 = new C7605k1(this.f31847H, this.f31848L, (Continuation) obj3);
        c7605k1.f31850f = (String) obj;
        c7605k1.f31851s = (byte[]) obj2;
        return c7605k1.invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r8 == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0042, code lost:
    
        if (r8 == r1) goto L19;
     */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C3298b c3298b = this.f31848L.f31863c;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i11 = this.f31849e;
        if (i11 != 0) {
            if (i11 == 1) {
                AbstractC11267qe.m20542b(obj);
                return (String) obj;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11267qe.m20542b(obj);
            return (String) obj;
        }
        AbstractC11267qe.m20542b(obj);
        String str = this.f31850f;
        byte[] bArr = this.f31851s;
        if (this.f31847H) {
            this.f31850f = null;
            this.f31849e = 1;
            obj = c3298b.m10065q(str, bArr, this);
        } else {
            this.f31850f = null;
            this.f31849e = 2;
            obj = c3298b.m10059h(str, bArr, this);
        }
        return enumC9174a;
    }
}
