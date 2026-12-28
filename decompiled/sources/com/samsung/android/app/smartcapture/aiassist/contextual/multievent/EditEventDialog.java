package com.samsung.android.app.smartcapture.aiassist.contextual.multievent;

import android.content.Context;
import android.text.format.DateUtils;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.picker.widget.SeslDatePicker;
import androidx.picker.widget.SeslTimePicker;
import com.samsung.android.scs.p069ai.sdkcommon.text.TextConst;
import com.sec.spac.core.data.local.p075db.dao.C3361v;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import p545x9.AbstractC11664aa;
import p566xx.AbstractC12165o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/multievent/EditEventDialog;", "", "Expanded", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class EditEventDialog {

    /* JADX INFO: renamed from: o */
    public static final /* synthetic */ int f10268o = 0;

    /* JADX INFO: renamed from: a */
    public final Context f10269a;

    /* JADX INFO: renamed from: b */
    public final EditableEvent f10270b;

    /* JADX INFO: renamed from: c */
    public final C3361v f10271c;

    /* JADX INFO: renamed from: d */
    public final EditableEvent f10272d;

    /* JADX INFO: renamed from: e */
    public final ZoneId f10273e;

    /* JADX INFO: renamed from: f */
    public boolean f10274f;

    /* JADX INFO: renamed from: g */
    public LocalTime f10275g;

    /* JADX INFO: renamed from: h */
    public LocalTime f10276h;

    /* JADX INFO: renamed from: i */
    public SeslDatePicker f10277i;

    /* JADX INFO: renamed from: j */
    public SeslTimePicker f10278j;

    /* JADX INFO: renamed from: k */
    public View f10279k;

    /* JADX INFO: renamed from: l */
    public Expanded f10280l;

    /* JADX INFO: renamed from: m */
    public int f10281m;

    /* JADX INFO: renamed from: n */
    public boolean f10282n;

    @Metadata(m14255d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/multievent/EditEventDialog$Companion;", "", "<init>", "()V", "MINUTE_MILLIS", "", "HOUR_MILLIS", "IME_HIDE_TIMEOUT_MILLIS", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/multievent/EditEventDialog$Expanded;", "", "NONE", TextConst.DATE_TIME_UNIT_DATE, TextConst.DATE_TIME_UNIT_TIME, "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Expanded {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Expanded[] $VALUES;
        public static final Expanded DATE;
        public static final Expanded NONE;
        public static final Expanded TIME;

        static {
            Expanded expanded = new Expanded("NONE", 0);
            NONE = expanded;
            Expanded expanded2 = new Expanded(TextConst.DATE_TIME_UNIT_DATE, 1);
            DATE = expanded2;
            Expanded expanded3 = new Expanded(TextConst.DATE_TIME_UNIT_TIME, 2);
            TIME = expanded3;
            Expanded[] expandedArr = {expanded, expanded2, expanded3};
            $VALUES = expandedArr;
            $ENTRIES = AbstractC11664aa.m20951a(expandedArr);
        }

        public static Expanded valueOf(String str) {
            return (Expanded) Enum.valueOf(Expanded.class, str);
        }

        public static Expanded[] values() {
            return (Expanded[]) $VALUES.clone();
        }
    }

    static {
        new Companion(0);
    }

    public EditEventDialog(Context context, EditableEvent original, C3361v c3361v) {
        AbstractC6405j.m14278f(original, "original");
        this.f10269a = context;
        this.f10270b = original;
        this.f10271c = c3361v;
        EditableEvent editableEventCopy$default = EditableEvent.copy$default(original, null, null, null, 0L, 0L, false, false, 127, null);
        this.f10272d = editableEventCopy$default;
        this.f10273e = ZoneId.systemDefault();
        this.f10280l = Expanded.NONE;
        this.f10281m = 1;
        if (editableEventCopy$default.getAllDay()) {
            return;
        }
        this.f10275g = m5570h(editableEventCopy$default.getStartMillis()).toLocalTime();
        this.f10276h = m5570h(editableEventCopy$default.getEndMillis()).toLocalTime();
    }

    /* JADX INFO: renamed from: d */
    public static final void m5563d(InputMethodManager inputMethodManager, EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1, EditText editText, EditText editText2, EditEventDialog editEventDialog, int i11, boolean z9) {
        View decorView;
        Window window = editEventDialog$show$dialog$1.getWindow();
        inputMethodManager.hideSoftInputFromWindow((window == null || (decorView = window.getDecorView()) == null) ? null : decorView.getWindowToken(), 0);
        editText.clearFocus();
        editText2.clearFocus();
        Expanded expanded = z9 ? Expanded.DATE : Expanded.TIME;
        if (editEventDialog.f10280l == expanded && editEventDialog.f10281m == i11) {
            editEventDialog.m5566a(Expanded.NONE);
            return;
        }
        editEventDialog.f10281m = i11;
        editEventDialog.m5566a(expanded);
        editEventDialog.m5569g();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX INFO: renamed from: e */
    public static final void m5564e(EditText editText, EditText editText2, EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1, EditEventDialog editEventDialog) {
        boolean z9;
        String string;
        Button buttonM13641c = editEventDialog$show$dialog$1.m13641c(-1);
        if (buttonM13641c != null) {
            String string2 = AbstractC12165o.m21669X(editText.getText().toString()).toString();
            EditableEvent editableEvent = editEventDialog.f10270b;
            EditableEvent editableEvent2 = editEventDialog.f10272d;
            if (AbstractC6405j.m14274b(string2, AbstractC12165o.m21669X(editableEvent.getTitle()).toString())) {
                String string3 = AbstractC12165o.m21669X(editText2.getText().toString()).toString();
                String str = null;
                if (string3.length() == 0) {
                    string3 = null;
                }
                String location = editableEvent.getLocation();
                if (location != null && (string = AbstractC12165o.m21669X(location).toString()) != null && string.length() != 0) {
                    str = string;
                }
                if (AbstractC6405j.m14274b(string3, str) && editableEvent2.getStartMillis() / 60000 == editableEvent.getStartMillis() / 60000 && editableEvent2.getEndMillis() / 60000 == editableEvent.getEndMillis() / 60000 && editableEvent2.getAllDay() == editableEvent.getAllDay()) {
                    z9 = false;
                } else {
                    z9 = true;
                }
            } else {
                z9 = true;
            }
            buttonM13641c.setEnabled(z9);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m5565f(EditText editText, EditText editText2, TextView textView, TextView textView2, TextView textView3, TextView textView4, EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1, EditEventDialog editEventDialog) {
        Context context = editEventDialog.f10269a;
        EditableEvent editableEvent = editEventDialog.f10272d;
        textView.setText(DateUtils.formatDateTime(context, editableEvent.getStartMillis(), 524306));
        Context context2 = editEventDialog.f10269a;
        textView2.setText(DateUtils.formatDateTime(context2, editableEvent.getEndMillis(), 524306));
        if (editableEvent.getAllDay()) {
            textView3.setVisibility(8);
            textView4.setVisibility(8);
        } else {
            textView3.setVisibility(0);
            textView4.setVisibility(0);
            textView3.setText(DateUtils.formatDateTime(context2, editableEvent.getStartMillis(), 1));
            textView4.setText(DateUtils.formatDateTime(context2, editableEvent.getEndMillis(), 1));
        }
        editEventDialog.m5569g();
        m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog);
    }

    /* JADX INFO: renamed from: a */
    public final void m5566a(Expanded expanded) {
        this.f10280l = expanded;
        View view = this.f10279k;
        if (view == null) {
            AbstractC6405j.m14283k("pickerContainer");
            throw null;
        }
        view.setVisibility(expanded == Expanded.NONE ? 8 : 0);
        SeslDatePicker seslDatePicker = this.f10277i;
        if (seslDatePicker == null) {
            AbstractC6405j.m14283k("datePicker");
            throw null;
        }
        seslDatePicker.setVisibility(expanded == Expanded.DATE ? 0 : 8);
        SeslTimePicker seslTimePicker = this.f10278j;
        if (seslTimePicker == null) {
            AbstractC6405j.m14283k("timePicker");
            throw null;
        }
        Expanded expanded2 = Expanded.TIME;
        seslTimePicker.setVisibility(expanded == expanded2 ? 0 : 8);
        if (expanded == expanded2) {
            int i11 = this.f10281m;
            EditableEvent editableEvent = this.f10272d;
            LocalDateTime localDateTimeM5570h = m5570h(i11 == 2 ? editableEvent.getEndMillis() : editableEvent.getStartMillis());
            SeslTimePicker seslTimePicker2 = this.f10278j;
            if (seslTimePicker2 != null) {
                seslTimePicker2.set5MinuteInterval(localDateTimeM5570h.getMinute() % 5 == 0);
            } else {
                AbstractC6405j.m14283k("timePicker");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5567b(LocalDateTime localDateTime) {
        long epochMilli = localDateTime.atZone(this.f10273e).toInstant().toEpochMilli();
        EditableEvent editableEvent = this.f10272d;
        editableEvent.setEndMillis(epochMilli);
        if (editableEvent.getEndMillis() < editableEvent.getStartMillis()) {
            editableEvent.setStartMillis(editableEvent.getEndMillis() - 3600000);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5568c(LocalDateTime localDateTime) {
        EditableEvent editableEvent = this.f10272d;
        long endMillis = editableEvent.getEndMillis() - editableEvent.getStartMillis();
        if (endMillis <= 0) {
            endMillis = 3600000;
        }
        editableEvent.setStartMillis(localDateTime.atZone(this.f10273e).toInstant().toEpochMilli());
        if (!this.f10274f || editableEvent.getStartMillis() >= editableEvent.getEndMillis()) {
            editableEvent.setEndMillis(editableEvent.getStartMillis() + endMillis);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m5569g() {
        this.f10282n = true;
        EditableEvent editableEvent = this.f10272d;
        LocalDateTime localDateTimeM5570h = m5570h(editableEvent.getStartMillis());
        LocalDateTime localDateTimeM5570h2 = m5570h(editableEvent.getEndMillis());
        Iterator it = AbstractC7333p.m15780j(Integer.valueOf(this.f10281m == 1 ? 2 : 1), Integer.valueOf(this.f10281m)).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            LocalDateTime localDateTime = iIntValue == 1 ? localDateTimeM5570h : localDateTimeM5570h2;
            SeslDatePicker seslDatePicker = this.f10277i;
            if (seslDatePicker == null) {
                AbstractC6405j.m14283k("datePicker");
                throw null;
            }
            seslDatePicker.setDateMode(iIntValue);
            SeslDatePicker seslDatePicker2 = this.f10277i;
            if (seslDatePicker2 == null) {
                AbstractC6405j.m14283k("datePicker");
                throw null;
            }
            seslDatePicker2.m1568q(localDateTime.getYear(), localDateTime.getMonthValue() - 1, localDateTime.getDayOfMonth());
        }
        if (this.f10281m == 2) {
            localDateTimeM5570h = localDateTimeM5570h2;
        }
        SeslTimePicker seslTimePicker = this.f10278j;
        if (seslTimePicker == null) {
            AbstractC6405j.m14283k("timePicker");
            throw null;
        }
        if (seslTimePicker.getHour() != localDateTimeM5570h.getHour()) {
            SeslTimePicker seslTimePicker2 = this.f10278j;
            if (seslTimePicker2 == null) {
                AbstractC6405j.m14283k("timePicker");
                throw null;
            }
            seslTimePicker2.setHour(localDateTimeM5570h.getHour());
        }
        SeslTimePicker seslTimePicker3 = this.f10278j;
        if (seslTimePicker3 == null) {
            AbstractC6405j.m14283k("timePicker");
            throw null;
        }
        if (seslTimePicker3.getMinute() != localDateTimeM5570h.getMinute()) {
            SeslTimePicker seslTimePicker4 = this.f10278j;
            if (seslTimePicker4 == null) {
                AbstractC6405j.m14283k("timePicker");
                throw null;
            }
            seslTimePicker4.setMinute(localDateTimeM5570h.getMinute());
        }
        this.f10282n = false;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.time.LocalDateTime] */
    /* JADX INFO: renamed from: h */
    public final LocalDateTime m5570h(long j11) {
        ?? localDateTime = Instant.ofEpochMilli(j11).atZone(this.f10273e).toLocalDateTime();
        AbstractC6405j.m14277e(localDateTime, "toLocalDateTime(...)");
        return localDateTime;
    }
}
