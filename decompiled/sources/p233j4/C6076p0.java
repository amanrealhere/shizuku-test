package p233j4;

import android.os.ParcelFileDescriptor;
import io.ktor.client.engine.cio.C5732t;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.sync.Mutex;
import lu.C6866o;
import my.C7414b;
import p008a7.C0154r0;
import p021ay.AbstractC0878d0;
import p106dy.EnumC4052c;
import p131ey.C4372e;
import p131ey.InterfaceC4387j;
import p405qu.C8703g;
import p522w9.AbstractC11248pe;
import p522w9.AbstractC11267qe;
import p566xx.AbstractC12172v;
import p578y9.AbstractC12417gd;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: renamed from: j4.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6076p0 implements InterfaceC6062i0 {

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f27096a;

    /* JADX INFO: renamed from: b */
    public final File f27097b;

    /* JADX INFO: renamed from: c */
    public final C4372e f27098c;

    /* JADX INFO: renamed from: d */
    public final String f27099d;

    /* JADX INFO: renamed from: e */
    public final String f27100e;

    /* JADX INFO: renamed from: f */
    public final String f27101f;

    /* JADX INFO: renamed from: g */
    public final C7414b f27102g;

    /* JADX INFO: renamed from: h */
    public final C6866o f27103h;

    /* JADX INFO: renamed from: i */
    public final C6866o f27104i;

    public C6076p0(CoroutineContext context, File file) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(file, "file");
        this.f27096a = context;
        this.f27097b = file;
        Object obj = FileObserverC6080r0.f27115b;
        this.f27098c = new C4372e(new C0154r0(file, (Continuation) null, 28), C8703g.f36530a, -2, EnumC4052c.SUSPEND);
        this.f27099d = ".lock";
        this.f27100e = ".version";
        this.f27101f = "fcntl failed: EAGAIN";
        this.f27102g = new C7414b();
        final int i11 = 0;
        this.f27103h = AbstractC11248pe.m20529b(new Function0(this) { // from class: j4.k0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6076p0 f27054b;

            {
                this.f27054b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                ParcelFileDescriptor parcelFileDescriptorOpen;
                switch (i11) {
                    case 0:
                        C6076p0 c6076p0 = this.f27054b;
                        File file2 = new File(c6076p0.f27097b.getAbsolutePath() + c6076p0.f27099d);
                        C6076p0.m13863f(file2);
                        return file2;
                    default:
                        InterfaceC6094y0.f27172a.getClass();
                        C6076p0 c6076p1 = this.f27054b;
                        File file3 = new File(c6076p1.f27097b.getAbsolutePath() + c6076p1.f27100e);
                        C6076p0.m13863f(file3);
                        try {
                            parcelFileDescriptorOpen = ParcelFileDescriptor.open(file3, 939524096);
                            try {
                                AbstractC6405j.m14275c(parcelFileDescriptorOpen);
                                C6092x0 c6092x0M13864a = C6090w0.m13864a(parcelFileDescriptorOpen);
                                parcelFileDescriptorOpen.close();
                                return c6092x0M13864a;
                            } catch (Throwable th2) {
                                th = th2;
                                if (parcelFileDescriptorOpen != null) {
                                    parcelFileDescriptorOpen.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            parcelFileDescriptorOpen = null;
                        }
                        break;
                }
            }
        });
        final int i12 = 1;
        this.f27104i = AbstractC11248pe.m20529b(new Function0(this) { // from class: j4.k0

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ C6076p0 f27054b;

            {
                this.f27054b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                ParcelFileDescriptor parcelFileDescriptorOpen;
                switch (i12) {
                    case 0:
                        C6076p0 c6076p0 = this.f27054b;
                        File file2 = new File(c6076p0.f27097b.getAbsolutePath() + c6076p0.f27099d);
                        C6076p0.m13863f(file2);
                        return file2;
                    default:
                        InterfaceC6094y0.f27172a.getClass();
                        C6076p0 c6076p1 = this.f27054b;
                        File file3 = new File(c6076p1.f27097b.getAbsolutePath() + c6076p1.f27100e);
                        C6076p0.m13863f(file3);
                        try {
                            parcelFileDescriptorOpen = ParcelFileDescriptor.open(file3, 939524096);
                            try {
                                AbstractC6405j.m14275c(parcelFileDescriptorOpen);
                                C6092x0 c6092x0M13864a = C6090w0.m13864a(parcelFileDescriptorOpen);
                                parcelFileDescriptorOpen.close();
                                return c6092x0M13864a;
                            } catch (Throwable th2) {
                                th = th2;
                                if (parcelFileDescriptorOpen != null) {
                                    parcelFileDescriptorOpen.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            parcelFileDescriptorOpen = null;
                        }
                        break;
                }
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static void m13863f(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                throw new IOException("Unable to create parent directories of " + file);
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: a */
    public final Object mo13851a(C5732t c5732t) {
        C6866o c6866o = this.f27104i;
        if (c6866o.mo429b()) {
            C6092x0 c6092x0 = (C6092x0) ((InterfaceC6094y0) c6866o.getValue());
            return new Integer(c6092x0.f27158b.nativeIncrementAndGetCounterValue(c6092x0.f27159c));
        }
        return AbstractC0878d0.m2355M(this.f27096a, new C6070m0(this, null, 1), c5732t);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00de A[Catch: all -> 0x00e2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00e2, blocks: (B:61:0x00de, B:75:0x00f9, B:76:0x00fc), top: B:88:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f9 A[Catch: all -> 0x00e2, TRY_ENTER, TryCatch #1 {all -> 0x00e2, blocks: (B:61:0x00de, B:75:0x00f9, B:76:0x00fc), top: B:88:0x0027 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v13, types: [my.b] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [j4.o0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.io.Closeable, java.lang.Object, ru.a] */
    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: b */
    public final Object mo13852b(Function2 function2, AbstractC9529c abstractC9529c) throws Throwable {
        ?? c6074o0;
        ?? r1;
        ?? r5;
        String message;
        FileLock fileLockTryLock;
        FileLock fileLock;
        FileInputStream fileInputStream;
        ?? r11;
        ?? r12;
        if (abstractC9529c instanceof C6074o0) {
            C6074o0 c6074o1 = (C6074o0) abstractC9529c;
            int i11 = c6074o1.f27088Q;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6074o1.f27088Q = i11 - Integer.MIN_VALUE;
                c6074o0 = c6074o1;
            } else {
                c6074o0 = new C6074o0(this, abstractC9529c);
            }
        } else {
            c6074o0 = new C6074o0(this, abstractC9529c);
        }
        Object objInvoke = c6074o0.f27086L;
        ?? r13 = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6074o0.f27088Q;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objInvoke);
                C7414b c7414b = this.f27102g;
                boolean zM15945f = c7414b.m15945f();
                try {
                    if (zM15945f) {
                        FileInputStream fileInputStream2 = new FileInputStream((File) this.f27103h.getValue());
                        try {
                            try {
                                fileLockTryLock = fileInputStream2.getChannel().tryLock(0L, Long.MAX_VALUE, true);
                            } catch (Throwable th2) {
                                th = th2;
                                fileLock = null;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th;
                            }
                        } catch (IOException e2) {
                            String message2 = e2.getMessage();
                            if ((message2 == null || !AbstractC12172v.m21694o(message2, this.f27101f, false)) && ((message = e2.getMessage()) == null || !AbstractC12172v.m21694o(message, "Resource deadlock would occur", false))) {
                                throw e2;
                            }
                            fileLockTryLock = null;
                        }
                        try {
                            Boolean boolValueOf = Boolean.valueOf(fileLockTryLock != null);
                            c6074o0.f27089e = c7414b;
                            c6074o0.f27090f = fileInputStream2;
                            c6074o0.f27091s = fileLockTryLock;
                            c6074o0.f27085H = zM15945f;
                            c6074o0.f27088Q = 2;
                            objInvoke = function2.invoke(boolValueOf, c6074o0);
                            if (objInvoke != r13) {
                                fileLock = fileLockTryLock;
                                c6074o0 = c7414b;
                                r1 = zM15945f;
                                fileInputStream = fileInputStream2;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                AbstractC12417gd.m21935a(fileInputStream, null);
                                if (r1 != 0) {
                                    c6074o0.mo14315d(null);
                                }
                                return objInvoke;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileLock = fileLockTryLock;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th;
                        }
                    } else {
                        Boolean bool = Boolean.FALSE;
                        c6074o0.f27089e = c7414b;
                        c6074o0.f27085H = zM15945f;
                        c6074o0.f27088Q = 1;
                        objInvoke = function2.invoke(bool, c6074o0);
                        if (objInvoke != r13) {
                            r11 = c7414b;
                            r12 = zM15945f;
                            if (r12 != 0) {
                                r11.mo14315d(null);
                            }
                            return objInvoke;
                        }
                    }
                    return r13;
                } catch (Throwable th4) {
                    th = th4;
                    r5 = c7414b;
                    r1 = zM15945f;
                }
            } else if (i12 == 1) {
                r1 = c6074o0.f27085H;
                r5 = c6074o0.f27089e;
                try {
                    AbstractC11267qe.m20542b(objInvoke);
                    r12 = r1;
                    r11 = r5;
                    if (r12 != 0) {
                        r11.mo14315d(null);
                    }
                    return objInvoke;
                } catch (Throwable th5) {
                    th = th5;
                }
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z9 = c6074o0.f27085H;
                fileLock = c6074o0.f27091s;
                fileInputStream = c6074o0.f27090f;
                C7414b c7414b2 = c6074o0.f27089e;
                try {
                    AbstractC11267qe.m20542b(objInvoke);
                    r1 = z9;
                    c6074o0 = c7414b2;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    try {
                        AbstractC12417gd.m21935a(fileInputStream, null);
                        if (r1 != 0) {
                            c6074o0.mo14315d(null);
                        }
                        return objInvoke;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th;
                }
            }
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                try {
                    AbstractC12417gd.m21935a(r13, th8);
                    throw th9;
                } catch (Throwable th10) {
                    th = th10;
                    r1 = this;
                }
            }
        }
        r5 = c6074o0;
        if (r1 != 0) {
            r5.mo14315d(null);
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5 A[Catch: all -> 0x00b9, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00b9, blocks: (B:41:0x00b5, B:55:0x00d3, B:56:0x00d6), top: B:72:0x0022, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d3 A[Catch: all -> 0x00b9, TRY_ENTER, TryCatch #4 {all -> 0x00b9, blocks: (B:41:0x00b5, B:55:0x00d3, B:56:0x00d6), top: B:72:0x0022, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v20, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.io.Closeable, java.lang.Object, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: c */
    public final Object mo13853c(Function1 function1, AbstractC9529c abstractC9529c) throws Throwable {
        C6072n0 c6072n0;
        ?? r11;
        FileOutputStream fileOutputStream;
        Throwable th2;
        ?? r12;
        ?? r13;
        ?? r5;
        Closeable closeable;
        FileLock fileLock;
        FileLock fileLock2;
        Object objInvoke;
        ?? r1;
        ?? r14;
        if (abstractC9529c instanceof C6072n0) {
            c6072n0 = (C6072n0) abstractC9529c;
            int i11 = c6072n0.f27078M;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c6072n0.f27078M = i11 - Integer.MIN_VALUE;
            } else {
                c6072n0 = new C6072n0(this, abstractC9529c);
            }
        } else {
            c6072n0 = new C6072n0(this, abstractC9529c);
        }
        ?? r15 = c6072n0.f27076H;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c6072n0.f27078M;
        try {
            try {
                try {
                    if (i12 == 0) {
                        AbstractC11267qe.m20542b(r15);
                        c6072n0.f27079e = function1;
                        C7414b c7414b = this.f27102g;
                        c6072n0.f27080f = c7414b;
                        c6072n0.f27078M = 1;
                        Object objMo14314a = c7414b.mo14314a(c6072n0);
                        r11 = function1;
                        r15 = c7414b;
                        if (objMo14314a != enumC9174a) {
                        }
                        return enumC9174a;
                    }
                    if (i12 != 1) {
                        if (i12 != 2) {
                            if (i12 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            fileLock = (FileLock) c6072n0.f27081s;
                            closeable = (Closeable) c6072n0.f27080f;
                            Mutex mutex = (Mutex) c6072n0.f27079e;
                            try {
                                AbstractC11267qe.m20542b(r15);
                                r1 = mutex;
                                r14 = r15;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                try {
                                    AbstractC12417gd.m21935a(closeable, null);
                                    r1.mo14315d(null);
                                    return r14;
                                } catch (Throwable th3) {
                                    th = th3;
                                    r15 = r1;
                                    r15.mo14315d(null);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th2;
                            }
                        }
                        closeable = (Closeable) c6072n0.f27081s;
                        r13 = (Mutex) c6072n0.f27080f;
                        Function1 function2 = (Function1) c6072n0.f27079e;
                        try {
                            AbstractC11267qe.m20542b(r15);
                            r5 = function2;
                            r13 = r13;
                            r12 = r15;
                            fileLock2 = (FileLock) r12;
                            try {
                                c6072n0.f27079e = r13;
                                c6072n0.f27080f = closeable;
                                c6072n0.f27081s = fileLock2;
                                c6072n0.f27078M = 3;
                                objInvoke = r5.invoke(c6072n0);
                                if (objInvoke != enumC9174a) {
                                    r1 = r13;
                                    fileLock = fileLock2;
                                    r14 = objInvoke;
                                    if (fileLock != null) {
                                        fileLock.release();
                                    }
                                    AbstractC12417gd.m21935a(closeable, null);
                                    r1.mo14315d(null);
                                    return r14;
                                }
                                return enumC9174a;
                            } catch (Throwable th5) {
                                fileLock = fileLock2;
                                th2 = th5;
                                if (fileLock != null) {
                                    fileLock.release();
                                }
                                throw th2;
                            }
                        } catch (Throwable th6) {
                            th2 = th6;
                            fileLock = null;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            throw th2;
                        }
                    }
                    Mutex mutex2 = (Mutex) c6072n0.f27080f;
                    Function1 function3 = (Function1) c6072n0.f27079e;
                    AbstractC11267qe.m20542b(r15);
                    r15 = mutex2;
                    r11 = function3;
                    c6072n0.f27079e = r11;
                    c6072n0.f27080f = r15;
                    c6072n0.f27081s = fileOutputStream;
                    c6072n0.f27078M = 2;
                    Object objM13859a = C6053e1.m13859a(fileOutputStream, c6072n0);
                    if (objM13859a != enumC9174a) {
                        ?? r16 = r15;
                        r12 = objM13859a;
                        r13 = r16;
                        r5 = r11;
                        closeable = fileOutputStream;
                        fileLock2 = (FileLock) r12;
                        c6072n0.f27079e = r13;
                        c6072n0.f27080f = closeable;
                        c6072n0.f27081s = fileLock2;
                        c6072n0.f27078M = 3;
                        objInvoke = r5.invoke(c6072n0);
                        if (objInvoke != enumC9174a) {
                            r1 = r13;
                            fileLock = fileLock2;
                            r14 = objInvoke;
                            if (fileLock != null) {
                                fileLock.release();
                            }
                            AbstractC12417gd.m21935a(closeable, null);
                            r1.mo14315d(null);
                            return r14;
                        }
                    }
                    return enumC9174a;
                } catch (Throwable th7) {
                    th2 = th7;
                    fileLock = null;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    throw th2;
                }
                fileOutputStream = new FileOutputStream((File) this.f27103h.getValue());
            } catch (Throwable th8) {
                th = th8;
                r15.mo14315d(null);
                throw th;
            }
        } catch (Throwable th9) {
            r15 = c6072n0;
            try {
                throw th9;
            } catch (Throwable th10) {
                AbstractC12417gd.m21935a(function1, th9);
                throw th10;
            }
        }
    }

    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: d */
    public final Object mo13854d(AbstractC9529c abstractC9529c) {
        C6866o c6866o = this.f27104i;
        if (c6866o.mo429b()) {
            C6092x0 c6092x0 = (C6092x0) ((InterfaceC6094y0) c6866o.getValue());
            return new Integer(c6092x0.f27158b.nativeGetCounterValue(c6092x0.f27159c));
        }
        return AbstractC0878d0.m2355M(this.f27096a, new C6070m0(this, null, 0), abstractC9529c);
    }

    @Override // p233j4.InterfaceC6062i0
    /* JADX INFO: renamed from: e */
    public final InterfaceC4387j mo13855e() {
        return this.f27098c;
    }
}
