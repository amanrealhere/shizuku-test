package p386q4;

import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.View;
import p263kd.C6359a;
import p306m8.C7238b;

/* JADX INFO: renamed from: q4.e */
/* JADX INFO: loaded from: classes.dex */
public final class C8510e implements KeyListener {

    /* JADX INFO: renamed from: a */
    public final KeyListener f36079a;

    /* JADX INFO: renamed from: b */
    public final C6359a f36080b;

    public C8510e(KeyListener keyListener) {
        C6359a c6359a = new C6359a(16);
        this.f36079a = keyListener;
        this.f36080b = c6359a;
    }

    @Override // android.text.method.KeyListener
    public final void clearMetaKeyState(View view, Editable editable, int i11) {
        this.f36079a.clearMetaKeyState(view, editable, i11);
    }

    @Override // android.text.method.KeyListener
    public final int getInputType() {
        return this.f36079a.getInputType();
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyDown(View view, Editable editable, int i11, KeyEvent keyEvent) {
        boolean zM15541l;
        boolean z9;
        this.f36080b.getClass();
        if (i11 != 67) {
            zM15541l = i11 != 112 ? false : C7238b.m15541l(editable, keyEvent, true);
        } else {
            zM15541l = C7238b.m15541l(editable, keyEvent, false);
        }
        if (zM15541l) {
            MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
            z9 = true;
        } else {
            z9 = false;
        }
        return z9 || this.f36079a.onKeyDown(view, editable, i11, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyOther(View view, Editable editable, KeyEvent keyEvent) {
        return this.f36079a.onKeyOther(view, editable, keyEvent);
    }

    @Override // android.text.method.KeyListener
    public final boolean onKeyUp(View view, Editable editable, int i11, KeyEvent keyEvent) {
        return this.f36079a.onKeyUp(view, editable, i11, keyEvent);
    }
}
