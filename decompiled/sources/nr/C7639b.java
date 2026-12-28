package nr;

import android.app.Application;
import com.samsung.android.app.smartcapture.aiassist.controller.Hilt_AiAssistSmartSelectActivity;
import dagger.hilt.android.components.ActivityComponent;
import dagger.hilt.android.components.ActivityRetainedComponent;
import dagger.hilt.internal.GeneratedComponentManager;
import kotlin.reflect.KClass;
import mr.C7298c;
import p499v8.C10725d;
import p522w9.AbstractC11039ed;
import p578y9.AbstractC12670uf;

/* JADX INFO: renamed from: nr.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C7639b implements GeneratedComponentManager {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32050a;

    /* JADX INFO: renamed from: b */
    public final Hilt_AiAssistSmartSelectActivity f32051b;

    /* JADX INFO: renamed from: c */
    public final Object f32052c;

    /* JADX INFO: renamed from: d */
    public final GeneratedComponentManager f32053d;

    /* JADX INFO: renamed from: e */
    public volatile Object f32054e;

    public C7639b(Hilt_AiAssistSmartSelectActivity hilt_AiAssistSmartSelectActivity, int i11) {
        this.f32050a = i11;
        switch (i11) {
            case 1:
                this.f32052c = new Object();
                this.f32051b = hilt_AiAssistSmartSelectActivity;
                this.f32053d = hilt_AiAssistSmartSelectActivity;
                break;
            default:
                this.f32052c = new Object();
                this.f32051b = hilt_AiAssistSmartSelectActivity;
                this.f32053d = new C7639b(hilt_AiAssistSmartSelectActivity, 1);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public ActivityComponent m16163a() {
        String str;
        Hilt_AiAssistSmartSelectActivity hilt_AiAssistSmartSelectActivity = this.f32051b;
        if (hilt_AiAssistSmartSelectActivity.getApplication() instanceof GeneratedComponentManager) {
            return ((InterfaceC7638a) AbstractC11039ed.m20369a(InterfaceC7638a.class, (C7639b) this.f32053d)).activityComponentBuilder().activity(hilt_AiAssistSmartSelectActivity).build();
        }
        StringBuilder sb2 = new StringBuilder("Hilt Activity must be attached to an @HiltAndroidApp Application. ");
        if (Application.class.equals(hilt_AiAssistSmartSelectActivity.getApplication().getClass())) {
            str = "Did you forget to specify your Application's class name in your manifest's <application />'s android:name attribute?";
        } else {
            str = "Found: " + hilt_AiAssistSmartSelectActivity.getApplication().getClass();
        }
        sb2.append(str);
        throw new IllegalStateException(sb2.toString());
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        switch (this.f32050a) {
            case 0:
                if (((ActivityComponent) this.f32054e) == null) {
                    synchronized (this.f32052c) {
                        try {
                            if (((ActivityComponent) this.f32054e) == null) {
                                this.f32054e = m16163a();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                        break;
                    }
                }
                return (ActivityComponent) this.f32054e;
            default:
                if (((ActivityRetainedComponent) this.f32054e) == null) {
                    synchronized (this.f32052c) {
                        try {
                            if (((ActivityRetainedComponent) this.f32054e) == null) {
                                Hilt_AiAssistSmartSelectActivity hilt_AiAssistSmartSelectActivity = this.f32051b;
                                C10725d c10725d = new C10725d(hilt_AiAssistSmartSelectActivity.getViewModelStore(), new C7298c(1, (Hilt_AiAssistSmartSelectActivity) this.f32053d), hilt_AiAssistSmartSelectActivity.getDefaultViewModelCreationExtras());
                                KClass kClassM22195e = AbstractC12670uf.m22195e(C7641d.class);
                                String strMo14266i = kClassM22195e.mo14266i();
                                if (strMo14266i == null) {
                                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                                }
                                this.f32054e = ((C7641d) c10725d.m20063d("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo14266i), kClassM22195e)).f32055b;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                return (ActivityRetainedComponent) this.f32054e;
        }
    }
}
