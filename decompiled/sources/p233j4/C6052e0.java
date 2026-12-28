package p233j4;

import ar.C0757a;
import io.ktor.client.engine.cio.C5732t;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.sync.Mutex;
import my.C7414b;
import p522w9.AbstractC11229oe;
import p522w9.AbstractC11267qe;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.e0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6052e0 implements InterfaceC6039a {

    /* JADX INFO: renamed from: a */
    public final File f27017a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC6088v0 f27018b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC6062i0 f27019c;

    /* JADX INFO: renamed from: d */
    public final C0757a f27020d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f27021e;

    /* JADX INFO: renamed from: f */
    public final C7414b f27022f;

    public C6052e0(File file, InterfaceC6088v0 serializer, InterfaceC6062i0 coordinator, C0757a c0757a) {
        AbstractC6405j.m14278f(serializer, "serializer");
        AbstractC6405j.m14278f(coordinator, "coordinator");
        this.f27017a = file;
        this.f27018b = serializer;
        this.f27019c = coordinator;
        this.f27020d = c0757a;
        this.f27021e = new AtomicBoolean(false);
        this.f27022f = new C7414b();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073 A[Catch: all -> 0x0074, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0074, blocks: (B:33:0x0073, B:42:0x0084, B:41:0x0081, B:38:0x007c), top: B:51:0x0022, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [j4.e0] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [j4.n] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v6, types: [boolean] */
    /* JADX INFO: renamed from: a */
    public final Object m13857a(C6071n c6071n, AbstractC9529c abstractC9529c) throws Throwable {
        C6046c0 c6046c0;
        ?? M15945f;
        Throwable th2;
        C6040a0 c6040a0;
        ?? r11;
        if (abstractC9529c instanceof C6046c0) {
            c6046c0 = (C6046c0) abstractC9529c;
            int i11 = c6046c0.f26999L;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6046c0.f26999L = i11 - Integer.MIN_VALUE;
            } else {
                c6046c0 = new C6046c0(this, abstractC9529c);
            }
        } else {
            c6046c0 = new C6046c0(this, abstractC9529c);
        }
        Object obj = c6046c0.f27002s;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6046c0.f26999L;
        C7414b c7414b = this.f27022f;
        try {
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c6046c0.f27000e;
                c6040a0 = c6046c0.f27001f;
                try {
                    AbstractC11267qe.m20542b(obj);
                    r11 = this;
                    try {
                        c6040a0.close();
                        th = null;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    if (th == null) {
                        throw th;
                    }
                    if (r11 != 0) {
                        c7414b.mo14315d(null);
                    }
                    return obj;
                } catch (Throwable th4) {
                    th2 = th4;
                    try {
                        c6040a0.close();
                    } catch (Throwable th5) {
                        AbstractC11229oe.m20518a(th2, th5);
                    }
                    throw th2;
                }
            }
            AbstractC11267qe.m20542b(obj);
            if (this.f27021e.get()) {
                throw new IllegalStateException("StorageConnection has already been disposed.");
            }
            M15945f = c7414b.m15945f();
            try {
                C6040a0 c6040a1 = new C6040a0(this.f27017a, this.f27018b);
                try {
                    Boolean boolValueOf = Boolean.valueOf((boolean) M15945f);
                    c6046c0.f27001f = c6040a1;
                    c6046c0.f27000e = M15945f;
                    c6046c0.f26999L = 1;
                    Object objInvoke = c6071n.invoke(c6040a1, boolValueOf, c6046c0);
                    if (objInvoke == enumC9174a) {
                        return enumC9174a;
                    }
                    obj = objInvoke;
                    r11 = M15945f == true ? 1 : 0;
                    c6040a0 = c6040a1;
                    c6040a0.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (r11 != 0) {
                        c7414b.mo14315d(null);
                    }
                    return obj;
                } catch (Throwable th6) {
                    th2 = th6;
                    this = M15945f == true ? 1 : 0;
                    c6040a0 = c6040a1;
                    c6040a0.close();
                    throw th2;
                }
            } catch (Throwable th7) {
                th = th7;
                if (M15945f != 0) {
                    c7414b.mo14315d(null);
                }
                throw th;
            }
        } catch (Throwable th8) {
            th = th8;
            M15945f = this;
            if (M15945f != 0) {
                c7414b.mo14315d(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d5 A[Catch: all -> 0x0112, IOException -> 0x0114, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0112, blocks: (B:42:0x00d5, B:44:0x00db, B:50:0x00f3, B:51:0x0111, B:58:0x011e, B:65:0x012c, B:64:0x0129), top: B:77:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f3 A[Catch: all -> 0x0112, IOException -> 0x0114, TRY_ENTER, TryCatch #0 {all -> 0x0112, blocks: (B:42:0x00d5, B:44:0x00db, B:50:0x00f3, B:51:0x0111, B:58:0x011e, B:65:0x012c, B:64:0x0129), top: B:77:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011e A[Catch: all -> 0x0112, IOException -> 0x0114, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0112, blocks: (B:42:0x00d5, B:44:0x00db, B:50:0x00f3, B:51:0x0111, B:58:0x011e, B:65:0x012c, B:64:0x0129), top: B:77:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:84:0x00db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x00f3, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.File, java.lang.Object] */
    /* JADX INFO: renamed from: b */
    public final Object m13858b(C5732t c5732t, AbstractC9529c abstractC9529c) throws Throwable {
        C6049d0 c6049d0;
        ?? file;
        ?? r12;
        Function2 function2;
        C6058g0 c6058g0;
        Throwable th2;
        C6058g0 c6058g1;
        ?? r1;
        ?? r11;
        if (abstractC9529c instanceof C6049d0) {
            c6049d0 = (C6049d0) abstractC9529c;
            int i11 = c6049d0.f27008M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6049d0.f27008M = i11 - Integer.MIN_VALUE;
            } else {
                c6049d0 = new C6049d0(this, abstractC9529c);
            }
        } else {
            c6049d0 = new C6049d0(this, abstractC9529c);
        }
        Object obj = c6049d0.f27006H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6049d0.f27008M;
        boolean z9 = true;
        File file2 = this.f27017a;
        try {
            try {
                try {
                    try {
                        try {
                            if (i12 == 0) {
                                AbstractC11267qe.m20542b(obj);
                                if (this.f27021e.get()) {
                                    throw new IllegalStateException("StorageConnection has already been disposed.");
                                }
                                File parentFile = file2.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        throw new IOException("Unable to create parent directories of " + file2);
                                    }
                                }
                                c6049d0.f27009e = c5732t;
                                C7414b c7414b = this.f27022f;
                                c6049d0.f27010f = c7414b;
                                c6049d0.f27008M = 1;
                                Object objMo14314a = c7414b.mo14314a(c6049d0);
                                function2 = c5732t;
                                r12 = c7414b;
                                if (objMo14314a != enumC9174a) {
                                }
                                return enumC9174a;
                            }
                            if (i12 != 1) {
                                if (i12 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c6058g1 = c6049d0.f27011s;
                                File file3 = (File) c6049d0.f27010f;
                                Mutex mutex = (Mutex) c6049d0.f27009e;
                                try {
                                    AbstractC11267qe.m20542b(obj);
                                    r1 = mutex;
                                    r11 = file3;
                                    try {
                                        c6058g1.close();
                                        th = null;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r11.exists()) {
                                        try {
                                            Files.move(r11.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                        } catch (IOException unused) {
                                            z9 = false;
                                        }
                                        if (!z9) {
                                            throw new IOException("Unable to rename " + r11 + " to " + file2 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    r1.mo14315d(null);
                                    return Unit.f28134a;
                                } catch (Throwable th4) {
                                    th2 = th4;
                                    try {
                                        c6058g1.close();
                                    } catch (Throwable th5) {
                                        AbstractC11229oe.m20518a(th2, th5);
                                    }
                                    throw th2;
                                }
                            }
                            Mutex mutex2 = (Mutex) c6049d0.f27010f;
                            Function2 function3 = (Function2) c6049d0.f27009e;
                            AbstractC11267qe.m20542b(obj);
                            r12 = mutex2;
                            function2 = function3;
                            c6049d0.f27009e = r12;
                            c6049d0.f27010f = file;
                            c6049d0.f27011s = c6058g0;
                            c6049d0.f27008M = 2;
                            if (function2.invoke(c6058g0, c6049d0) != enumC9174a) {
                                r1 = r12;
                                r11 = file;
                                c6058g1 = c6058g0;
                                c6058g1.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r11.exists()) {
                                    Files.move(r11.toPath(), file2.toPath(), StandardCopyOption.REPLACE_EXISTING);
                                    if (!z9) {
                                        throw new IOException("Unable to rename " + r11 + " to " + file2 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                }
                                r1.mo14315d(null);
                                return Unit.f28134a;
                            }
                            return enumC9174a;
                        } catch (Throwable th6) {
                            th2 = th6;
                            c6058g1 = c6058g0;
                            c6058g1.close();
                            throw th2;
                        }
                        InterfaceC6088v0 serializer = this.f27018b;
                        AbstractC6405j.m14278f(serializer, "serializer");
                        c6058g0 = new C6058g0(file, serializer);
                    } catch (IOException e2) {
                        e = e2;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(file2.getAbsolutePath() + ".tmp");
                } catch (Throwable th7) {
                    th = th7;
                    r12.mo14315d(null);
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                r12 = c6049d0;
                r12.mo14315d(null);
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            file = c5732t;
            r12 = c6049d0;
        }
    }

    @Override // p233j4.InterfaceC6039a
    public final void close() {
        this.f27021e.set(true);
        this.f27020d.invoke();
    }
}
