package lb;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import p111e4.C4179e;

/* JADX INFO: renamed from: lb.m */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6680m {

    /* JADX INFO: renamed from: a */
    public final TextInputLayout f29169a;

    /* JADX INFO: renamed from: b */
    public final C6679l f29170b;

    /* JADX INFO: renamed from: c */
    public final Context f29171c;

    /* JADX INFO: renamed from: d */
    public final CheckableImageButton f29172d;

    public AbstractC6680m(C6679l c6679l) {
        this.f29169a = c6679l.f29152a;
        this.f29170b = c6679l;
        this.f29171c = c6679l.getContext();
        this.f29172d = c6679l.f29168s;
    }

    /* JADX INFO: renamed from: a */
    public void mo14763a() {
    }

    /* JADX INFO: renamed from: b */
    public void mo14797b() {
    }

    /* JADX INFO: renamed from: c */
    public int mo14764c() {
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public int mo14765d() {
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public View.OnFocusChangeListener mo14766e() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public View.OnClickListener mo14767f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public View.OnFocusChangeListener mo14768g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public AccessibilityManager.TouchExplorationStateChangeListener mo14776h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public boolean mo14777i(int i11) {
        return true;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo14798j() {
        return this instanceof C6676i;
    }

    /* JADX INFO: renamed from: k */
    public boolean mo14778k() {
        return false;
    }

    /* JADX INFO: renamed from: l */
    public void mo14769l(EditText editText) {
    }

    /* JADX INFO: renamed from: m */
    public void mo14779m(C4179e c4179e) {
    }

    /* JADX INFO: renamed from: n */
    public void mo14780n(AccessibilityEvent accessibilityEvent) {
    }

    /* JADX INFO: renamed from: o */
    public void mo14770o(boolean z9) {
    }

    /* JADX INFO: renamed from: p */
    public final void m14799p() {
        this.f29170b.m14788e(false);
    }

    /* JADX INFO: renamed from: q */
    public void mo14771q() {
    }

    /* JADX INFO: renamed from: r */
    public void mo14772r() {
    }
}
