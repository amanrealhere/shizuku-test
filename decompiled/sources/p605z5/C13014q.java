package p605z5;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteDriver;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6403h;
import lu.C6866o;
import p021ay.AbstractC0878d0;
import p233j4.C6078q0;
import p292lp.C6803g0;
import p522w9.AbstractC11248pe;

/* JADX INFO: renamed from: z5.q */
/* JADX INFO: loaded from: classes.dex */
public final class C13014q implements InterfaceC12997b {

    /* JADX INFO: renamed from: a */
    public final SQLiteDriver f48115a;

    /* JADX INFO: renamed from: b */
    public final String f48116b;

    /* JADX INFO: renamed from: c */
    public final AbstractC6403h f48117c;

    /* JADX INFO: renamed from: d */
    public final C6866o f48118d = AbstractC11248pe.m20529b(new C6078q0(24, this));

    /* JADX WARN: Multi-variable type inference failed */
    public C13014q(SQLiteDriver sQLiteDriver, String str, Function2 function2) {
        this.f48115a = sQLiteDriver;
        this.f48116b = str;
        this.f48117c = (AbstractC6403h) function2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        C6866o c6866o = this.f48118d;
        if (c6866o.mo429b()) {
            ((SQLiteConnection) c6866o.getValue()).close();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.h] */
    @Override // p605z5.InterfaceC12997b
    /* JADX INFO: renamed from: q */
    public final Object mo22518q(boolean z9, Function2 function2, Continuation continuation) {
        C13013p c13013p = (C13013p) continuation.getContext().mo2090U(C13013p.f48113b);
        Continuation continuation2 = null;
        C13012o c13012o = c13013p != null ? c13013p.f48114a : null;
        if (c13012o != null) {
            return function2.invoke(c13012o, continuation);
        }
        C13012o c13012o2 = new C13012o(this.f48117c, (SQLiteConnection) this.f48118d.getValue());
        return AbstractC0878d0.m2355M(new C13013p(c13012o2), new C6803g0(function2, c13012o2, continuation2, 13), continuation);
    }
}
