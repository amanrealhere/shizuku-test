package p278l5;

import android.graphics.Rect;
import android.text.format.DateUtils;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Calendar;
import p111e4.C4179e;
import p184h4.AbstractC5309a;

/* JADX INFO: renamed from: l5.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6593h0 extends AbstractC5309a {

    /* JADX INFO: renamed from: n */
    public final Rect f28788n;

    /* JADX INFO: renamed from: o */
    public final Calendar f28789o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C6595i0 f28790p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6593h0(C6595i0 c6595i0, C6595i0 c6595i1) {
        super(c6595i1);
        this.f28790p = c6595i0;
        this.f28788n = new Rect();
        this.f28789o = Calendar.getInstance();
    }

    @Override // p184h4.AbstractC5309a
    /* JADX INFO: renamed from: e */
    public final int mo6176e(float f11, float f12) {
        C6595i0 c6595i0 = this.f28790p;
        int iM14657d = c6595i0.m14657d(f11, f12);
        if (iM14657d == Integer.MIN_VALUE || ((c6595i0.f28821W2 && iM14657d < c6595i0.f28795B2) || (c6595i0.f28822X2 && iM14657d > c6595i0.f28796C2))) {
            return Integer.MIN_VALUE;
        }
        int iM14656c = c6595i0.m14656c() + iM14657d;
        if (c6595i0.f28851v2 != 3) {
            return iM14656c;
        }
        int i11 = iM14656c + 6;
        return i11 - (i11 % 7);
    }

    @Override // p184h4.AbstractC5309a
    /* JADX INFO: renamed from: f */
    public final void mo6177f(ArrayList arrayList) {
        C6595i0 c6595i0 = this.f28790p;
        int iM14656c = c6595i0.m14656c();
        for (int i11 = 1; i11 <= 42; i11++) {
            int i12 = i11 - iM14656c;
            if ((c6595i0.f28851v2 != 3 || i11 % 7 == 0) && ((!c6595i0.f28821W2 || i12 >= c6595i0.f28795B2) && (!c6595i0.f28822X2 || i12 <= c6595i0.f28796C2))) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
    }

    @Override // p184h4.AbstractC5309a
    /* JADX INFO: renamed from: j */
    public final boolean mo6178j(int i11, int i12) {
        if (i12 != 16) {
            return false;
        }
        C6595i0 c6595i0 = this.f28790p;
        int iM14656c = i11 - c6595i0.m14656c();
        if ((c6595i0.f28821W2 && iM14656c < c6595i0.f28795B2) || (c6595i0.f28822X2 && iM14656c > c6595i0.f28796C2)) {
            return true;
        }
        if (iM14656c <= 0) {
            Calendar calendar = Calendar.getInstance();
            calendar.clear();
            calendar.set(c6595i0.f28806L, c6595i0.f28801H, 1);
            calendar.add(5, iM14656c - 1);
            c6595i0.m14663l(calendar.get(1), calendar.get(2), calendar.get(5), true);
            return true;
        }
        if (iM14656c > c6595i0.f28794A2) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.clear();
            calendar2.set(c6595i0.f28806L, c6595i0.f28801H, c6595i0.f28794A2);
            calendar2.add(5, iM14656c - c6595i0.f28794A2);
            c6595i0.m14663l(calendar2.get(1), calendar2.get(2), calendar2.get(5), false);
            return true;
        }
        int i13 = c6595i0.f28806L;
        int i14 = c6595i0.f28801H;
        if (c6595i0.f28817T2 != null) {
            c6595i0.playSoundEffect(0);
            c6595i0.f28817T2.m1565m(c6595i0, i13, i14, iM14656c);
        }
        c6595i0.f28816S2.m12771n(c6595i0.m14656c() + iM14656c, 1);
        return true;
    }

    @Override // p184h4.AbstractC5309a
    /* JADX INFO: renamed from: k */
    public final void mo12769k(int i11, AccessibilityEvent accessibilityEvent) {
        C6595i0 c6595i0 = this.f28790p;
        int iM14656c = i11 - c6595i0.m14656c();
        if (accessibilityEvent.getEventType() == 32768) {
            c6595i0.f28823Y2 = iM14656c;
            c6595i0.f28824Z2 = false;
        }
        if (accessibilityEvent.getEventType() == 65536) {
            c6595i0.f28823Y2 = -1;
            c6595i0.f28824Z2 = true;
        }
        if (c6595i0.f28851v2 != 3) {
            accessibilityEvent.setContentDescription(m14651o(iM14656c));
            return;
        }
        int i12 = (((c6595i0.f28852w2 - (c6595i0.f28855z2 - 1)) - 1) + iM14656c) % 7;
        if (i12 == 0) {
            i12 = 7;
        }
        accessibilityEvent.setContentDescription(String.format(c6595i0.getResources().getString(R.string.sesl_date_picker_week_select_content_description), m14651o((iM14656c - i12) + 1), m14651o((7 - i12) + iM14656c)));
    }

    @Override // p184h4.AbstractC5309a
    /* JADX INFO: renamed from: l */
    public final void mo6179l(int i11, C4179e c4179e) {
        AccessibilityNodeInfo accessibilityNodeInfo = c4179e.f21294a;
        C6595i0 c6595i0 = this.f28790p;
        int iM14656c = i11 - c6595i0.m14656c();
        int i12 = c6595i0.f28853x2;
        int i13 = (int) (c6595i0.f28833e.getResources().getDisplayMetrics().density * (-1.0f));
        int i14 = c6595i0.f28808M;
        int i15 = c6595i0.f28813Q / 7;
        int iM14656c2 = c6595i0.m14656c() + (iM14656c - 1);
        int i16 = iM14656c2 / 7;
        int i17 = iM14656c2 % 7;
        int i18 = (i16 * i14) + i13;
        int i19 = c6595i0.f28851v2;
        Rect rect = this.f28788n;
        if (i19 == 3) {
            rect.set(0, i18, c6595i0.f28813Q, i14 + i18);
        } else {
            int i21 = (i17 * i15) + i12;
            rect.set(i21, i18, i15 + i21, i14 + i18);
        }
        if (c6595i0.f28851v2 == 3) {
            int i22 = (((c6595i0.f28852w2 - (c6595i0.f28855z2 - 1)) - 1) + iM14656c) % 7;
            if (i22 == 0) {
                i22 = 7;
            }
            accessibilityNodeInfo.setContentDescription(String.format(c6595i0.getResources().getString(R.string.sesl_date_picker_week_select_content_description), m14651o((iM14656c - i22) + 1), m14651o((7 - i22) + iM14656c)));
        } else {
            accessibilityNodeInfo.setContentDescription(m14651o(iM14656c));
        }
        accessibilityNodeInfo.setBoundsInParent(rect);
        c4179e.m11579a(16);
        accessibilityNodeInfo.setFocusable(true);
        accessibilityNodeInfo.setFocused(c6595i0.f28823Y2 == iM14656c);
        int i23 = c6595i0.f28854y2;
        if (i23 == -1 || iM14656c != i23) {
            return;
        }
        c4179e.m11579a(4);
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(true);
    }

    /* JADX INFO: renamed from: o */
    public final String m14651o(int i11) {
        C6595i0 c6595i0 = this.f28790p;
        int i12 = c6595i0.f28806L;
        int i13 = c6595i0.f28801H;
        Calendar calendar = this.f28789o;
        calendar.set(i12, i13, i11);
        String dateTime = DateUtils.formatDateTime(c6595i0.f28833e, calendar.getTimeInMillis(), 22);
        if (!c6595i0.m14662k(calendar.get(1), calendar.get(2), calendar.get(5))) {
            return dateTime;
        }
        return c6595i0.getResources().getString(R.string.sesl_date_picker_today_content_description) + ArcCommonLog.TAG_COMMA + ((Object) dateTime);
    }
}
