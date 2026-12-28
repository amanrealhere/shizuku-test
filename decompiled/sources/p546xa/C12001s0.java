package p546xa;

import android.util.FloatProperty;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.oneui.floatingactioncontainer.FloatingToolbarLayout;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: renamed from: xa.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C12001s0 extends FloatProperty {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FloatingToolbarLayout f45693a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12001s0(FloatingToolbarLayout floatingToolbarLayout) {
        super("titleAlphaAnimProperty");
        this.f45693a = floatingToolbarLayout;
    }

    @Override // android.util.Property
    public final Float get(Object obj) {
        Toolbar toolbar = (Toolbar) obj;
        AbstractC6405j.m14278f(toolbar, "toolbar");
        return Float.valueOf(toolbar.getTitleTextView() == null ? 0.0f : toolbar.getTitleTextView().getAlpha());
    }

    @Override // android.util.FloatProperty
    public final void setValue(Object obj, float f11) {
        Toolbar toolbar = (Toolbar) obj;
        AbstractC6405j.m14278f(toolbar, "toolbar");
        this.f45693a.setAlphaForToolbarTitleViGroup(f11);
    }
}
