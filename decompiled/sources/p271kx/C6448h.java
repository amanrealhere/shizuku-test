package p271kx;

import kotlin.jvm.functions.Function0;
import p027b4.C0998f;
import p490ux.AbstractC10488k;
import p490ux.C10487j;

/* JADX INFO: renamed from: kx.h */
/* JADX INFO: loaded from: classes2.dex */
public class C6448h implements Function0 {

    /* JADX INFO: renamed from: a */
    public final C6452l f28230a;

    /* JADX INFO: renamed from: b */
    public final Function0 f28231b;

    /* JADX INFO: renamed from: c */
    public volatile Object f28232c;

    public C6448h(C6452l c6452l, Function0 function0) {
        if (c6452l == null) {
            m14331a(0);
            throw null;
        }
        this.f28232c = EnumC6451k.NOT_COMPUTED;
        this.f28230a = c6452l;
        this.f28231b = function0;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14331a(int i11) {
        String str = (i11 == 2 || i11 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i11 == 2 || i11 == 3) ? 2 : 3];
        if (i11 == 1) {
            objArr[0] = "computable";
        } else if (i11 == 2 || i11 == 3) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[0] = "storageManager";
        }
        if (i11 == 2) {
            objArr[1] = "recursionDetected";
        } else if (i11 != 3) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
        } else {
            objArr[1] = "renderDebugInformation";
        }
        if (i11 != 2 && i11 != 3) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 != 2 && i11 != 3) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: d */
    public void mo14329d(Object obj) {
    }

    /* JADX INFO: renamed from: e */
    public C0998f mo14326e(boolean z9) {
        C0998f c0998fMo14325d = this.f28230a.mo14325d(null, "in a lazy value");
        if (c0998fMo14325d != null) {
            return c0998fMo14325d;
        }
        m14331a(2);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0038 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x003c A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0045 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0048 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x0011, B:9:0x0017, B:14:0x0024, B:16:0x0028, B:18:0x0035, B:19:0x0038, B:21:0x003c, B:23:0x0045, B:24:0x0048, B:28:0x0057, B:30:0x005d, B:32:0x0063, B:33:0x006a, B:34:0x0071, B:35:0x0072, B:36:0x0078, B:25:0x004a), top: B:39:0x0011, inners: #1 }] */
    @Override // kotlin.jvm.functions.Function0
    public Object invoke() throws Throwable {
        C0998f c0998fMo14326e;
        Object obj = this.f28232c;
        if (!(obj instanceof EnumC6451k)) {
            AbstractC10488k.m19789k(obj);
            return obj;
        }
        this.f28230a.f28238a.lock();
        try {
            Object objInvoke = this.f28232c;
            if (objInvoke instanceof EnumC6451k) {
                EnumC6451k enumC6451k = EnumC6451k.COMPUTING;
                if (objInvoke == enumC6451k) {
                    this.f28232c = EnumC6451k.RECURSION_WAS_DETECTED;
                    C0998f c0998fMo14326e2 = mo14326e(true);
                    if (!c0998fMo14326e2.f4148b) {
                        objInvoke = c0998fMo14326e2.f4149c;
                    } else if (objInvoke == EnumC6451k.RECURSION_WAS_DETECTED) {
                        c0998fMo14326e = mo14326e(false);
                        if (c0998fMo14326e.f4148b) {
                            this.f28232c = enumC6451k;
                            try {
                                objInvoke = this.f28231b.invoke();
                                mo14329d(objInvoke);
                                this.f28232c = objInvoke;
                            } catch (Throwable th2) {
                                if (AbstractC10488k.m19788i(th2)) {
                                    this.f28232c = EnumC6451k.NOT_COMPUTED;
                                    throw th2;
                                }
                                if (this.f28232c == EnumC6451k.COMPUTING) {
                                    this.f28232c = new C10487j(th2);
                                }
                                this.f28230a.f28239b.getClass();
                                throw th2;
                            }
                        } else {
                            objInvoke = c0998fMo14326e.f4149c;
                        }
                    } else {
                        this.f28232c = enumC6451k;
                        objInvoke = this.f28231b.invoke();
                        mo14329d(objInvoke);
                        this.f28232c = objInvoke;
                    }
                } else if (objInvoke == EnumC6451k.RECURSION_WAS_DETECTED) {
                    c0998fMo14326e = mo14326e(false);
                    if (c0998fMo14326e.f4148b) {
                        objInvoke = c0998fMo14326e.f4149c;
                    } else {
                        this.f28232c = enumC6451k;
                        objInvoke = this.f28231b.invoke();
                        mo14329d(objInvoke);
                        this.f28232c = objInvoke;
                    }
                } else {
                    this.f28232c = enumC6451k;
                    objInvoke = this.f28231b.invoke();
                    mo14329d(objInvoke);
                    this.f28232c = objInvoke;
                }
            } else {
                AbstractC10488k.m19789k(objInvoke);
            }
            this.f28230a.f28238a.unlock();
            return objInvoke;
        } catch (Throwable th3) {
            this.f28230a.f28238a.unlock();
            throw th3;
        }
    }
}
