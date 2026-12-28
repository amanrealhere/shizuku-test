package p542x6;

import androidx.window.sidecar.SidecarDisplayFeature;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: x6.c */
/* JADX INFO: loaded from: classes.dex */
public final class C11619c extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C11619c f44996b = new C11619c(1);

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Boolean invoke(SidecarDisplayFeature require) {
        AbstractC6405j.m14278f(require, "$this$require");
        boolean z9 = true;
        if (require.getType() != 1 && require.getType() != 2) {
            z9 = false;
        }
        return Boolean.valueOf(z9);
    }
}
