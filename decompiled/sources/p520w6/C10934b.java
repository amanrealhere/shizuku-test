package p520w6;

import androidx.window.extensions.layout.WindowLayoutInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: w6.b */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C10934b extends AbstractC6403h implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WindowLayoutInfo p3 = (WindowLayoutInfo) obj;
        AbstractC6405j.m14278f(p3, "p0");
        ((C10938f) this.receiver).accept(p3);
        return Unit.f28134a;
    }
}
