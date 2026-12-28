package lb;

import com.google.android.material.internal.CheckableImageButton;
import p522w9.AbstractC11340ud;

/* JADX INFO: renamed from: lb.e */
/* JADX INFO: loaded from: classes.dex */
public final class C6672e extends AbstractC6680m {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f29126e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6672e(C6679l c6679l, int i11) {
        super(c6679l);
        this.f29126e = i11;
    }

    @Override // lb.AbstractC6680m
    /* JADX INFO: renamed from: q */
    public void mo14771q() {
        switch (this.f29126e) {
            case 0:
                C6679l c6679l = this.f29170b;
                c6679l.f29160j2 = null;
                CheckableImageButton checkableImageButton = c6679l.f29168s;
                checkableImageButton.setOnLongClickListener(null);
                AbstractC11340ud.m20586d(checkableImageButton, null);
                break;
        }
    }
}
