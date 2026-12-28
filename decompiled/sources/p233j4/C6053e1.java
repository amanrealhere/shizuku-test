package p233j4;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlin.jvm.internal.AbstractC6405j;
import p405qu.InterfaceC8702f;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.e1 */
/* JADX INFO: loaded from: classes.dex */
public final class C6053e1 implements InterfaceC8702f {

    /* JADX INFO: renamed from: a */
    public static final C6053e1 f27023a = new C6053e1();

    /* JADX WARN: Can't wrap try/catch for region: R(4:31|17|18|33) */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0059, code lost:
    
        r2 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005d, code lost:
    
        if (r2 == null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        r13.f27065e = r12;
        r13.f27066f = r4;
        r13.f27064H = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0072, code lost:
    
        if (p021ay.AbstractC0878d0.m2373o(r4, r13) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0072 -> B:27:0x0075). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13859a(FileOutputStream fileOutputStream, AbstractC9529c abstractC9529c) throws IOException {
        C6068l0 c6068l0;
        long j11;
        C6068l0 c6068l1;
        if (abstractC9529c instanceof C6068l0) {
            c6068l0 = (C6068l0) abstractC9529c;
            int i11 = c6068l0.f27064H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6068l0.f27064H = i11 - Integer.MIN_VALUE;
            } else {
                c6068l0 = new C6068l0(abstractC9529c);
            }
        } else {
            c6068l0 = new C6068l0(abstractC9529c);
        }
        Object obj = c6068l0.f27067s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6068l0.f27064H;
        if (i12 == 0) {
            AbstractC11267qe.m20542b(obj);
            j11 = 10;
            c6068l1 = c6068l0;
        } else {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j11 = c6068l0.f27066f;
            fileOutputStream = c6068l0.f27065e;
            AbstractC11267qe.m20542b(obj);
            c6068l1 = c6068l0;
            j11 *= (long) 2;
        }
        if (j11 <= 60000) {
            FileLock fileLockLock = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
            AbstractC6405j.m14277e(fileLockLock, "lock(...)");
            return fileLockLock;
        }
        FileLock fileLockLock2 = fileOutputStream.getChannel().lock(0L, Long.MAX_VALUE, false);
        AbstractC6405j.m14277e(fileLockLock2, "lock(...)");
        return fileLockLock2;
    }
}
