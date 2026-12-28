package p083d4;

import android.view.ViewParent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6403h;

/* JADX INFO: renamed from: d4.r0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3907r0 extends AbstractC6403h implements Function1 {

    /* JADX INFO: renamed from: a */
    public static final C3907r0 f20483a = new C3907r0(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ViewParent) obj).getParent();
    }
}
