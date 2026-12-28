package com.samsung.android.aidrawing.databinding;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.samsung.android.aidrawing.view.RootLayout;
import p210i4.AbstractC5638l;
import p210i4.InterfaceC5630d;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityDrawingBinding extends AbstractC5638l {

    /* JADX INFO: renamed from: m2 */
    public static final /* synthetic */ int f8756m2 = 0;

    /* JADX INFO: renamed from: i2 */
    public final EmptyWindowViewBinding f8757i2;

    /* JADX INFO: renamed from: j2 */
    public final ConstraintLayout f8758j2;

    /* JADX INFO: renamed from: k2 */
    public final FrameLayout f8759k2;

    /* JADX INFO: renamed from: l2 */
    public final RootLayout f8760l2;

    public ActivityDrawingBinding(InterfaceC5630d interfaceC5630d, View view, EmptyWindowViewBinding emptyWindowViewBinding, ConstraintLayout constraintLayout, FrameLayout frameLayout, RootLayout rootLayout) {
        super(interfaceC5630d, view, 0);
        this.f8757i2 = emptyWindowViewBinding;
        this.f8758j2 = constraintLayout;
        this.f8759k2 = frameLayout;
        this.f8760l2 = rootLayout;
    }
}
