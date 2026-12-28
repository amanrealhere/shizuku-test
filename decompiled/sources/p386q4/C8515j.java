package p386q4;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import p336o4.C7801h;

/* JADX INFO: renamed from: q4.j */
/* JADX INFO: loaded from: classes.dex */
public final class C8515j implements TransformationMethod {

    /* JADX INFO: renamed from: a */
    public final TransformationMethod f36090a;

    public C8515j(TransformationMethod transformationMethod) {
        this.f36090a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f36090a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || C7801h.m16533a().m16535b() != 1) {
            return charSequence;
        }
        C7801h c7801hM16533a = C7801h.m16533a();
        c7801hM16533a.getClass();
        return c7801hM16533a.m16538f(0, charSequence.length(), 0, charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z9, int i11, Rect rect) {
        TransformationMethod transformationMethod = this.f36090a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z9, i11, rect);
        }
    }
}
