package mr;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.AbstractC0522b1;
import androidx.lifecycle.AbstractC0568v0;
import androidx.lifecycle.InterfaceC0528d1;
import com.samsung.android.app.smartcapture.aiassist.controller.Hilt_AiAssistSmartSelectActivity;
import dagger.hilt.android.components.ViewModelComponent;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import java.io.Closeable;
import kotlin.jvm.functions.Function1;
import nr.C7641d;
import nr.InterfaceC7640c;
import p269ku.InterfaceC6439a;
import p522w9.AbstractC11039ed;
import p541x4.C11613c;
import p574y4.C12267b;

/* JADX INFO: renamed from: mr.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C7298c implements InterfaceC0528d1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f30862a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f30863b;

    public /* synthetic */ C7298c(int i11, Object obj) {
        this.f30862a = i11;
        this.f30863b = obj;
    }

    @Override // androidx.lifecycle.InterfaceC0528d1
    /* JADX INFO: renamed from: c */
    public final AbstractC0522b1 mo1491c(Class cls, C11613c c11613c) {
        AbstractC0522b1 abstractC0522b1;
        Application application;
        switch (this.f30862a) {
            case 0:
                final C7303h c7303h = new C7303h();
                ViewModelComponent viewModelComponentBuild = ((ViewModelComponentBuilder) this.f30863b).savedStateHandle(AbstractC0568v0.m1518c(c11613c)).viewModelLifecycle(c7303h).build();
                InterfaceC6439a interfaceC6439a = (InterfaceC6439a) ((InterfaceC7300e) AbstractC11039ed.m20369a(InterfaceC7300e.class, viewModelComponentBuild)).getHiltViewModelMap().get(cls);
                Function1 function1 = (Function1) c11613c.f44981a.get(C7301f.f30864d);
                Object obj = ((InterfaceC7300e) AbstractC11039ed.m20369a(InterfaceC7300e.class, viewModelComponentBuild)).getHiltViewModelAssistedMap().get(cls);
                if (obj == null) {
                    if (function1 != null) {
                        throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                    }
                    if (interfaceC6439a == null) {
                        throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
                    }
                    abstractC0522b1 = (AbstractC0522b1) interfaceC6439a.get();
                } else {
                    if (interfaceC6439a != null) {
                        throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
                    }
                    if (function1 == null) {
                        throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
                    }
                    abstractC0522b1 = (AbstractC0522b1) function1.invoke(obj);
                }
                Closeable closeable = new Closeable() { // from class: mr.b
                    @Override // java.io.Closeable, java.lang.AutoCloseable
                    public final void close() {
                        c7303h.m15619a();
                    }
                };
                abstractC0522b1.getClass();
                C12267b c12267b = abstractC0522b1.f2121a;
                if (c12267b != null) {
                    if (c12267b.f46491d) {
                        C12267b.m21802a(closeable);
                    } else {
                        synchronized (c12267b.f46488a) {
                            c12267b.f46490c.add(closeable);
                        }
                    }
                }
                return abstractC0522b1;
            default:
                SavedStateHandleHolder savedStateHandleHolder = new SavedStateHandleHolder();
                savedStateHandleHolder.f20747a = c11613c;
                Context applicationContext = ((Hilt_AiAssistSmartSelectActivity) this.f30863b).getApplicationContext();
                if (!(applicationContext instanceof Application)) {
                    Context baseContext = applicationContext;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        if (baseContext instanceof Application) {
                            application = (Application) baseContext;
                        }
                    }
                    throw new IllegalStateException("Could not find an Application in the given context: " + applicationContext);
                }
                application = (Application) applicationContext;
                return new C7641d(((InterfaceC7640c) AbstractC11039ed.m20369a(InterfaceC7640c.class, application)).retainedComponentBuilder().savedStateHandleHolder(savedStateHandleHolder).build(), savedStateHandleHolder);
        }
    }
}
