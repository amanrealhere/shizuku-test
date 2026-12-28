package p077ct;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import su.AbstractC9534h;

/* JADX INFO: renamed from: ct.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C3555p extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public SecureRandom f19375H;

    /* JADX INFO: renamed from: L */
    public byte[] f19376L;

    /* JADX INFO: renamed from: M */
    public byte[] f19377M;

    /* JADX INFO: renamed from: Q */
    public List f19378Q;

    /* JADX INFO: renamed from: V1 */
    public int f19379V1;

    /* JADX INFO: renamed from: X */
    public long f19380X;

    /* JADX INFO: renamed from: Y */
    public int f19381Y;

    /* JADX INFO: renamed from: Z */
    public int f19382Z;

    /* JADX INFO: renamed from: e */
    public Channel f19383e;

    /* JADX INFO: renamed from: f */
    public ArrayList f19384f;

    /* JADX INFO: renamed from: s */
    public SecureRandom f19385s;

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C3555p(2, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3555p) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0144 A[Catch: all -> 0x002f, TryCatch #4 {all -> 0x002f, blocks: (B:6:0x001f, B:51:0x0166, B:48:0x0144, B:52:0x0168, B:54:0x0178, B:36:0x00c3, B:38:0x00cd, B:39:0x00d6, B:41:0x00e2, B:43:0x00f3, B:45:0x0107, B:46:0x011f, B:42:0x00f0), top: B:73:0x001f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0165 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x011f -> B:47:0x0142). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0163 -> B:51:0x0166). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p077ct.C3555p.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
