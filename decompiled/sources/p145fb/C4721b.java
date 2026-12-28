package p145fb;

import android.graphics.Typeface;
import p474u9.AbstractC10258s8;

/* JADX INFO: renamed from: fb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C4721b extends AbstractC10258s8 {

    /* JADX INFO: renamed from: a */
    public final Typeface f23035a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4720a f23036b;

    /* JADX INFO: renamed from: c */
    public boolean f23037c;

    public C4721b(InterfaceC4720a interfaceC4720a, Typeface typeface) {
        this.f23035a = typeface;
        this.f23036b = interfaceC4720a;
    }

    @Override // p474u9.AbstractC10258s8
    /* JADX INFO: renamed from: a */
    public final void mo12204a(int i11) {
        if (this.f23037c) {
            return;
        }
        this.f23036b.mo12203z(this.f23035a);
    }

    @Override // p474u9.AbstractC10258s8
    /* JADX INFO: renamed from: b */
    public final void mo12205b(Typeface typeface, boolean z9) {
        if (this.f23037c) {
            return;
        }
        this.f23036b.mo12203z(typeface);
    }
}
