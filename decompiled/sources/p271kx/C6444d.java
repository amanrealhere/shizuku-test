package p271kx;

import mu.AbstractC7333p;
import p027b4.C0998f;
import p086d7.C3950h;
import p106dy.C4075x;
import p295lx.C6986f;
import p329nx.C7694l;

/* JADX INFO: renamed from: kx.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C6444d extends C6448h implements InterfaceC6453m {

    /* JADX INFO: renamed from: d */
    public volatile C6455o f28225d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C4075x f28226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6444d(C6452l c6452l, C3950h c3950h, C4075x c4075x) {
        super(c6452l, c3950h);
        this.f28226e = c4075x;
        if (c6452l == null) {
            m14328g(0);
            throw null;
        }
        this.f28225d = null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14327a(int i11) {
        String str = i11 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[i11 != 2 ? 2 : 3];
        if (i11 != 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        } else {
            objArr[0] = "value";
        }
        if (i11 != 2) {
            objArr[1] = "recursionDetected";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
        }
        if (i11 == 2) {
            objArr[2] = "doPostCompute";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 2) {
            throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m14328g(int i11) {
        String str = i11 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i11 != 2 ? 3 : 2];
        if (i11 == 1) {
            objArr[0] = "computable";
        } else if (i11 != 2) {
            objArr[0] = "storageManager";
        } else {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        }
        if (i11 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
        } else {
            objArr[1] = "invoke";
        }
        if (i11 != 2) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i11 == 2) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // p271kx.C6448h
    /* JADX INFO: renamed from: d */
    public final void mo14329d(Object obj) {
        this.f28225d = new C6455o(obj);
        try {
            if (obj == null) {
                m14327a(2);
                throw null;
            }
            this.f28226e.invoke(obj);
            this.f28225d = null;
        } catch (Throwable th2) {
            this.f28225d = null;
            throw th2;
        }
    }

    @Override // p271kx.C6448h
    /* JADX INFO: renamed from: e */
    public final C0998f mo14326e(boolean z9) {
        return new C0998f((Object) new C6986f(AbstractC7333p.m15779i(C7694l.f32173d)), false, 7);
    }

    @Override // p271kx.C6448h, kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        Object objInvoke;
        C6455o c6455o = this.f28225d;
        if (c6455o == null || ((Thread) c6455o.f28243c) != Thread.currentThread()) {
            objInvoke = super.invoke();
        } else {
            if (((Thread) c6455o.f28243c) != Thread.currentThread()) {
                throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
            }
            objInvoke = c6455o.f28242b;
        }
        if (objInvoke != null) {
            return objInvoke;
        }
        m14328g(2);
        throw null;
    }
}
