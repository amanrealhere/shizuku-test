package p542x6;

import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: x6.f */
/* JADX INFO: loaded from: classes.dex */
public final class C11622f extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C11622f f44999b = new C11622f(1);

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        AbstractC6405j.m14278f(require, "$this$require");
        return Boolean.valueOf(require.getRect().left == 0 || require.getRect().top == 0);
    }
}
