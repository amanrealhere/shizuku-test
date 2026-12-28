package ms;

import io.ktor.utils.p222io.C5797m0;
import io.ktor.utils.p222io.InterfaceC5753h0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ms.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C7304a extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f30869H;

    /* JADX INFO: renamed from: L */
    public byte[] f30870L;

    /* JADX INFO: renamed from: M */
    public long f30871M;

    /* JADX INFO: renamed from: Q */
    public long f30872Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ Long f30873V1;

    /* JADX INFO: renamed from: X */
    public int f30874X;

    /* JADX INFO: renamed from: Y */
    public int f30875Y;

    /* JADX INFO: renamed from: Z */
    public /* synthetic */ Object f30876Z;

    /* JADX INFO: renamed from: e */
    public Object f30877e;

    /* JADX INFO: renamed from: f */
    public InterfaceC5753h0 f30878f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ InterfaceC5753h0 f30879h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ Function3 f30880i2;

    /* JADX INFO: renamed from: s */
    public Function3 f30881s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7304a(Long l11, InterfaceC5753h0 interfaceC5753h0, Function3 function3, Continuation continuation) {
        super(2, continuation);
        this.f30873V1 = l11;
        this.f30879h2 = interfaceC5753h0;
        this.f30880i2 = function3;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C7304a c7304a = new C7304a(this.f30873V1, this.f30879h2, this.f30880i2, continuation);
        c7304a.f30876Z = obj;
        return c7304a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7304a) create((C5797m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e4 A[Catch: all -> 0x00c7, TryCatch #3 {all -> 0x00c7, blocks: (B:42:0x00dc, B:44:0x00e4, B:47:0x00ff, B:59:0x0163, B:63:0x0172, B:33:0x00bb, B:36:0x00c2), top: B:78:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ff A[Catch: all -> 0x00c7, PHI: r2 r4 r5 r6 r8 r10 r11 r12 r14 r15 r16
      0x00ff: PHI (r2v10 byte[]) = (r2v12 byte[]), (r2v20 byte[]) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r4v4 nt.g) = (r4v6 nt.g), (r4v11 nt.g) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r5v3 java.lang.Object) = (r5v4 java.lang.Object), (r5v8 java.lang.Object) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r6v5 long) = (r6v7 long), (r6v11 long) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r8v3 int) = (r8v4 int), (r8v0 int) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r10v6 io.ktor.utils.io.h0) = (r10v17 io.ktor.utils.io.h0), (r10v12 io.ktor.utils.io.h0) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r11v2 kotlin.jvm.functions.Function3) = (r11v3 kotlin.jvm.functions.Function3), (r11v5 kotlin.jvm.functions.Function3) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r12v4 long) = (r12v5 long), (r12v8 long) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r14v2 io.ktor.utils.io.m0) = (r14v3 io.ktor.utils.io.m0), (r14v6 io.ktor.utils.io.m0) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r15v2 java.lang.Object) = (r15v8 java.lang.Object), (r15v9 java.lang.Object) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r16v2 long) = (r16v3 long), (r16v5 long) binds: [B:45:0x00fb, B:29:0x009d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x00c7, blocks: (B:42:0x00dc, B:44:0x00e4, B:47:0x00ff, B:59:0x0163, B:63:0x0172, B:33:0x00bb, B:36:0x00c2), top: B:78:0x00bb }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:55:0x0152  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0152 -> B:18:0x004e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ms.C7304a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
