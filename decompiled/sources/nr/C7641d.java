package nr;

import androidx.lifecycle.AbstractC0522b1;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import mr.C7303h;
import p522w9.AbstractC11039ed;

/* JADX INFO: renamed from: nr.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C7641d extends AbstractC0522b1 {

    /* JADX INFO: renamed from: b */
    public final ActivityRetainedComponent f32055b;

    /* JADX INFO: renamed from: c */
    public final SavedStateHandleHolder f32056c;

    public C7641d(ActivityRetainedComponent activityRetainedComponent, SavedStateHandleHolder savedStateHandleHolder) {
        this.f32055b = activityRetainedComponent;
        this.f32056c = savedStateHandleHolder;
    }

    @Override // androidx.lifecycle.AbstractC0522b1
    /* JADX INFO: renamed from: d */
    public final void mo1339d() {
        ((C7303h) ((InterfaceC7642e) AbstractC11039ed.m20369a(InterfaceC7642e.class, this.f32055b)).getActivityRetainedLifecycle()).m15619a();
    }
}
