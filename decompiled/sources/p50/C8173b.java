package p50;

import android.graphics.Bitmap;
import o50.C7831m;
import o50.EnumC7827i;
import o50.InterfaceC7828j;
import o50.InterfaceC7830l;
import p115e8.C4208e;
import p522w9.AbstractC11135jf;

/* JADX INFO: renamed from: p50.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C8173b implements InterfaceC7830l {

    /* JADX INFO: renamed from: a */
    public final int f34542a;

    /* JADX INFO: renamed from: b */
    public final int f34543b;

    /* JADX INFO: renamed from: c */
    public final boolean f34544c;

    public C8173b(int i11, int i12, EnumC8172a enumC8172a) {
        this.f34542a = i11;
        this.f34543b = i12;
        this.f34544c = enumC8172a == EnumC8172a.BILINEAR;
    }

    @Override // l50.InterfaceC6618a
    public final Object apply(Object obj) {
        C7831m c7831m = (C7831m) obj;
        InterfaceC7828j interfaceC7828j = c7831m.f32641b;
        if (interfaceC7828j == null) {
            throw new IllegalStateException("No image has been loaded yet.");
        }
        boolean z9 = interfaceC7828j.mo2883o() == EnumC7827i.RGB;
        StringBuilder sb2 = new StringBuilder("Only RGB images are supported in ResizeOp, but not ");
        InterfaceC7828j interfaceC7828j2 = c7831m.f32641b;
        if (interfaceC7828j2 == null) {
            throw new IllegalStateException("No image has been loaded yet.");
        }
        sb2.append(interfaceC7828j2.mo2883o().name());
        AbstractC11135jf.m20432a(sb2.toString(), z9);
        InterfaceC7828j interfaceC7828j3 = c7831m.f32641b;
        if (interfaceC7828j3 == null) {
            throw new IllegalStateException("No image has been loaded yet.");
        }
        c7831m.f32641b = new C4208e(Bitmap.createScaledBitmap(interfaceC7828j3.mo2879j(), this.f34543b, this.f34542a, this.f34544c));
        return c7831m;
    }
}
