package p228j;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0568v0;
import com.samsung.android.app.smartcapture.R;
import p039c.DialogC1251m;
import p083d4.InterfaceC3873f;
import p449t.AbstractC9604b;
import p449t.InterfaceC9603a;
import p474u9.AbstractC10266t6;
import p474u9.AbstractC10269u;

/* JADX INFO: renamed from: j.h0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDialogC5941h0 extends DialogC1251m implements InterfaceC5958q {
    private AbstractC5964u mDelegate;
    private final InterfaceC3873f mKeyDispatcher;

    public AbstractDialogC5941h0(Context context, int i11) {
        int i12;
        if (i11 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i12 = typedValue.resourceId;
        } else {
            i12 = i11;
        }
        super(context, i12);
        this.mKeyDispatcher = new InterfaceC3873f() { // from class: j.g0
            @Override // p083d4.InterfaceC3873f
            /* JADX INFO: renamed from: g */
            public final boolean mo2978g(KeyEvent keyEvent) {
                return this.f26674a.superDispatchKeyEvent(keyEvent);
            }
        };
        AbstractC5964u delegate = getDelegate();
        if (i11 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i11 = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C5937f0) delegate).f26631J2 = i11;
        delegate.mo13591f();
    }

    @Override // p039c.DialogC1251m, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m13610b();
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) getDelegate();
        layoutInflaterFactory2C5937f0.m13606w();
        ((ViewGroup) layoutInflaterFactory2C5937f0.f26662q2.findViewById(android.R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C5937f0.f26640Q.m13573a(layoutInflaterFactory2C5937f0.f26635M.getCallback());
    }

    /* JADX INFO: renamed from: b */
    public final void m13610b() {
        AbstractC0568v0.m1525j(getWindow().getDecorView(), this);
        AbstractC10266t6.m19537b(getWindow().getDecorView(), this);
        AbstractC10269u.m19540a(getWindow().getDecorView(), this);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        getDelegate().mo13592g();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        getWindow().getDecorView();
        InterfaceC3873f interfaceC3873f = this.mKeyDispatcher;
        if (interfaceC3873f == null) {
            return false;
        }
        return interfaceC3873f.mo2978g(keyEvent);
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i11) {
        LayoutInflaterFactory2C5937f0 layoutInflaterFactory2C5937f0 = (LayoutInflaterFactory2C5937f0) getDelegate();
        layoutInflaterFactory2C5937f0.m13606w();
        return (T) layoutInflaterFactory2C5937f0.f26635M.findViewById(i11);
    }

    public AbstractC5964u getDelegate() {
        if (this.mDelegate == null) {
            ExecutorC5963t executorC5963t = AbstractC5964u.f26784a;
            this.mDelegate = new LayoutInflaterFactory2C5937f0(getContext(), getWindow(), this, this);
        }
        return this.mDelegate;
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        getDelegate().mo13590d();
    }

    @Override // p039c.DialogC1251m, android.app.Dialog
    public void onCreate(Bundle bundle) {
        getDelegate().mo13589c();
        super.onCreate(bundle);
        getDelegate().mo13591f();
    }

    @Override // p039c.DialogC1251m, android.app.Dialog
    public void onStop() {
        super.onStop();
        getDelegate().mo13593h();
    }

    @Override // p228j.InterfaceC5958q
    public void onSupportActionModeFinished(AbstractC9604b abstractC9604b) {
    }

    @Override // p228j.InterfaceC5958q
    public void onSupportActionModeStarted(AbstractC9604b abstractC9604b) {
    }

    @Override // p228j.InterfaceC5958q
    public AbstractC9604b onWindowStartingSupportActionMode(InterfaceC9603a interfaceC9603a) {
        return null;
    }

    @Override // p039c.DialogC1251m, android.app.Dialog
    public void setContentView(int i11) {
        m13610b();
        getDelegate().mo13595k(i11);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        getDelegate().mo13598n(charSequence);
    }

    public boolean superDispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean supportRequestWindowFeature(int i11) {
        return getDelegate().mo13594j(i11);
    }

    @Override // p039c.DialogC1251m, android.app.Dialog
    public void setContentView(View view) {
        m13610b();
        getDelegate().mo13596l(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i11) {
        super.setTitle(i11);
        getDelegate().mo13598n(getContext().getString(i11));
    }

    @Override // p039c.DialogC1251m, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m13610b();
        getDelegate().mo13597m(view, layoutParams);
    }
}
