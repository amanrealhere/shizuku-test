package com.samsung.android.aidrawing.databinding;

import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import p210i4.AbstractC5638l;
import p210i4.InterfaceC5630d;

/* JADX INFO: loaded from: classes.dex */
public abstract class RootLayoutBinding extends AbstractC5638l {

    /* JADX INFO: renamed from: n2 */
    public static final /* synthetic */ int f8887n2 = 0;

    /* JADX INFO: renamed from: i2 */
    public final ConstraintLayout f8888i2;

    /* JADX INFO: renamed from: j2 */
    public final AiDrawingBodyLayoutBinding f8889j2;

    /* JADX INFO: renamed from: k2 */
    public final AiDrawingDebugCapsuleLayoutBinding f8890k2;

    /* JADX INFO: renamed from: l2 */
    public final LinearLayout f8891l2;

    /* JADX INFO: renamed from: m2 */
    public final AiDrawingToolbarLayoutBinding f8892m2;

    public RootLayoutBinding(InterfaceC5630d interfaceC5630d, View view, ConstraintLayout constraintLayout, AiDrawingBodyLayoutBinding aiDrawingBodyLayoutBinding, AiDrawingDebugCapsuleLayoutBinding aiDrawingDebugCapsuleLayoutBinding, LinearLayout linearLayout, AiDrawingToolbarLayoutBinding aiDrawingToolbarLayoutBinding) {
        super(interfaceC5630d, view, 3);
        this.f8888i2 = constraintLayout;
        this.f8889j2 = aiDrawingBodyLayoutBinding;
        this.f8890k2 = aiDrawingDebugCapsuleLayoutBinding;
        this.f8891l2 = linearLayout;
        this.f8892m2 = aiDrawingToolbarLayoutBinding;
    }
}
