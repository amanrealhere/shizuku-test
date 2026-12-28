package com.samsung.android.app.smartcapture.aiassist.controller;

import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.lifecycle.InterfaceC0528d1;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories$InternalFactoryFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.internal.GeneratedComponentManager;
import java.util.Map;
import kotlin.reflect.KClass;
import mr.C7298c;
import mr.C7301f;
import mr.InterfaceC7296a;
import nr.C7639b;
import nr.C7641d;
import p039c.AbstractActivityC1250l;
import p107e.InterfaceC4092b;
import p499v8.C10725d;
import p522w9.AbstractC11039ed;
import p541x4.C11613c;
import p578y9.AbstractC12670uf;

/* JADX INFO: loaded from: classes.dex */
public abstract class Hilt_AiAssistSmartSelectActivity extends AbstractActivityC0464l0 implements GeneratedComponentManager {

    /* JADX INFO: renamed from: r2 */
    public SavedStateHandleHolder f10483r2;

    /* JADX INFO: renamed from: s2 */
    public volatile C7639b f10484s2;

    /* JADX INFO: renamed from: t2 */
    public final Object f10485t2 = new Object();

    /* JADX INFO: renamed from: u2 */
    public boolean f10486u2 = false;

    public Hilt_AiAssistSmartSelectActivity() {
        m2979q(new InterfaceC4092b() { // from class: com.samsung.android.app.smartcapture.aiassist.controller.Hilt_AiAssistSmartSelectActivity.1
            @Override // p107e.InterfaceC4092b
            /* JADX INFO: renamed from: a */
            public final void mo1338a(AbstractActivityC1250l abstractActivityC1250l) {
                Hilt_AiAssistSmartSelectActivity hilt_AiAssistSmartSelectActivity = Hilt_AiAssistSmartSelectActivity.this;
                if (hilt_AiAssistSmartSelectActivity.f10486u2) {
                    return;
                }
                hilt_AiAssistSmartSelectActivity.f10486u2 = true;
                ((AiAssistSmartSelectActivity_GeneratedInjector) hilt_AiAssistSmartSelectActivity.generatedComponent()).injectAiAssistSmartSelectActivity((AiAssistSmartSelectActivity) hilt_AiAssistSmartSelectActivity);
            }
        });
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        return m5621y().generatedComponent();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getApplication() instanceof GeneratedComponentManager) {
            C7639b c7639b = (C7639b) m5621y().f32053d;
            Hilt_AiAssistSmartSelectActivity hilt_AiAssistSmartSelectActivity = c7639b.f32051b;
            C10725d c10725d = new C10725d(hilt_AiAssistSmartSelectActivity.getViewModelStore(), new C7298c(1, (Hilt_AiAssistSmartSelectActivity) c7639b.f32053d), hilt_AiAssistSmartSelectActivity.getDefaultViewModelCreationExtras());
            KClass kClassM22195e = AbstractC12670uf.m22195e(C7641d.class);
            String strMo14266i = kClassM22195e.mo14266i();
            if (strMo14266i == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            SavedStateHandleHolder savedStateHandleHolder = ((C7641d) c10725d.m20063d("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo14266i), kClassM22195e)).f32056c;
            this.f10483r2 = savedStateHandleHolder;
            if (savedStateHandleHolder.f20747a == null) {
                savedStateHandleHolder.f20747a = (C11613c) getDefaultViewModelCreationExtras();
            }
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SavedStateHandleHolder savedStateHandleHolder = this.f10483r2;
        if (savedStateHandleHolder != null) {
            savedStateHandleHolder.f20747a = null;
        }
    }

    @Override // p039c.AbstractActivityC1250l
    /* JADX INFO: renamed from: r */
    public final InterfaceC0528d1 mo2980r() {
        InterfaceC0528d1 interfaceC0528d1Mo2980r = super.mo2980r();
        DefaultViewModelFactories$InternalFactoryFactory hiltInternalFactoryFactory = ((InterfaceC7296a) AbstractC11039ed.m20369a(InterfaceC7296a.class, this)).getHiltInternalFactoryFactory();
        Map map = hiltInternalFactoryFactory.f20742a;
        interfaceC0528d1Mo2980r.getClass();
        return new C7301f(map, interfaceC0528d1Mo2980r, hiltInternalFactoryFactory.f20743b);
    }

    /* JADX INFO: renamed from: y */
    public final C7639b m5621y() {
        if (this.f10484s2 == null) {
            synchronized (this.f10485t2) {
                try {
                    if (this.f10484s2 == null) {
                        this.f10484s2 = new C7639b(this, 0);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f10484s2;
    }
}
