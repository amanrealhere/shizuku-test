package dagger.hilt.android.internal.managers;

import dagger.hilt.internal.GeneratedComponentManager;
import nr.InterfaceC7643f;

/* JADX INFO: loaded from: classes2.dex */
public final class ApplicationComponentManager implements GeneratedComponentManager {

    /* JADX INFO: renamed from: a */
    public volatile Object f20744a;

    /* JADX INFO: renamed from: b */
    public final Object f20745b = new Object();

    /* JADX INFO: renamed from: c */
    public final InterfaceC7643f f20746c;

    public ApplicationComponentManager(InterfaceC7643f interfaceC7643f) {
        this.f20746c = interfaceC7643f;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        if (this.f20744a == null) {
            synchronized (this.f20745b) {
                try {
                    if (this.f20744a == null) {
                        this.f20744a = this.f20746c.get();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f20744a;
    }
}
