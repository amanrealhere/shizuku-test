package p040c0;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.work.Configuration;
import androidx.work.WorkerParameters;
import aq.C0726b0;
import com.sec.spac.core.domain.model.AnonymousTokens;
import cr.C3526c;
import io.ktor.utils.p222io.C5743c0;
import io.ktor.utils.p222io.C5797m0;
import java.nio.channels.WritableByteChannel;
import java.util.List;
import je.C6146a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C6415t;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import p081d2.C3777n2;
import p271kx.C6455o;
import p450t0.C9653k1;
import p450t0.InterfaceC9679t0;
import p508vs.C10803r;
import p557xo.C12050n;
import p606z6.AbstractC13065x;
import su.AbstractC9534h;
import us.C10404d;
import us.InterfaceC10416p;

/* JADX INFO: renamed from: c0.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1277g extends AbstractC9534h implements Function2 {

    /* JADX INFO: renamed from: H */
    public Object f5295H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ Object f5296L;

    /* JADX INFO: renamed from: M */
    public final /* synthetic */ Object f5297M;

    /* JADX INFO: renamed from: Q */
    public final /* synthetic */ Object f5298Q;

    /* JADX INFO: renamed from: X */
    public final /* synthetic */ Object f5299X;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f5300e;

    /* JADX INFO: renamed from: f */
    public int f5301f;

    /* JADX INFO: renamed from: s */
    public /* synthetic */ Object f5302s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1277g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Continuation continuation, int i11) {
        super(2, continuation);
        this.f5300e = i11;
        this.f5295H = obj;
        this.f5302s = obj2;
        this.f5296L = obj3;
        this.f5297M = obj4;
        this.f5298Q = obj5;
        this.f5299X = obj6;
    }

    @Override // su.AbstractC9527a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f5300e) {
            case 0:
                C1277g c1277g = new C1277g((Channel) this.f5296L, (C1271d) this.f5297M, (InterfaceC9679t0) this.f5298Q, (InterfaceC9679t0) this.f5299X, continuation);
                c1277g.f5302s = obj;
                return c1277g;
            case 1:
                C1277g c1277g2 = new C1277g((C6415t) this.f5295H, (C9653k1) this.f5296L, (LifecycleOwner) this.f5297M, (C3777n2) this.f5298Q, (View) this.f5299X, continuation, 1);
                c1277g2.f5302s = obj;
                return c1277g2;
            case 2:
                return new C1277g((AbstractC13065x) this.f5295H, (Throwable) this.f5302s, (Configuration) this.f5296L, (C0726b0) this.f5297M, (String) this.f5298Q, (WorkerParameters) this.f5299X, continuation, 2);
            case 3:
                return new C1277g((C6455o) this.f5295H, (C12050n) this.f5302s, (AnonymousTokens) this.f5296L, (List) this.f5297M, (C6146a) this.f5298Q, (C3526c) this.f5299X, continuation, 3);
            default:
                C1277g c1277g3 = new C1277g((InterfaceC10416p) this.f5295H, (C5743c0) this.f5296L, (WritableByteChannel) this.f5297M, (C10803r) this.f5298Q, (C10404d) this.f5299X, continuation, 4);
                c1277g3.f5302s = obj;
                return c1277g3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5300e) {
            case 0:
                return ((C1277g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 1:
                return ((C1277g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 2:
                return ((C1277g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            case 3:
                return ((C1277g) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
            default:
                return ((C1277g) create((C5797m0) obj, (Continuation) obj2)).invokeSuspend(Unit.f28134a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0280  */
    /* JADX WARN: Code duplicated, block: B:132:0x028a  */
    /* JADX WARN: Code duplicated, block: B:134:0x0298  */
    /* JADX WARN: Code duplicated, block: B:135:0x029a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v7, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.util.concurrent.CancellationException] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:128:0x027e -> B:130:0x0282). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // su.AbstractC9527a
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p040c0.C1277g.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1277g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, int i11) {
        super(2, continuation);
        this.f5300e = i11;
        this.f5295H = obj;
        this.f5296L = obj2;
        this.f5297M = obj3;
        this.f5298Q = obj4;
        this.f5299X = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1277g(Channel channel, C1271d c1271d, InterfaceC9679t0 interfaceC9679t0, InterfaceC9679t0 interfaceC9679t1, Continuation continuation) {
        super(2, continuation);
        this.f5300e = 0;
        this.f5296L = channel;
        this.f5297M = c1271d;
        this.f5298Q = interfaceC9679t0;
        this.f5299X = interfaceC9679t1;
    }
}
