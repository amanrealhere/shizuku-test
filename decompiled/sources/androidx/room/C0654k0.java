package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11267qe;
import p605z5.C13007j;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.room.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0654k0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public int f3204H;

    /* JADX INFO: renamed from: L */
    public /* synthetic */ Object f3205L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ boolean f3206M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ String[] f3207Q;

    /* JADX INFO: renamed from: e */
    public String[] f3208e;

    /* JADX INFO: renamed from: f */
    public int f3209f;

    /* JADX INFO: renamed from: s */
    public int f3210s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0654k0(boolean z9, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.f3206M = z9;
        this.f3207Q = strArr;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C0654k0 c0654k0 = new C0654k0(this.f3206M, this.f3207Q, continuation);
        c0654k0.f3205L = obj;
        return c0654k0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0654k0) create((C13007j) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x006a  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (kn.AbstractC6381g.m14241a(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (kn.AbstractC6381g.m14241a(r6, r10, r9) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0067, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0065 -> B:20:0x0068). Please report as a decompilation issue!!! */
    @Override // su.AbstractC9527a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C13007j c13007j;
        C13007j c13007j2;
        int length;
        int i11;
        String[] strArr;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = this.f3204H;
        if (i12 != 0) {
            if (i12 == 1) {
                c13007j = (C13007j) this.f3205L;
                AbstractC11267qe.m20542b(obj);
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                length = this.f3210s;
                i11 = this.f3209f;
                strArr = this.f3208e;
                c13007j2 = (C13007j) this.f3205L;
                AbstractC11267qe.m20542b(obj);
            }
            i11++;
            if (i11 < length) {
                return Unit.f28134a;
            }
            String strM155g = AbstractC0073a.m155g('`', "DELETE FROM `", strArr[i11]);
            this.f3205L = c13007j2;
            this.f3208e = strArr;
            this.f3209f = i11;
            this.f3210s = length;
            this.f3204H = 2;
        } else {
            AbstractC11267qe.m20542b(obj);
            c13007j = (C13007j) this.f3205L;
            if (this.f3206M) {
                this.f3205L = c13007j;
                this.f3204H = 1;
            }
        }
        String[] strArr2 = this.f3207Q;
        c13007j2 = c13007j;
        length = strArr2.length;
        i11 = 0;
        strArr = strArr2;
        if (i11 < length) {
            return Unit.f28134a;
        }
        String strM155g2 = AbstractC0073a.m155g('`', "DELETE FROM `", strArr[i11]);
        this.f3205L = c13007j2;
        this.f3208e = strArr;
        this.f3209f = i11;
        this.f3210s = length;
        this.f3204H = 2;
    }
}
