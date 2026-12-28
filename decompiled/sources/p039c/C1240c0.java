package p039c;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;

/* JADX INFO: renamed from: c.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1240c0 extends AbstractC6406k implements Function1 {

    /* JADX INFO: renamed from: b */
    public static final C1240c0 f5176b = new C1240c0(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Resources resources = (Resources) obj;
        AbstractC6405j.m14278f(resources, "resources");
        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
    }
}
