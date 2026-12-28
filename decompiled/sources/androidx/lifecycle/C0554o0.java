package androidx.lifecycle;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;
import p040c0.C1280h0;
import p040c0.EnumC1274e0;
import p081d2.C3781o2;
import p106dy.C4061j;
import p131ey.InterfaceC4390k;
import p461tq.C9872y;
import su.AbstractC9534h;

/* JADX INFO: renamed from: androidx.lifecycle.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0554o0 extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f2183H;

    /* JADX INFO: renamed from: L */
    public Object f2184L;

    /* JADX INFO: renamed from: M */
    public Object f2185M;

    /* JADX INFO: renamed from: Q */
    public Object f2186Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Object f2187X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ Object f2188Y;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f2189e = 2;

    /* JADX INFO: renamed from: f */
    public int f2190f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ Object f2191s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0554o0(ContentResolver contentResolver, Uri uri, C3781o2 c3781o2, C4061j c4061j, Context context, Continuation continuation) {
        super(2, continuation);
        this.f2185M = contentResolver;
        this.f2186Q = uri;
        this.f2187X = c3781o2;
        this.f2188Y = c4061j;
        this.f2191s = context;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.jvm.functions.Function1, su.h] */
    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2189e) {
            case 0:
                return new C0554o0((AbstractC0557q) this.f2187X, (EnumC0555p) this.f2188Y, (CoroutineScope) this.f2186Q, (AbstractC9534h) this.f2191s, continuation);
            case 1:
                C0554o0 c0554o0 = new C0554o0((EnumC1274e0) this.f2187X, (C1280h0) this.f2188Y, (Function1) this.f2191s, continuation);
                c0554o0.f2186Q = obj;
                return c0554o0;
            case 2:
                C0554o0 c0554o1 = new C0554o0((ContentResolver) this.f2185M, (Uri) this.f2186Q, (C3781o2) this.f2187X, (C4061j) this.f2188Y, (Context) this.f2191s, continuation);
                c0554o1.f2184L = obj;
                return c0554o1;
            default:
                return new C0554o0((Function1) this.f2187X, (C9872y) this.f2188Y, (CompletableDeferred) this.f2191s, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2189e) {
            case 0:
                return ((C0554o0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C0554o0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C0554o0) create((InterfaceC4390k) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C0554o0) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x02df  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0117  */
    /* JADX WARN: Code duplicated, block: B:67:0x0118  */
    /* JADX WARN: Code duplicated, block: B:70:0x0125 A[Catch: all -> 0x00d9, TRY_LEAVE, TryCatch #5 {all -> 0x00d9, blocks: (B:53:0x00d3, B:64:0x010b, B:68:0x011d, B:70:0x0125, B:60:0x00ec, B:63:0x0102), top: B:178:0x00c5 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x014a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [kotlin.jvm.functions.Function2, su.h] */
    /* JADX WARN: Type inference failed for: r3v9, types: [int, kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v11, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x014a -> B:64:0x010b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 788
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.C0554o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0554o0(AbstractC0557q abstractC0557q, EnumC0555p enumC0555p, CoroutineScope coroutineScope, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f2187X = abstractC0557q;
        this.f2188Y = enumC0555p;
        this.f2186Q = coroutineScope;
        this.f2191s = (AbstractC9534h) function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0554o0(EnumC1274e0 enumC1274e0, C1280h0 c1280h0, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f2187X = enumC1274e0;
        this.f2188Y = c1280h0;
        this.f2191s = (AbstractC9534h) function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0554o0(Function1 function1, C9872y c9872y, CompletableDeferred completableDeferred, Continuation continuation) {
        super(2, continuation);
        this.f2187X = function1;
        this.f2188Y = c9872y;
        this.f2191s = completableDeferred;
    }
}
