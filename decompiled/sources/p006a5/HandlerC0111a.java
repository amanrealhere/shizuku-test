package p006a5;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.picker.widget.SeslDatePicker;
import androidx.preference.PreferenceScreen;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.app.smartcapture.R;
import java.util.ArrayList;
import java.util.Calendar;
import p004a3.C0080h;
import p303m5.AbstractC7191v;
import p491v.AbstractC10497a4;
import p578y9.AbstractC12522mb;
import p578y9.AbstractC12685vc;

/* JADX INFO: renamed from: a5.a */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC0111a extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f290a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f291b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HandlerC0111a(Object obj, Looper looper, int i11) {
        super(looper);
        this.f290a = i11;
        this.f291b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        C0080h[] c0080hArr;
        switch (this.f290a) {
            case 0:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                C0113c c0113c = (C0113c) this.f291b;
                while (true) {
                    synchronized (c0113c.f299b) {
                        try {
                            size = c0113c.f301d.size();
                            if (size <= 0) {
                                return;
                            }
                            c0080hArr = new C0080h[size];
                            c0113c.f301d.toArray(c0080hArr);
                            c0113c.f301d.clear();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    for (int i11 = 0; i11 < size; i11++) {
                        C0080h c0080h = c0080hArr[i11];
                        int size2 = ((ArrayList) c0080h.f203c).size();
                        for (int i12 = 0; i12 < size2; i12++) {
                            C0112b c0112b = (C0112b) ((ArrayList) c0080h.f203c).get(i12);
                            if (!c0112b.f295d) {
                                c0112b.f293b.onReceive(c0113c.f298a, (Intent) c0080h.f202b);
                            }
                        }
                    }
                }
                break;
            case 1:
                SeslDatePicker seslDatePicker = (SeslDatePicker) this.f291b;
                Calendar calendar = seslDatePicker.f2360j2;
                ImageButton imageButton = seslDatePicker.f2339W2;
                ImageButton imageButton2 = seslDatePicker.f2338V2;
                TextView textView = seslDatePicker.f2327M2;
                super.handleMessage(message);
                int i13 = message.what;
                if (i13 == 1000) {
                    if (calendar.get(1) > seslDatePicker.getMaxYear() || calendar.get(1) < seslDatePicker.getMinYear()) {
                        return;
                    }
                    String strM1552a = SeslDatePicker.m1552a(seslDatePicker, calendar);
                    textView.setText(strM1552a);
                    if (!SeslDatePicker.m1552a(seslDatePicker, calendar).equals(SeslDatePicker.m1552a(seslDatePicker, seslDatePicker.f2337V1))) {
                        seslDatePicker.f2323K2.announceForAccessibility(textView.getText());
                    }
                    String string = seslDatePicker.f2345b.getString(seslDatePicker.f2365n2 == 0 ? R.string.sesl_date_picker_switch_to_month_day_year_view_description : R.string.sesl_date_picker_switch_to_calendar_description);
                    if (seslDatePicker.f2331Q) {
                        textView.setContentDescription(strM1552a);
                        return;
                    }
                    textView.setContentDescription(strM1552a + ArcCommonLog.TAG_COMMA + string);
                    return;
                }
                if (i13 != 1001) {
                    return;
                }
                if (seslDatePicker.f2365n2 == 1) {
                    SeslDatePicker.m1555d(seslDatePicker, 0.0f, false);
                    SeslDatePicker.m1556e(seslDatePicker, 0.0f, false);
                    imageButton2.setImportantForAccessibility(2);
                    imageButton.setImportantForAccessibility(2);
                    textView.sendAccessibilityEvent(8);
                    return;
                }
                int iM22200a = AbstractC12685vc.m22200a();
                if (iM22200a != -1) {
                    AbstractC12522mb.m22035f(imageButton2, iM22200a);
                    AbstractC12522mb.m22035f(imageButton, iM22200a);
                }
                AbstractC10497a4.m19792a(imageButton2, seslDatePicker.getResources().getString(R.string.sesl_date_picker_decrement_month));
                AbstractC10497a4.m19792a(imageButton, seslDatePicker.getResources().getString(R.string.sesl_date_picker_increment_month));
                imageButton2.setImportantForAccessibility(1);
                imageButton.setImportantForAccessibility(1);
                int i14 = seslDatePicker.f2316E2;
                if (i14 > 0 && i14 < seslDatePicker.f2317F2 - 1) {
                    SeslDatePicker.m1555d(seslDatePicker, 1.0f, true);
                    SeslDatePicker.m1556e(seslDatePicker, 1.0f, true);
                    return;
                }
                int i15 = seslDatePicker.f2317F2;
                if (i15 == 1) {
                    SeslDatePicker.m1555d(seslDatePicker, 0.4f, false);
                    SeslDatePicker.m1556e(seslDatePicker, 0.4f, false);
                    seslDatePicker.m1566n();
                    return;
                } else if (i14 == 0) {
                    SeslDatePicker.m1555d(seslDatePicker, 0.4f, false);
                    SeslDatePicker.m1556e(seslDatePicker, 1.0f, true);
                    seslDatePicker.m1566n();
                    return;
                } else {
                    if (i14 == i15 - 1) {
                        SeslDatePicker.m1555d(seslDatePicker, 1.0f, true);
                        SeslDatePicker.m1556e(seslDatePicker, 0.4f, false);
                        seslDatePicker.m1566n();
                        return;
                    }
                    return;
                }
            default:
                if (message.what != 1) {
                    return;
                }
                AbstractC7191v abstractC7191v = (AbstractC7191v) this.f291b;
                PreferenceScreen preferenceScreen = abstractC7191v.f30530b.f30460g;
                if (preferenceScreen != null) {
                    abstractC7191v.f30531c.setAdapter(abstractC7191v.mo5029g(preferenceScreen));
                    preferenceScreen.mo1652m();
                    return;
                }
                return;
        }
    }
}
