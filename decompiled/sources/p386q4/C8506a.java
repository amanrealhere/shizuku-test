package p386q4;

import android.text.Editable;
import p336o4.C7811r;

/* JADX INFO: renamed from: q4.a */
/* JADX INFO: loaded from: classes.dex */
public final class C8506a extends Editable.Factory {

    /* JADX INFO: renamed from: a */
    public static final Object f36069a = new Object();

    /* JADX INFO: renamed from: b */
    public static volatile C8506a f36070b;

    /* JADX INFO: renamed from: c */
    public static Class f36071c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f36071c;
        return cls != null ? new C7811r(cls, charSequence) : super.newEditable(charSequence);
    }
}
