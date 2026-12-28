package p081d2;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import p085d6.C3939e;

/* JADX INFO: renamed from: d2.g1 */
/* JADX INFO: loaded from: classes.dex */
public final class C3748g1 extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f20030b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3939e f20031c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f20032d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3748g1(boolean z9, C3939e c3939e, String str) {
        super(0);
        this.f20030b = z9;
        this.f20031c = c3939e;
        this.f20032d = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (this.f20030b) {
            C3939e c3939e = this.f20031c;
            c3939e.getClass();
            String key = this.f20032d;
            AbstractC6405j.m14278f(key, "key");
            c3939e.f20541a.mo20850f(key);
        }
        return Unit.f28134a;
    }
}
