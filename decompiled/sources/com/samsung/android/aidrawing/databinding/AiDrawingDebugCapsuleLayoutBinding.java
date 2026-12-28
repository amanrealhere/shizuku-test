package com.samsung.android.aidrawing.databinding;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.samsung.android.aidrawing.debug.DebugCapsuleView;
import p210i4.AbstractC5638l;
import p210i4.InterfaceC5630d;

/* JADX INFO: loaded from: classes.dex */
public abstract class AiDrawingDebugCapsuleLayoutBinding extends AbstractC5638l {

    /* JADX INFO: renamed from: i2 */
    public final TextView f8816i2;

    /* JADX INFO: renamed from: j2 */
    public final EditText f8817j2;

    /* JADX INFO: renamed from: k2 */
    public final EditText f8818k2;

    /* JADX INFO: renamed from: l2 */
    public final DebugCapsuleView f8819l2;

    public AiDrawingDebugCapsuleLayoutBinding(InterfaceC5630d interfaceC5630d, View view, TextView textView, EditText editText, EditText editText2, DebugCapsuleView debugCapsuleView) {
        super(interfaceC5630d, view, 0);
        this.f8816i2 = textView;
        this.f8817j2 = editText;
        this.f8818k2 = editText2;
        this.f8819l2 = debugCapsuleView;
    }
}
