package p508vs;

import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5797m0;
import java.io.Closeable;
import java.nio.channels.ReadableByteChannel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import su.AbstractC9534h;
import us.C10404d;
import us.InterfaceC10416p;

/* JADX INFO: renamed from: vs.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C10790e extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Closeable f43051H;

    /* JADX INFO: renamed from: L */
    public C10404d f43052L;

    /* JADX INFO: renamed from: M */
    public int f43053M;

    /* JADX INFO: renamed from: Q */
    public /* synthetic */ Object f43054Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ ReadableByteChannel f43055V1;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ InterfaceC10416p f43056X;

    /* JADX INFO: renamed from: Y */
    public final /* synthetic */ C10803r f43057Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ C5743c0 f43058Z;

    /* JADX INFO: renamed from: e */
    public Object f43059e;

    /* JADX INFO: renamed from: f */
    public Object f43060f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ C10404d f43061h2;

    /* JADX INFO: renamed from: s */
    public Closeable f43062s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10790e(InterfaceC10416p interfaceC10416p, C10803r c10803r, C5743c0 c5743c0, ReadableByteChannel readableByteChannel, C10404d c10404d, Continuation continuation) {
        super(2, continuation);
        this.f43056X = interfaceC10416p;
        this.f43057Y = c10803r;
        this.f43058Z = c5743c0;
        this.f43055V1 = readableByteChannel;
        this.f43061h2 = c10404d;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C10790e c10790e = new C10790e(this.f43056X, this.f43057Y, this.f43058Z, this.f43055V1, this.f43061h2, continuation);
        c10790e.f43054Q = obj;
        return c10790e;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10790e) create((C5797m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x015d  */
    /* JADX WARN: Code duplicated, block: B:55:0x015e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0161  */
    /* JADX WARN: Code duplicated, block: B:58:0x0163  */
    /* JADX WARN: Code duplicated, block: B:61:0x017a  */
    /* JADX WARN: Code duplicated, block: B:62:0x017c  */
    /* JADX WARN: Code duplicated, block: B:65:0x018b  */
    /* JADX WARN: Code duplicated, block: B:66:0x018e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x018b -> B:39:0x0108). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x018e -> B:52:0x0140). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01ba -> B:95:0x021b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01c3 -> B:95:0x021b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x020c -> B:9:0x003b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p508vs.C10790e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
