package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: androidx.lifecycle.e */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0529e extends InterfaceC0569w {
    default void onCreate(LifecycleOwner owner) {
        AbstractC6405j.m14278f(owner, "owner");
    }

    default void onDestroy(LifecycleOwner owner) {
        AbstractC6405j.m14278f(owner, "owner");
    }

    default void onPause(LifecycleOwner lifecycleOwner) {
    }

    default void onResume(LifecycleOwner lifecycleOwner) {
    }

    default void onStart(LifecycleOwner owner) {
        AbstractC6405j.m14278f(owner, "owner");
    }

    default void onStop(LifecycleOwner owner) {
        AbstractC6405j.m14278f(owner, "owner");
    }
}
