package p386q4;

import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.widget.TextView;
import p336o4.C7801h;
import p545x9.AbstractC11792l6;

/* JADX INFO: renamed from: q4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C8512g extends AbstractC11792l6 {

    /* JADX INFO: renamed from: a */
    public final C8511f f36084a;

    public C8512g(TextView textView) {
        this.f36084a = new C8511f(textView);
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: a */
    public final InputFilter[] mo17611a(InputFilter[] inputFilterArr) {
        return !C7801h.m16534c() ? inputFilterArr : this.f36084a.mo17611a(inputFilterArr);
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: b */
    public final boolean mo17612b() {
        return this.f36084a.f36083c;
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: c */
    public final void mo17613c(boolean z9) {
        if (C7801h.m16534c()) {
            this.f36084a.mo17613c(z9);
        }
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: d */
    public final void mo17614d(boolean z9) {
        boolean zM16534c = C7801h.m16534c();
        C8511f c8511f = this.f36084a;
        if (zM16534c) {
            c8511f.mo17614d(z9);
        } else {
            c8511f.f36083c = z9;
        }
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: e */
    public final TransformationMethod mo17615e(TransformationMethod transformationMethod) {
        return !C7801h.m16534c() ? transformationMethod : this.f36084a.mo17615e(transformationMethod);
    }
}
