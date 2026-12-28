package p386q4;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;
import p336o4.AbstractC7799f;

/* JADX INFO: renamed from: q4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C8513h extends AbstractC7799f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36085a = 0;

    /* JADX INFO: renamed from: b */
    public final WeakReference f36086b;

    public C8513h(EditText editText) {
        this.f36086b = new WeakReference(editText);
    }

    @Override // p336o4.AbstractC7799f
    /* JADX INFO: renamed from: a */
    public void mo16530a() {
        switch (this.f36085a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.f36086b.get();
                if (switchCompat != null) {
                    switchCompat.m702d();
                }
                break;
        }
    }

    @Override // p336o4.AbstractC7799f
    /* JADX INFO: renamed from: b */
    public final void mo16531b() {
        switch (this.f36085a) {
            case 0:
                C8514i.m17616a((EditText) this.f36086b.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) this.f36086b.get();
                if (switchCompat != null) {
                    switchCompat.m702d();
                }
                break;
        }
    }

    public C8513h(SwitchCompat switchCompat) {
        this.f36086b = new WeakReference(switchCompat);
    }
}
