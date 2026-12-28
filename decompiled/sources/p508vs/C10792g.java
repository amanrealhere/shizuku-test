package p508vs;

import io.ktor.network.util.C5736c;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5797m0;
import io.ktor.utils.p222io.InterfaceC5809s0;
import java.io.Closeable;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6413r;
import su.AbstractC9534h;
import us.C10404d;
import us.InterfaceC10416p;

/* JADX INFO: renamed from: vs.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C10792g extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f43066H;

    /* JADX INFO: renamed from: L */
    public Closeable f43067L;

    /* JADX INFO: renamed from: M */
    public Closeable f43068M;

    /* JADX INFO: renamed from: Q */
    public C10404d f43069Q;

    /* JADX INFO: renamed from: V1 */
    public final /* synthetic */ C5797m0 f43070V1;

    /* JADX INFO: renamed from: X */
    public int f43071X;

    /* JADX INFO: renamed from: Y */
    public /* synthetic */ Object f43072Y;

    /* JADX INFO: renamed from: Z */
    public final /* synthetic */ C10803r f43073Z;

    /* JADX INFO: renamed from: e */
    public C5736c f43074e;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f43075f;

    /* JADX INFO: renamed from: h2 */
    public final /* synthetic */ C5743c0 f43076h2;

    /* JADX INFO: renamed from: i2 */
    public final /* synthetic */ WritableByteChannel f43077i2;

    /* JADX INFO: renamed from: j2 */
    public final /* synthetic */ InterfaceC10416p f43078j2;

    /* JADX INFO: renamed from: k2 */
    public final /* synthetic */ C10404d f43079k2;

    /* JADX INFO: renamed from: s */
    public C6413r f43080s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10792g(C10803r c10803r, C5797m0 c5797m0, C5743c0 c5743c0, WritableByteChannel writableByteChannel, InterfaceC10416p interfaceC10416p, C10404d c10404d, Continuation continuation) {
        super(2, continuation);
        this.f43073Z = c10803r;
        this.f43070V1 = c5797m0;
        this.f43076h2 = c5743c0;
        this.f43077i2 = writableByteChannel;
        this.f43078j2 = interfaceC10416p;
        this.f43079k2 = c10404d;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        C10792g c10792g = new C10792g(this.f43073Z, this.f43070V1, this.f43076h2, this.f43077i2, this.f43078j2, this.f43079k2, continuation);
        c10792g.f43072Y = obj;
        return c10792g;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10792g) create((InterfaceC5809s0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:53:0x010b  */
    /* JADX WARN: Code duplicated, block: B:55:0x010f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x008c -> B:39:0x00be). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ae -> B:24:0x0088). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x010d -> B:44:0x00db). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0124 -> B:64:0x0148). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:62:0x0146 -> B:63:0x0147). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p508vs.C10792g.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
