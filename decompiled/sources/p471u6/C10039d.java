package p471u6;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.AbstractC6406k;
import kotlin.jvm.internal.AbstractC6416u;
import kotlin.jvm.internal.C6417v;
import p578y9.AbstractC12704wd;

/* JADX INFO: renamed from: u6.d */
/* JADX INFO: loaded from: classes.dex */
public final class C10039d extends AbstractC6406k implements Function0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f41074b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C10040e f41075c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C10039d(C10040e c10040e, int i11) {
        super(0);
        this.f41074b = i11;
        this.f41075c = c10040e;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0094  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:47:0x0167  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z9;
        Class clsM19001b;
        boolean z11;
        boolean z12;
        switch (this.f41074b) {
            case 0:
                Class<?> clsLoadClass = this.f41075c.f41076a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                AbstractC6405j.m14277e(clsLoadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                Method getBoundsMethod = clsLoadClass.getMethod("getBounds", null);
                Method getTypeMethod = clsLoadClass.getMethod("getType", null);
                Method getStateMethod = clsLoadClass.getMethod("getState", null);
                AbstractC6405j.m14277e(getBoundsMethod, "getBoundsMethod");
                C6417v c6417v = AbstractC6416u.f28156a;
                if (AbstractC12704wd.m22213a(getBoundsMethod, c6417v.mo14287b(Rect.class)) && Modifier.isPublic(getBoundsMethod.getModifiers())) {
                    AbstractC6405j.m14277e(getTypeMethod, "getTypeMethod");
                    Class cls = Integer.TYPE;
                    if (AbstractC12704wd.m22213a(getTypeMethod, c6417v.mo14287b(cls)) && Modifier.isPublic(getTypeMethod.getModifiers())) {
                        AbstractC6405j.m14277e(getStateMethod, "getStateMethod");
                        if (AbstractC12704wd.m22213a(getStateMethod, c6417v.mo14287b(cls)) && Modifier.isPublic(getStateMethod.getModifiers())) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                    } else {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
            case 1:
                C10040e c10040e = this.f41075c;
                try {
                    clsM19001b = c10040e.f41077b.m19001b();
                    break;
                } catch (ClassNotFoundException unused) {
                    clsM19001b = null;
                }
                if (clsM19001b == null) {
                    return Boolean.FALSE;
                }
                Class<?> clsLoadClass2 = c10040e.f41076a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                AbstractC6405j.m14277e(clsLoadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod = clsLoadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, clsM19001b);
                Method removeListenerMethod = clsLoadClass2.getMethod("removeWindowLayoutInfoListener", clsM19001b);
                AbstractC6405j.m14277e(addListenerMethod, "addListenerMethod");
                if (Modifier.isPublic(addListenerMethod.getModifiers())) {
                    AbstractC6405j.m14277e(removeListenerMethod, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod.getModifiers())) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            case 2:
                Class<?> clsLoadClass3 = this.f41075c.f41076a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                AbstractC6405j.m14277e(clsLoadClass3, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod2 = clsLoadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method removeListenerMethod2 = clsLoadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                AbstractC6405j.m14277e(addListenerMethod2, "addListenerMethod");
                if (Modifier.isPublic(addListenerMethod2.getModifiers())) {
                    AbstractC6405j.m14277e(removeListenerMethod2, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod2.getModifiers())) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                } else {
                    z12 = false;
                }
                return Boolean.valueOf(z12);
            default:
                C10040e c10040e2 = this.f41075c;
                Class<?> clsLoadClass4 = ((ClassLoader) c10040e2.f41078c.f34116b).loadClass("androidx.window.extensions.WindowExtensions");
                AbstractC6405j.m14277e(clsLoadClass4, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method getWindowLayoutComponentMethod = clsLoadClass4.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass5 = c10040e2.f41076a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                AbstractC6405j.m14277e(clsLoadClass5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                AbstractC6405j.m14277e(getWindowLayoutComponentMethod, "getWindowLayoutComponentMethod");
                return Boolean.valueOf(Modifier.isPublic(getWindowLayoutComponentMethod.getModifiers()) && getWindowLayoutComponentMethod.getReturnType().equals(clsLoadClass5));
        }
    }
}
