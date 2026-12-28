package p452t2;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import p003a2.C0069z0;
import p274l1.C6521f;
import p299m1.AbstractC7061m;
import p413r2.AbstractC8832i;
import p450t0.C9618a0;
import p450t0.C9619a1;
import p450t0.C9629d;
import p450t0.C9664o0;

/* JADX INFO: renamed from: t2.b */
/* JADX INFO: loaded from: classes.dex */
public final class C9709b extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a */
    public final float f40077a;

    /* JADX INFO: renamed from: b */
    public final C9619a1 f40078b = C9629d.m18748F(new C6521f(9205357640488583168L), C9664o0.f39924f);

    /* JADX INFO: renamed from: c */
    public final C9618a0 f40079c = C9629d.m18784y(new C0069z0(26, this));

    public C9709b(AbstractC7061m abstractC7061m, float f11) {
        this.f40077a = f11;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        AbstractC8832i.m18078a(textPaint, this.f40077a);
        textPaint.setShader((Shader) this.f40079c.getValue());
    }
}
