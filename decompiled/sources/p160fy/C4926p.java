package p160fy;

import io.ktor.utils.p222io.InterfaceC5753h0;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import p106dy.C4061j;
import p106dy.InterfaceC4077z;
import p131ey.InterfaceC4387j;
import su.AbstractC9534h;
import ws.C11478h0;

/* JADX INFO: renamed from: fy.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C4926p extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public /* synthetic */ Object f23395H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f23396L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f23397M;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f23398e = 1;

    /* JADX INFO: renamed from: f */
    public int f23399f;

    /* JADX INFO: renamed from: s */
    public int f23400s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4926p(InterfaceC5753h0 interfaceC5753h0, C11478h0 c11478h0, Continuation continuation) {
        super(2, continuation);
        this.f23396L = interfaceC5753h0;
        this.f23397M = c11478h0;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f23398e) {
            case 0:
                return new C4926p((InterfaceC4387j[]) this.f23395H, this.f23400s, (AtomicInteger) this.f23396L, (C4061j) this.f23397M, continuation);
            default:
                C4926p c4926p = new C4926p((InterfaceC5753h0) this.f23396L, (C11478h0) this.f23397M, continuation);
                c4926p.f23395H = obj;
                return c4926p;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f23398e) {
            case 0:
                return ((C4926p) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C4926p) create((InterfaceC4077z) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x0079 A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:33:0x0096 A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:36:0x009e A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2 A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00db A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4 A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }, TRY_LEAVE] */
    /* JADX WARN: Code duplicated, block: B:57:0x00fd A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }, TRY_ENTER] */
    /* JADX WARN: Code duplicated, block: B:58:0x0125 A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0131 A[Catch: all -> 0x0026, s -> 0x0148, Merged into TryCatch #0 {all -> 0x0146, all -> 0x0026, s -> 0x0148, blocks: (B:62:0x013d, B:65:0x0148, B:9:0x0021, B:19:0x0044, B:23:0x0059, B:25:0x005d, B:26:0x0069, B:29:0x0079, B:33:0x0096, B:36:0x009e, B:37:0x00b9, B:38:0x00ba, B:39:0x00c1, B:40:0x00c2, B:44:0x00d1, B:47:0x00db, B:51:0x00ea, B:54:0x00f4, B:57:0x00fd, B:58:0x0125, B:59:0x0130, B:60:0x0131, B:61:0x013c, B:16:0x0037), top: B:92:0x0015 }] */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x013d: CHECK_CAST (r9 I:dy.y) = (dy.y) (r9 I:??[OBJECT, ARRAY]), block:B:62:0x013d */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0148: CHECK_CAST (r9 I:dy.y) = (dy.y) (r9 I:??[OBJECT, ARRAY]), block:B:65:0x0148 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0090 -> B:10:0x0024). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x009c -> B:19:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p160fy.C4926p.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4926p(InterfaceC4387j[] interfaceC4387jArr, int i11, AtomicInteger atomicInteger, C4061j c4061j, Continuation continuation) {
        super(2, continuation);
        this.f23395H = interfaceC4387jArr;
        this.f23400s = i11;
        this.f23396L = atomicInteger;
        this.f23397M = c4061j;
    }
}
