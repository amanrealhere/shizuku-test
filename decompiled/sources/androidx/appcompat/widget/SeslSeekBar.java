package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.samsung.android.app.smartcapture.R;
import p491v.AbstractC10564n2;
import p491v.InterfaceC10520e3;
import p491v.InterfaceC10525f3;

/* JADX INFO: loaded from: classes.dex */
public class SeslSeekBar extends AbstractC10564n2 {

    /* JADX INFO: renamed from: e4 */
    public int f1097e4;

    /* JADX INFO: renamed from: f4 */
    public InterfaceC10520e3 f1098f4;

    public SeslSeekBar(Context context) {
        this(context, null);
    }

    @Override // p491v.AbstractC10564n2
    /* JADX INFO: renamed from: G */
    public final void mo692G() {
        super.mo692G();
        InterfaceC10520e3 interfaceC10520e3 = this.f1098f4;
        if (interfaceC10520e3 != null) {
            interfaceC10520e3.mo5108e(this);
        }
    }

    @Override // p491v.AbstractC10564n2, androidx.appcompat.widget.SeslProgressBar, android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @Override // p491v.AbstractC10564n2, androidx.appcompat.widget.SeslProgressBar
    /* JADX INFO: renamed from: m */
    public final void mo680m(int i11, float f11, boolean z9) {
        super.mo680m(i11, f11, z9);
        if (!this.f42215b4) {
            InterfaceC10520e3 interfaceC10520e3 = this.f1098f4;
            if (interfaceC10520e3 != null) {
                interfaceC10520e3.mo5109h(this, i11, z9);
                return;
            }
            return;
        }
        int iRound = Math.round(i11 / 1000.0f);
        if (this.f1097e4 != iRound) {
            this.f1097e4 = iRound;
            InterfaceC10520e3 interfaceC10520e4 = this.f1098f4;
            if (interfaceC10520e4 != null) {
                interfaceC10520e4.mo5109h(this, iRound, z9);
            }
        }
    }

    @Override // p491v.AbstractC10564n2, androidx.appcompat.widget.SeslProgressBar, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z9;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        synchronized (this) {
            z9 = this.f1039C2;
        }
        if (z9 || !isEnabled()) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
    }

    public void setOnSeekBarChangeListener(InterfaceC10520e3 interfaceC10520e3) {
        this.f1098f4 = interfaceC10520e3;
    }

    public void setOnSeekBarHoverListener(InterfaceC10525f3 interfaceC10525f3) {
    }

    public SeslSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarStyle);
    }

    public SeslSeekBar(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeslSeekBar(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
    }
}
