package p542x6;

import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: x6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C11620d extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C11620d f44997b = new C11620d(1);

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        AbstractC6405j.m14278f(require, "$this$require");
        return Boolean.valueOf((require.getRect().width() == 0 && require.getRect().height() == 0) ? false : true);
    }
}
