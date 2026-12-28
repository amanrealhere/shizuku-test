package p050cb;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.fragment.app.C0468m0;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.internal.CheckableImageButton;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import kotlin.jvm.internal.AbstractC6405j;
import p083d4.C3861b;
import p111e4.C4179e;
import p368p6.AbstractC8175a;
import p474u9.AbstractC10276u6;

/* JADX INFO: renamed from: cb.b */
/* JADX INFO: loaded from: classes.dex */
public final class C1617b extends C3861b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6553a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f6554b;

    public /* synthetic */ C1617b(int i11, Object obj) {
        this.f6553a = i11;
        this.f6554b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    @Override // p083d4.C3861b
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        boolean z9;
        AbstractC8175a abstractC8175a;
        switch (this.f6553a) {
            case 1:
                ViewPager viewPager = (ViewPager) this.f6554b;
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
                AbstractC8175a abstractC8175a2 = viewPager.f3366e;
                if (abstractC8175a2 != null) {
                    z9 = abstractC8175a2.mo14649c() > 1;
                }
                accessibilityEvent.setScrollable(z9);
                if (accessibilityEvent.getEventType() == 4096 && (abstractC8175a = viewPager.f3366e) != null) {
                    accessibilityEvent.setItemCount(abstractC8175a.mo14649c());
                    accessibilityEvent.setFromIndex(viewPager.f3367f);
                    accessibilityEvent.setToIndex(viewPager.f3367f);
                    break;
                }
                break;
            case 2:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                accessibilityEvent.setChecked(((CheckableImageButton) this.f6554b).f7090e);
                break;
            default:
                super.onInitializeAccessibilityEvent(view, accessibilityEvent);
                break;
        }
    }

    @Override // p083d4.C3861b
    public final void onInitializeAccessibilityNodeInfo(View host, C4179e c4179e) {
        switch (this.f6553a) {
            case 0:
                AbstractC6405j.m14278f(host, "host");
                super.onInitializeAccessibilityNodeInfo(host, c4179e);
                Context context = (Context) ((C0468m0) this.f6554b).f1982d;
                AbstractC6405j.m14277e(context, "access$getContext$p(...)");
                boolean z9 = !AbstractC10276u6.m19542a(context);
                AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
                accessibilityNodeInfo.setClickable(z9);
                accessibilityNodeInfo.setLongClickable(true);
                break;
            case 1:
                super.onInitializeAccessibilityNodeInfo(host, c4179e);
                c4179e.m11583f("androidx.viewpager.widget.ViewPager");
                ViewPager viewPager = (ViewPager) this.f6554b;
                AbstractC8175a abstractC8175a = viewPager.f3366e;
                c4179e.m11586i(abstractC8175a != null && abstractC8175a.mo14649c() > 1);
                if (viewPager.canScrollHorizontally(1)) {
                    c4179e.m11579a(SpenSettingSelectionInfo.FIND_TYPE_WEB);
                }
                if (viewPager.canScrollHorizontally(-1)) {
                    c4179e.m11579a(SpenSettingSelectionInfo.FIND_TYPE_PAINTING);
                }
                break;
            default:
                super.onInitializeAccessibilityNodeInfo(host, c4179e);
                CheckableImageButton checkableImageButton = (CheckableImageButton) this.f6554b;
                boolean z11 = checkableImageButton.f7091f;
                AccessibilityNodeInfo accessibilityNodeInfo2 = c4179e.f21294a;
                accessibilityNodeInfo2.setCheckable(z11);
                accessibilityNodeInfo2.setChecked(checkableImageButton.f7090e);
                break;
        }
    }

    @Override // p083d4.C3861b
    public boolean performAccessibilityAction(View view, int i11, Bundle bundle) {
        switch (this.f6553a) {
            case 1:
                ViewPager viewPager = (ViewPager) this.f6554b;
                if (super.performAccessibilityAction(view, i11, bundle)) {
                    return true;
                }
                if (i11 != 4096) {
                    if (i11 == 8192 && viewPager.canScrollHorizontally(-1)) {
                        viewPager.setCurrentItem(viewPager.f3367f - 1);
                        return true;
                    }
                } else if (viewPager.canScrollHorizontally(1)) {
                    viewPager.setCurrentItem(viewPager.f3367f + 1);
                    return true;
                }
                return false;
            default:
                return super.performAccessibilityAction(view, i11, bundle);
        }
    }
}
