package p213i7;

import androidx.work.impl.WorkDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import p008a7.AbstractC0141l;
import p008a7.C0120a0;

/* JADX INFO: renamed from: i7.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5647a implements Function0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25737a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f25738b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C0120a0 f25739c;

    public /* synthetic */ C5647a(C0120a0 c0120a0, String str) {
        this.f25739c = c0120a0;
        this.f25738b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f25737a) {
            case 0:
                C0120a0 c0120a0 = this.f25739c;
                WorkDatabase workDatabase = c0120a0.f315c;
                AbstractC6405j.m14277e(workDatabase, "getWorkDatabase(...)");
                workDatabase.runInTransaction(new RunnableC5648b(workDatabase, this.f25738b, c0120a0, 1));
                AbstractC0141l.m372b(c0120a0.f314b, c0120a0.f315c, c0120a0.f317e);
                break;
            default:
                String name = this.f25738b;
                AbstractC6405j.m14278f(name, "name");
                C0120a0 c0120a1 = this.f25739c;
                WorkDatabase workDatabase2 = c0120a1.f315c;
                AbstractC6405j.m14277e(workDatabase2, "getWorkDatabase(...)");
                workDatabase2.runInTransaction(new RunnableC5648b(workDatabase2, name, c0120a1, 0));
                AbstractC0141l.m372b(c0120a1.f314b, workDatabase2, c0120a1.f317e);
                break;
        }
        return Unit.f28134a;
    }

    public /* synthetic */ C5647a(String str, C0120a0 c0120a0) {
        this.f25738b = str;
        this.f25739c = c0120a0;
    }
}
