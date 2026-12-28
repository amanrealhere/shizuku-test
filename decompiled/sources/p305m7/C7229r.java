package p305m7;

import a10.C0009b;
import android.content.ComponentName;
import androidx.work.WorkerParameters;
import androidx.work.multiprocess.RemoteListenableDelegatingWorker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC6405j;
import kotlinx.coroutines.CoroutineScope;
import p008a7.AbstractC0160u0;
import p318n7.C7498d;
import p318n7.C7502h;
import p403qr.C8642l;
import p522w9.AbstractC11061fg;
import p522w9.AbstractC11267qe;
import p602z2.C12978n;
import p606z6.AbstractC13064w;
import p606z6.C13050n;
import p606z6.C13066y;
import ru.EnumC9174a;
import su.AbstractC9534h;

/* JADX INFO: renamed from: m7.r */
/* JADX INFO: loaded from: classes.dex */
public final class C7229r extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ RemoteListenableDelegatingWorker f30674H;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f30675e;

    /* JADX INFO: renamed from: f */
    public int f30676f;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ RemoteListenableDelegatingWorker f30677s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7229r(RemoteListenableDelegatingWorker remoteListenableDelegatingWorker, Continuation continuation, RemoteListenableDelegatingWorker remoteListenableDelegatingWorker2, int i11) {
        super(2, continuation);
        this.f30675e = i11;
        this.f30677s = remoteListenableDelegatingWorker;
        this.f30674H = remoteListenableDelegatingWorker2;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f30675e) {
            case 0:
                return new C7229r(this.f30677s, continuation, this.f30674H, 0);
            default:
                return new C7229r(this.f30677s, continuation, this.f30674H, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f30675e) {
            case 0:
                break;
        }
        return ((C7229r) create(coroutineScope, continuation)).invokeSuspend(Unit.f28134a);
    }

    @Override // su.AbstractC9527a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f30675e) {
            case 0:
                RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = this.f30677s;
                C7223l c7223l = remoteListenableDelegatingWorker.f3474g;
                WorkerParameters workerParameters = remoteListenableDelegatingWorker.f48227b;
                EnumC9174a enumC9174a = EnumC9174a.COROUTINE_SUSPENDED;
                int i11 = this.f30676f;
                if (i11 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    String strM22535a = workerParameters.f3444b.m22535a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
                    String strM22535a2 = workerParameters.f3444b.m22535a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
                    if (strM22535a == null) {
                        throw new IllegalArgumentException("Need to specify a package name for the Remote Service.");
                    }
                    if (strM22535a2 == null) {
                        throw new IllegalArgumentException("Need to specify a class name for the Remote Service.");
                    }
                    ComponentName componentName = new ComponentName(strM22535a, strM22535a2);
                    remoteListenableDelegatingWorker.f3475h = componentName;
                    C12978n c12978nM15534a = c7223l.m15534a(componentName, new C0009b(26, this.f30674H));
                    this.f30676f = 1;
                    obj = AbstractC0160u0.m389a(c12978nM15534a, remoteListenableDelegatingWorker, this);
                    if (obj == enumC9174a) {
                        return enumC9174a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                byte[] bArr = (byte[]) obj;
                AbstractC6405j.m14275c(bArr);
                Object objM20386b = AbstractC11061fg.m20386b(bArr, C7498d.CREATOR);
                AbstractC6405j.m14277e(objM20386b, "unmarshall(...)");
                C13050n c13050n = ((C7498d) objM20386b).f31351a;
                C13066y.m22547e().m22549a("RemoteListenableDelegatingWorker", "Cleaning up");
                c7223l.m15535b();
                return c13050n;
            default:
                RemoteListenableDelegatingWorker remoteListenableDelegatingWorker2 = this.f30677s;
                C7223l c7223l2 = remoteListenableDelegatingWorker2.f3474g;
                WorkerParameters workerParameters2 = remoteListenableDelegatingWorker2.f48227b;
                EnumC9174a enumC9174a2 = EnumC9174a.COROUTINE_SUSPENDED;
                int i12 = this.f30676f;
                if (i12 == 0) {
                    AbstractC11267qe.m20542b(obj);
                    String strM22535a3 = workerParameters2.f3444b.m22535a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
                    String strM22535a4 = workerParameters2.f3444b.m22535a("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
                    if (strM22535a3 == null) {
                        throw new IllegalArgumentException("Need to specify a package name for the Remote Service.");
                    }
                    if (strM22535a4 == null) {
                        throw new IllegalArgumentException("Need to specify a class name for the Remote Service.");
                    }
                    ComponentName componentName2 = new ComponentName(strM22535a3, strM22535a4);
                    remoteListenableDelegatingWorker2.f3475h = componentName2;
                    C12978n c12978nM15534a2 = c7223l2.m15534a(componentName2, new C8642l(27, this.f30674H));
                    this.f30676f = 1;
                    obj = AbstractC0160u0.m389a(c12978nM15534a2, remoteListenableDelegatingWorker2, this);
                    if (obj == enumC9174a2) {
                        return enumC9174a2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC11267qe.m20542b(obj);
                }
                byte[] bArr2 = (byte[]) obj;
                AbstractC6405j.m14275c(bArr2);
                Object objM20386b2 = AbstractC11061fg.m20386b(bArr2, C7502h.CREATOR);
                AbstractC6405j.m14277e(objM20386b2, "unmarshall(...)");
                AbstractC13064w abstractC13064w = ((C7502h) objM20386b2).f31358a;
                AbstractC6405j.m14277e(abstractC13064w, "getResult(...)");
                C13066y.m22547e().m22549a("RemoteListenableDelegatingWorker", "Cleaning up");
                c7223l2.m15535b();
                return abstractC13064w;
        }
    }
}
