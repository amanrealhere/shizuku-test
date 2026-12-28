package com.sec.spac.internal.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.samsung.android.sdk.bixby2.state.StateHandler;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC6405j;
import p100dr.C4013a;
import p257k3.AbstractC6317a;
import p522w9.AbstractC11267qe;
import p593yq.C12832l;
import p606z6.AbstractC13064w;
import p606z6.C13036g;
import p606z6.C13061t;
import ru.EnumC9174a;
import su.AbstractC9529c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/sec/spac/internal/worker/BaseCoroutineWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", StateHandler.KEY_APP_STATE, "Landroidx/work/WorkerParameters;", "workerParams", "", "tag", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Ljava/lang/String;)V", "spac_release"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public abstract class BaseCoroutineWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g */
    public final String f19147g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCoroutineWorker(Context appContext, WorkerParameters workerParams, String tag) {
        super(appContext, workerParams);
        AbstractC6405j.m14278f(appContext, "appContext");
        AbstractC6405j.m14278f(workerParams, "workerParams");
        AbstractC6405j.m14278f(tag, "tag");
        this.f19147g = tag;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r7 == r1) goto L28;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object m10427f(BaseCoroutineWorker baseCoroutineWorker, AbstractC9529c abstractC9529c) {
        C4013a c4013a;
        if (abstractC9529c instanceof C4013a) {
            c4013a = (C4013a) abstractC9529c;
            int i11 = c4013a.f20796H;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c4013a.f20796H = i11 - Integer.MIN_VALUE;
            } else {
                c4013a = new C4013a(baseCoroutineWorker, abstractC9529c);
            }
        } else {
            c4013a = new C4013a(baseCoroutineWorker, abstractC9529c);
        }
        Object objMo10428g = c4013a.f20798f;
        EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
        int i12 = c4013a.f20796H;
        try {
            if (i12 == 0) {
                AbstractC11267qe.m20542b(objMo10428g);
                C12832l c12832l = C12832l.f47463a;
                Context context = baseCoroutineWorker.f48226a;
                AbstractC6405j.m14277e(context, "getApplicationContext(...)");
                C12832l.m22322o(context);
                c4013a.f20797e = baseCoroutineWorker;
                c4013a.f20796H = 1;
                objMo10428g = baseCoroutineWorker.mo10429h(c4013a);
                if (objMo10428g == enumC9174a) {
                    return enumC9174a;
                }
            } else {
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(objMo10428g);
                    return (AbstractC13064w) objMo10428g;
                }
                baseCoroutineWorker = c4013a.f20797e;
                AbstractC11267qe.m20542b(objMo10428g);
            }
            return (AbstractC13064w) objMo10428g;
        } catch (Exception e2) {
            AbstractC6317a.m14176t("Worker execution failed: ", e2.getMessage(), baseCoroutineWorker.f19147g, e2);
            c4013a.f20797e = null;
            c4013a.f20796H = 2;
            objMo10428g = baseCoroutineWorker.mo10428g(e2, c4013a);
        }
    }

    @Override // androidx.work.CoroutineWorker
    /* JADX INFO: renamed from: e */
    public final Object mo2135e(C13036g c13036g) {
        return m10427f(this, c13036g);
    }

    /* JADX INFO: renamed from: g */
    public Object mo10428g(Exception exc, Continuation continuation) {
        return new C13061t();
    }

    /* JADX INFO: renamed from: h */
    public abstract Object mo10429h(AbstractC9529c abstractC9529c);
}
