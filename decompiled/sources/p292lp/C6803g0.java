package p292lp;

import com.google.common.util.concurrent.ListenableFuture;
import com.sec.spac.core.domain.model.tuf.TufMetadataRole;
import g10.C5020e;
import io.ktor.utils.p222io.jvm.javaio.C5778a;
import java.util.concurrent.atomic.AtomicBoolean;
import jo.C6173k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import np.C7608l1;
import p040c0.InterfaceC1289m;
import p134f0.C4462i;
import p20.C8114d;
import p305m7.InterfaceC7225n;
import p356ot.C8021r;
import p363p0.AbstractC8090p;
import p382q0.C8418m2;
import p400qo.C8603c;
import p450t0.C9691x0;
import p517w1.C10918w;
import p557xo.C12050n;
import p605z5.C12998b0;
import p605z5.C13012o;
import su.AbstractC9534h;

/* JADX INFO: renamed from: lp.g0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C6803g0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ Object f29608H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f29609e;

    /* JADX INFO: renamed from: f */
    public int f29610f;

    /* JADX INFO: renamed from: s */
    public Object f29611s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6803g0(Object obj, Object obj2, Continuation continuation, int i11) {
        super(2, continuation);
        this.f29609e = i11;
        this.f29611s = obj;
        this.f29608H = obj2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f29609e) {
            case 0:
                return new C6803g0((C6173k) this.f29611s, (String) this.f29608H, continuation, 0);
            case 1:
                return new C6803g0((ListenableFuture) this.f29611s, (InterfaceC7225n) this.f29608H, continuation, 1);
            case 2:
                C6803g0 c6803g0 = new C6803g0((C7608l1) this.f29608H, continuation, 2);
                c6803g0.f29611s = obj;
                return c6803g0;
            case 3:
                return new C6803g0((C8021r) this.f29608H, continuation, 3);
            case 4:
                C6803g0 c6803g1 = new C6803g0((AbstractC8090p) this.f29608H, continuation, 4);
                c6803g1.f29611s = obj;
                return c6803g1;
            case 5:
                return new C6803g0((C5020e) this.f29611s, (InterfaceC1289m) this.f29608H, continuation, 5);
            case 6:
                return new C6803g0((C4462i) this.f29611s, (C9691x0) this.f29608H, continuation, 6);
            case 7:
                C6803g0 c6803g2 = new C6803g0((C8418m2) this.f29608H, continuation, 7);
                c6803g2.f29611s = obj;
                return c6803g2;
            case 8:
                return new C6803g0((C8603c) this.f29611s, (Throwable) this.f29608H, continuation, 8);
            case 9:
                return new C6803g0((C8114d) this.f29611s, (C12050n) this.f29608H, continuation, 9);
            case 10:
                return new C6803g0((C5778a) this.f29611s, (AtomicBoolean) this.f29608H, continuation, 10);
            case 11:
                return new C6803g0((Function2) this.f29611s, (C12998b0) this.f29608H, continuation, 11);
            case 12:
                return new C6803g0((Function2) this.f29611s, (C6415t) this.f29608H, continuation, 12);
            default:
                return new C6803g0((Function2) this.f29611s, (C13012o) this.f29608H, continuation, 13);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f29609e) {
            case 0:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C6803g0) create((TufMetadataRole) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 4:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 5:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 6:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 7:
                return ((C6803g0) create((C10918w) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 8:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 9:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 10:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 11:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 12:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C6803g0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0274 A[Catch: all -> 0x0253, CancellationException -> 0x0255, q -> 0x0257, n -> 0x0259, PHI: r8
      0x0274: PHI (r8v5 dy.e) = (r8v3 dy.e), (r8v4 dy.e), (r8v7 dy.e) binds: [B:167:0x026a, B:174:0x0295, B:154:0x0251] A[DONT_GENERATE, DONT_INLINE], TryCatch #10 {q -> 0x0257, all -> 0x0253, blocks: (B:153:0x024e, B:168:0x0274, B:171:0x027f, B:173:0x0287, B:164:0x0260, B:167:0x026a), top: B:250:0x0225, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x027e  */
    /* JADX WARN: Code duplicated, block: B:171:0x027f A[Catch: all -> 0x0253, CancellationException -> 0x0255, q -> 0x0257, n -> 0x0259, PHI: r0 r8
      0x027f: PHI (r0v31 java.lang.Object) = (r0v37 java.lang.Object), (r0v40 java.lang.Object) binds: [B:169:0x027c, B:165:0x0263] A[DONT_GENERATE, DONT_INLINE]
      0x027f: PHI (r8v4 dy.e) = (r8v5 dy.e), (r8v6 dy.e) binds: [B:169:0x027c, B:165:0x0263] A[DONT_GENERATE, DONT_INLINE], TryCatch #10 {q -> 0x0257, all -> 0x0253, blocks: (B:153:0x024e, B:168:0x0274, B:171:0x027f, B:173:0x0287, B:164:0x0260, B:167:0x026a), top: B:250:0x0225, outer: #6 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0287 A[Catch: all -> 0x0253, CancellationException -> 0x0255, q -> 0x0257, n -> 0x0259, TRY_LEAVE, TryCatch #10 {q -> 0x0257, all -> 0x0253, blocks: (B:153:0x024e, B:168:0x0274, B:171:0x027f, B:173:0x0287, B:164:0x0260, B:167:0x026a), top: B:250:0x0225, outer: #6 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:174:0x0295 -> B:168:0x0274). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p292lp.C6803g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6803g0(Object obj, Continuation continuation, int i11) {
        super(2, continuation);
        this.f29609e = i11;
        this.f29608H = obj;
    }
}
