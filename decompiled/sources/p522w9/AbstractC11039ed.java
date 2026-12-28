package p522w9;

import dagger.hilt.internal.GeneratedComponentManager;
import p351or.InterfaceC7890a;

/* JADX INFO: renamed from: w9.ed */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC11039ed {
    /* JADX INFO: renamed from: a */
    public static Object m20369a(Class cls, Object obj) {
        if (obj instanceof InterfaceC7890a) {
            return cls.cast(obj);
        }
        if (obj instanceof GeneratedComponentManager) {
            return m20369a(cls, ((GeneratedComponentManager) obj).generatedComponent());
        }
        throw new IllegalStateException("Given component holder " + obj.getClass() + " does not implement " + InterfaceC7890a.class + " or " + GeneratedComponentManager.class);
    }
}
