package com.samsung.android.app.smartcapture.aiassist.contextual.multievent;

import af.DialogInterfaceOnDismissListenerC0250h;
import af.DialogInterfaceOnShowListenerC0249g;
import af.ViewOnClickListenerC0248f;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.format.DateFormat;
import android.text.format.DateUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.lifecycle.AbstractC0568v0;
import androidx.picker.widget.SeslDatePicker;
import androidx.picker.widget.SeslDatePickerSpinnerLayout;
import androidx.picker.widget.SeslTimePicker;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.AddEventDialogStyle;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$dialog$1;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditableEvent;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.MultiAddEventActivity;
import com.samsung.android.app.smartcapture.baseutil.log.Logger;
import com.samsung.android.app.smartcapture.baseutil.log.LoggerBase;
import com.sec.spac.core.data.local.p075db.dao.C3361v;
import gd.C5130a;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;
import mu.AbstractC7333p;
import mu.C7339v;
import p005a4.C0099k;
import p013ah.DialogInterfaceOnClickListenerC0256a;
import p021ay.AbstractC0878d0;
import p200hv.C5478g;
import p228j.AbstractActivityC5956p;
import p228j.C5936f;
import p228j.C5942i;
import p228j.DialogInterfaceC5952n;
import p566xx.AbstractC12165o;
import p610zc.C13107k;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/multievent/MultiAddEventActivity;", "Lj/p;", "<init>", "()V", "Companion", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
public final class MultiAddEventActivity extends AbstractActivityC5956p {

    /* JADX INFO: renamed from: A2 */
    public static final Companion f10294A2 = new Companion(0);

    /* JADX INFO: renamed from: s2 */
    public final LoggerBase f10295s2;

    /* JADX INFO: renamed from: t2 */
    public final ArrayList f10296t2;

    /* JADX INFO: renamed from: u2 */
    public DialogInterfaceC5952n f10297u2;

    /* JADX INFO: renamed from: v2 */
    public EditEventDialog$show$dialog$1 f10298v2;

    /* JADX INFO: renamed from: w2 */
    public LinearLayout f10299w2;

    /* JADX INFO: renamed from: x2 */
    public boolean f10300x2;

    /* JADX INFO: renamed from: y2 */
    public boolean f10301y2;

    /* JADX INFO: renamed from: z2 */
    public int f10302z2;

    @Metadata(m14255d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/smartcapture/aiassist/contextual/multievent/MultiAddEventActivity$Companion;", "", "<init>", "()V", "", "EXTRA_EVENTS", "Ljava/lang/String;", "", "REQUEST_CODE", "I", "aiassist_aiRelease"}, m14257k = 1, m14258mv = {2, 2, 0}, m14260xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i11) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static void m5581a(Context context, List list) {
            Intent intentAddFlags = new Intent(context, (Class<?>) MultiAddEventActivity.class).addFlags(268435456);
            EditableEvent.INSTANCE.getClass();
            String strM22577j = new C13107k().m22577j(list);
            AbstractC6405j.m14277e(strM22577j, "toJson(...)");
            context.startActivity(intentAddFlags.putExtra("extra_events", strM22577j));
        }

        private Companion() {
        }
    }

    public MultiAddEventActivity() {
        Logger.f13199a.getClass();
        this.f10295s2 = Logger.Companion.m6513b("MultiAddEventActivity");
        this.f10296t2 = new ArrayList();
    }

    /* JADX INFO: renamed from: D */
    public final void m5576D(final int i11) {
        View childAt;
        LinearLayout linearLayout = this.f10299w2;
        if (linearLayout == null || (childAt = linearLayout.getChildAt(i11)) == null) {
            return;
        }
        ArrayList arrayList = this.f10296t2;
        EditableEvent editableEvent = (EditableEvent) arrayList.get(i11);
        CheckBox checkBox = (CheckBox) childAt.findViewById(R.id.eventCheck);
        View viewFindViewById = childAt.findViewById(R.id.eventTextArea);
        View viewFindViewById2 = childAt.findViewById(R.id.eventEdit);
        TextView textView = (TextView) childAt.findViewById(R.id.eventPlace);
        TextView textView2 = (TextView) childAt.findViewById(R.id.eventTitle);
        String title = editableEvent.getTitle();
        if (AbstractC12165o.m21648C(title)) {
            title = getString(R.string.multi_add_event_no_title);
            AbstractC6405j.m14277e(title, "getString(...)");
        }
        textView2.setText(title);
        ((TextView) childAt.findViewById(R.id.eventTime)).setText(DateUtils.formatDateTime(this, editableEvent.getStartMillis(), !editableEvent.getAllDay() ? 65553 : 65552));
        String location = editableEvent.getLocation();
        final int i12 = 0;
        if (location == null || AbstractC12165o.m21648C(location)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(editableEvent.getLocation());
        }
        int size = arrayList.size();
        final int i13 = 1;
        boolean z9 = size > 1;
        checkBox.setVisibility(z9 ? 0 : 8);
        checkBox.setChecked(editableEvent.getSelected());
        viewFindViewById2.setVisibility(editableEvent.getSelected() ? 0 : 8);
        if (z9) {
            checkBox.setOnClickListener(new View.OnClickListener(this) { // from class: vg.d

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ MultiAddEventActivity f42926b;

                {
                    this.f42926b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i14;
                    int i15 = i12;
                    int i16 = i11;
                    MultiAddEventActivity multiAddEventActivity = this.f42926b;
                    switch (i15) {
                        case 0:
                            MultiAddEventActivity.Companion companion = MultiAddEventActivity.f10294A2;
                            multiAddEventActivity.m5579G(i16);
                            return;
                        case 1:
                            MultiAddEventActivity.Companion companion2 = MultiAddEventActivity.f10294A2;
                            multiAddEventActivity.m5579G(i16);
                            return;
                        default:
                            MultiAddEventActivity.Companion companion3 = MultiAddEventActivity.f10294A2;
                            final EditEventDialog editEventDialog = new EditEventDialog(multiAddEventActivity, (EditableEvent) multiAddEventActivity.f10296t2.get(i16), new C3361v(i16, 2, multiAddEventActivity));
                            View viewInflate = LayoutInflater.from(multiAddEventActivity).inflate(R.layout.ai_select_add_event_edit, (ViewGroup) null);
                            final EditText editText = (EditText) viewInflate.findViewById(R.id.editTitle);
                            SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(R.id.allDaySwitch);
                            final TextView textView3 = (TextView) viewInflate.findViewById(R.id.startDate);
                            final TextView textView4 = (TextView) viewInflate.findViewById(R.id.startTime);
                            final TextView textView5 = (TextView) viewInflate.findViewById(R.id.endDate);
                            final TextView textView6 = (TextView) viewInflate.findViewById(R.id.endTime);
                            final EditText editText2 = (EditText) viewInflate.findViewById(R.id.editLocation);
                            View viewFindViewById3 = viewInflate.findViewById(R.id.pickerContainer);
                            AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
                            editEventDialog.f10279k = viewFindViewById3;
                            View viewFindViewById4 = viewInflate.findViewById(R.id.datePicker);
                            AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
                            editEventDialog.f10277i = (SeslDatePicker) viewFindViewById4;
                            View viewFindViewById5 = viewInflate.findViewById(R.id.timePicker);
                            AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
                            editEventDialog.f10278j = (SeslTimePicker) viewFindViewById5;
                            EditableEvent editableEvent2 = editEventDialog.f10272d;
                            editText.setText(editableEvent2.getTitle());
                            String location2 = editableEvent2.getLocation();
                            if (location2 == null) {
                                location2 = "";
                            }
                            editText2.setText(location2);
                            switchCompat.setChecked(editableEvent2.getAllDay());
                            Object systemService = multiAddEventActivity.getSystemService("input_method");
                            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                            final EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1 = new EditEventDialog$show$dialog$1(editEventDialog, inputMethodManager, new ContextThemeWrapper(multiAddEventActivity, R.style.SeslDialogTheme));
                            C5942i c5942i = editEventDialog$show$dialog$1.f26732a;
                            c5942i.f26691g = viewInflate;
                            c5942i.f26692h = false;
                            editEventDialog$show$dialog$1.setCanceledOnTouchOutside(true);
                            c5942i.m13614d(-2, multiAddEventActivity.getString(R.string.cancel), new DialogInterfaceOnClickListenerC0256a(6));
                            c5942i.m13614d(-1, multiAddEventActivity.getString(R.string.multi_add_event_done), new DialogInterface.OnClickListener() { // from class: vg.a
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i17) {
                                    int i18 = EditEventDialog.f10268o;
                                    if (editEventDialog$show$dialog$1.f10293s) {
                                        return;
                                    }
                                    EditEventDialog editEventDialog2 = editEventDialog;
                                    EditableEvent editableEvent3 = editEventDialog2.f10272d;
                                    editableEvent3.setTitle(AbstractC12165o.m21669X(editText.getText().toString()).toString());
                                    String string = AbstractC12165o.m21669X(editText2.getText().toString()).toString();
                                    if (string.length() == 0) {
                                        string = null;
                                    }
                                    editableEvent3.setLocation(string);
                                    editEventDialog2.f10271c.invoke(editableEvent3);
                                }
                            });
                            editText.addTextChangedListener(new TextWatcher() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$$inlined$doAfterTextChanged$1
                                @Override // android.text.TextWatcher
                                public final void afterTextChanged(Editable editable) {
                                    EditEventDialog editEventDialog2 = editEventDialog;
                                    EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog2);
                                }

                                @Override // android.text.TextWatcher
                                public final void beforeTextChanged(CharSequence charSequence, int i17, int i18, int i19) {
                                }

                                @Override // android.text.TextWatcher
                                public final void onTextChanged(CharSequence charSequence, int i17, int i18, int i19) {
                                }
                            });
                            editText2.addTextChangedListener(new TextWatcher() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$$inlined$doAfterTextChanged$2
                                @Override // android.text.TextWatcher
                                public final void afterTextChanged(Editable editable) {
                                    EditEventDialog editEventDialog2 = editEventDialog;
                                    EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog2);
                                }

                                @Override // android.text.TextWatcher
                                public final void beforeTextChanged(CharSequence charSequence, int i17, int i18, int i19) {
                                }

                                @Override // android.text.TextWatcher
                                public final void onTextChanged(CharSequence charSequence, int i17, int i18, int i19) {
                                }
                            });
                            LocalDateTime localDateTimeM5570h = editEventDialog.m5570h(editableEvent2.getStartMillis());
                            SeslDatePicker seslDatePicker = editEventDialog.f10277i;
                            if (seslDatePicker == null) {
                                AbstractC6405j.m14283k("datePicker");
                                throw null;
                            }
                            int year = localDateTimeM5570h.getYear();
                            int monthValue = localDateTimeM5570h.getMonthValue() - 1;
                            int dayOfMonth = localDateTimeM5570h.getDayOfMonth();
                            C10757b c10757b = new C10757b(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog);
                            Calendar calendar = seslDatePicker.f2363l2;
                            Calendar calendar2 = seslDatePicker.f2362k2;
                            SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = seslDatePicker.f2332Q2;
                            seslDatePicker.f2337V1.set(1, year);
                            seslDatePicker.f2337V1.set(2, monthValue);
                            seslDatePicker.f2337V1.set(5, dayOfMonth);
                            if (seslDatePicker.f2337V1.before(calendar2)) {
                                seslDatePicker.f2337V1 = SeslDatePicker.m1558h(calendar2, seslDatePicker.f2347c);
                            }
                            if (seslDatePicker.f2337V1.after(calendar)) {
                                seslDatePicker.f2337V1 = SeslDatePicker.m1558h(calendar, seslDatePicker.f2347c);
                            }
                            seslDatePicker.f2348c3 = c10757b;
                            seslDatePicker.m1569r(true);
                            seslDatePicker.m1564l();
                            seslDatePickerSpinnerLayout.m1578g(calendar2.getTimeInMillis());
                            seslDatePickerSpinnerLayout.m1577f(calendar.getTimeInMillis());
                            if (seslDatePicker.f2365n2 == 0) {
                                seslDatePickerSpinnerLayout.setVisibility(4);
                                i14 = 0;
                                seslDatePickerSpinnerLayout.setEnabled(false);
                            } else {
                                i14 = 0;
                            }
                            SeslDatePicker.m1557g(seslDatePicker.f2356h2, year, monthValue, dayOfMonth);
                            SeslDatePicker.m1557g(seslDatePicker.f2358i2, year, monthValue, dayOfMonth);
                            SeslDatePicker seslDatePicker2 = editEventDialog.f10277i;
                            if (seslDatePicker2 == null) {
                                AbstractC6405j.m14283k("datePicker");
                                throw null;
                            }
                            seslDatePicker2.setCurrentViewType(i14);
                            SeslTimePicker seslTimePicker = editEventDialog.f10278j;
                            if (seslTimePicker == null) {
                                AbstractC6405j.m14283k("timePicker");
                                throw null;
                            }
                            seslTimePicker.setIs24HourView(Boolean.valueOf(DateFormat.is24HourFormat(multiAddEventActivity)));
                            SeslTimePicker seslTimePicker2 = editEventDialog.f10278j;
                            if (seslTimePicker2 == null) {
                                AbstractC6405j.m14283k("timePicker");
                                throw null;
                            }
                            seslTimePicker2.setOnTimeChangedListener(new C10757b(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog));
                            textView3.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 0));
                            textView5.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 1));
                            textView4.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 2));
                            textView6.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 3));
                            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.a
                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                                    LocalDateTime localDateTimeAtTime;
                                    int i17 = EditEventDialog.f10268o;
                                    AbstractC6405j.m14278f(compoundButton, "<unused var>");
                                    EditEventDialog editEventDialog2 = editEventDialog;
                                    if (z11 == editEventDialog2.f10272d.getAllDay()) {
                                        return;
                                    }
                                    ZoneId zoneId = editEventDialog2.f10273e;
                                    EditableEvent editableEvent3 = editEventDialog2.f10272d;
                                    editableEvent3.setAllDay(z11);
                                    LocalDateTime localDateTimeM5570h2 = editEventDialog2.m5570h(editableEvent3.getStartMillis());
                                    LocalDateTime localDateTimeM5570h3 = editEventDialog2.m5570h(editableEvent3.getEndMillis());
                                    if (z11) {
                                        editEventDialog2.f10275g = localDateTimeM5570h2.toLocalTime();
                                        editEventDialog2.f10276h = localDateTimeM5570h3.toLocalTime();
                                        editableEvent3.setStartMillis(localDateTimeM5570h2.toLocalDate().atStartOfDay(zoneId).toInstant().toEpochMilli());
                                        editableEvent3.setEndMillis(localDateTimeM5570h3.toLocalDate().atStartOfDay(zoneId).toInstant().toEpochMilli());
                                    } else {
                                        LocalDate localDate = localDateTimeM5570h2.toLocalDate();
                                        LocalDate localDate2 = localDateTimeM5570h3.toLocalDate();
                                        LocalDateTime localDateTimeNow = LocalDateTime.now();
                                        LocalTime localTime = editEventDialog2.f10275g;
                                        LocalTime localTime2 = editEventDialog2.f10276h;
                                        if (localTime != null) {
                                            localDateTimeAtTime = localDate.atTime(localTime);
                                        } else {
                                            localDateTimeAtTime = localDate.atTime(AbstractC6405j.m14274b(localDate, localDateTimeNow.toLocalDate()) ? localDateTimeNow.truncatedTo(ChronoUnit.HOURS).plusHours(1L).toLocalTime() : LocalTime.of(8, 0));
                                        }
                                        LocalDateTime localDateTimePlusHours = (localTime2 == null || localTime == null) ? localDate2.atTime(localDateTimeAtTime.toLocalTime()).plusHours(1L) : localDate2.atTime(localTime2);
                                        if (!localDateTimePlusHours.isAfter(localDateTimeAtTime)) {
                                            localDateTimePlusHours = localDateTimeAtTime.plusHours(1L);
                                        }
                                        editableEvent3.setStartMillis(localDateTimeAtTime.atZone(zoneId).toInstant().toEpochMilli());
                                        editableEvent3.setEndMillis(localDateTimePlusHours.atZone(zoneId).toInstant().toEpochMilli());
                                    }
                                    if (z11 && editEventDialog2.f10280l == EditEventDialog.Expanded.TIME) {
                                        editEventDialog2.m5566a(EditEventDialog.Expanded.NONE);
                                    }
                                    EditEventDialog.m5565f(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog2);
                                }
                            });
                            EditEventDialog.m5565f(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog);
                            Window window = editEventDialog$show$dialog$1.getWindow();
                            if (window != null) {
                                window.setSoftInputMode(21);
                            }
                            editEventDialog$show$dialog$1.setOnShowListener(new DialogInterfaceOnShowListenerC0249g(2, editText, inputMethodManager));
                            editEventDialog$show$dialog$1.show();
                            AddEventDialogStyle.f10265a.getClass();
                            AddEventDialogStyle.m5562a(editEventDialog$show$dialog$1);
                            EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog);
                            multiAddEventActivity.f10298v2 = editEventDialog$show$dialog$1;
                            return;
                    }
                }
            });
            viewFindViewById.setOnClickListener(new View.OnClickListener(this) { // from class: vg.d

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ MultiAddEventActivity f42926b;

                {
                    this.f42926b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i14;
                    int i15 = i13;
                    int i16 = i11;
                    MultiAddEventActivity multiAddEventActivity = this.f42926b;
                    switch (i15) {
                        case 0:
                            MultiAddEventActivity.Companion companion = MultiAddEventActivity.f10294A2;
                            multiAddEventActivity.m5579G(i16);
                            return;
                        case 1:
                            MultiAddEventActivity.Companion companion2 = MultiAddEventActivity.f10294A2;
                            multiAddEventActivity.m5579G(i16);
                            return;
                        default:
                            MultiAddEventActivity.Companion companion3 = MultiAddEventActivity.f10294A2;
                            final EditEventDialog editEventDialog = new EditEventDialog(multiAddEventActivity, (EditableEvent) multiAddEventActivity.f10296t2.get(i16), new C3361v(i16, 2, multiAddEventActivity));
                            View viewInflate = LayoutInflater.from(multiAddEventActivity).inflate(R.layout.ai_select_add_event_edit, (ViewGroup) null);
                            final EditText editText = (EditText) viewInflate.findViewById(R.id.editTitle);
                            SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(R.id.allDaySwitch);
                            final TextView textView3 = (TextView) viewInflate.findViewById(R.id.startDate);
                            final TextView textView4 = (TextView) viewInflate.findViewById(R.id.startTime);
                            final TextView textView5 = (TextView) viewInflate.findViewById(R.id.endDate);
                            final TextView textView6 = (TextView) viewInflate.findViewById(R.id.endTime);
                            final EditText editText2 = (EditText) viewInflate.findViewById(R.id.editLocation);
                            View viewFindViewById3 = viewInflate.findViewById(R.id.pickerContainer);
                            AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
                            editEventDialog.f10279k = viewFindViewById3;
                            View viewFindViewById4 = viewInflate.findViewById(R.id.datePicker);
                            AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
                            editEventDialog.f10277i = (SeslDatePicker) viewFindViewById4;
                            View viewFindViewById5 = viewInflate.findViewById(R.id.timePicker);
                            AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
                            editEventDialog.f10278j = (SeslTimePicker) viewFindViewById5;
                            EditableEvent editableEvent2 = editEventDialog.f10272d;
                            editText.setText(editableEvent2.getTitle());
                            String location2 = editableEvent2.getLocation();
                            if (location2 == null) {
                                location2 = "";
                            }
                            editText2.setText(location2);
                            switchCompat.setChecked(editableEvent2.getAllDay());
                            Object systemService = multiAddEventActivity.getSystemService("input_method");
                            AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                            final EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1 = new EditEventDialog$show$dialog$1(editEventDialog, inputMethodManager, new ContextThemeWrapper(multiAddEventActivity, R.style.SeslDialogTheme));
                            C5942i c5942i = editEventDialog$show$dialog$1.f26732a;
                            c5942i.f26691g = viewInflate;
                            c5942i.f26692h = false;
                            editEventDialog$show$dialog$1.setCanceledOnTouchOutside(true);
                            c5942i.m13614d(-2, multiAddEventActivity.getString(R.string.cancel), new DialogInterfaceOnClickListenerC0256a(6));
                            c5942i.m13614d(-1, multiAddEventActivity.getString(R.string.multi_add_event_done), new DialogInterface.OnClickListener() { // from class: vg.a
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i17) {
                                    int i18 = EditEventDialog.f10268o;
                                    if (editEventDialog$show$dialog$1.f10293s) {
                                        return;
                                    }
                                    EditEventDialog editEventDialog2 = editEventDialog;
                                    EditableEvent editableEvent3 = editEventDialog2.f10272d;
                                    editableEvent3.setTitle(AbstractC12165o.m21669X(editText.getText().toString()).toString());
                                    String string = AbstractC12165o.m21669X(editText2.getText().toString()).toString();
                                    if (string.length() == 0) {
                                        string = null;
                                    }
                                    editableEvent3.setLocation(string);
                                    editEventDialog2.f10271c.invoke(editableEvent3);
                                }
                            });
                            editText.addTextChangedListener(new TextWatcher() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$$inlined$doAfterTextChanged$1
                                @Override // android.text.TextWatcher
                                public final void afterTextChanged(Editable editable) {
                                    EditEventDialog editEventDialog2 = editEventDialog;
                                    EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog2);
                                }

                                @Override // android.text.TextWatcher
                                public final void beforeTextChanged(CharSequence charSequence, int i17, int i18, int i19) {
                                }

                                @Override // android.text.TextWatcher
                                public final void onTextChanged(CharSequence charSequence, int i17, int i18, int i19) {
                                }
                            });
                            editText2.addTextChangedListener(new TextWatcher() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$$inlined$doAfterTextChanged$2
                                @Override // android.text.TextWatcher
                                public final void afterTextChanged(Editable editable) {
                                    EditEventDialog editEventDialog2 = editEventDialog;
                                    EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog2);
                                }

                                @Override // android.text.TextWatcher
                                public final void beforeTextChanged(CharSequence charSequence, int i17, int i18, int i19) {
                                }

                                @Override // android.text.TextWatcher
                                public final void onTextChanged(CharSequence charSequence, int i17, int i18, int i19) {
                                }
                            });
                            LocalDateTime localDateTimeM5570h = editEventDialog.m5570h(editableEvent2.getStartMillis());
                            SeslDatePicker seslDatePicker = editEventDialog.f10277i;
                            if (seslDatePicker == null) {
                                AbstractC6405j.m14283k("datePicker");
                                throw null;
                            }
                            int year = localDateTimeM5570h.getYear();
                            int monthValue = localDateTimeM5570h.getMonthValue() - 1;
                            int dayOfMonth = localDateTimeM5570h.getDayOfMonth();
                            C10757b c10757b = new C10757b(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog);
                            Calendar calendar = seslDatePicker.f2363l2;
                            Calendar calendar2 = seslDatePicker.f2362k2;
                            SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = seslDatePicker.f2332Q2;
                            seslDatePicker.f2337V1.set(1, year);
                            seslDatePicker.f2337V1.set(2, monthValue);
                            seslDatePicker.f2337V1.set(5, dayOfMonth);
                            if (seslDatePicker.f2337V1.before(calendar2)) {
                                seslDatePicker.f2337V1 = SeslDatePicker.m1558h(calendar2, seslDatePicker.f2347c);
                            }
                            if (seslDatePicker.f2337V1.after(calendar)) {
                                seslDatePicker.f2337V1 = SeslDatePicker.m1558h(calendar, seslDatePicker.f2347c);
                            }
                            seslDatePicker.f2348c3 = c10757b;
                            seslDatePicker.m1569r(true);
                            seslDatePicker.m1564l();
                            seslDatePickerSpinnerLayout.m1578g(calendar2.getTimeInMillis());
                            seslDatePickerSpinnerLayout.m1577f(calendar.getTimeInMillis());
                            if (seslDatePicker.f2365n2 == 0) {
                                seslDatePickerSpinnerLayout.setVisibility(4);
                                i14 = 0;
                                seslDatePickerSpinnerLayout.setEnabled(false);
                            } else {
                                i14 = 0;
                            }
                            SeslDatePicker.m1557g(seslDatePicker.f2356h2, year, monthValue, dayOfMonth);
                            SeslDatePicker.m1557g(seslDatePicker.f2358i2, year, monthValue, dayOfMonth);
                            SeslDatePicker seslDatePicker2 = editEventDialog.f10277i;
                            if (seslDatePicker2 == null) {
                                AbstractC6405j.m14283k("datePicker");
                                throw null;
                            }
                            seslDatePicker2.setCurrentViewType(i14);
                            SeslTimePicker seslTimePicker = editEventDialog.f10278j;
                            if (seslTimePicker == null) {
                                AbstractC6405j.m14283k("timePicker");
                                throw null;
                            }
                            seslTimePicker.setIs24HourView(Boolean.valueOf(DateFormat.is24HourFormat(multiAddEventActivity)));
                            SeslTimePicker seslTimePicker2 = editEventDialog.f10278j;
                            if (seslTimePicker2 == null) {
                                AbstractC6405j.m14283k("timePicker");
                                throw null;
                            }
                            seslTimePicker2.setOnTimeChangedListener(new C10757b(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog));
                            textView3.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 0));
                            textView5.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 1));
                            textView4.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 2));
                            textView6.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 3));
                            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.a
                                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                                    LocalDateTime localDateTimeAtTime;
                                    int i17 = EditEventDialog.f10268o;
                                    AbstractC6405j.m14278f(compoundButton, "<unused var>");
                                    EditEventDialog editEventDialog2 = editEventDialog;
                                    if (z11 == editEventDialog2.f10272d.getAllDay()) {
                                        return;
                                    }
                                    ZoneId zoneId = editEventDialog2.f10273e;
                                    EditableEvent editableEvent3 = editEventDialog2.f10272d;
                                    editableEvent3.setAllDay(z11);
                                    LocalDateTime localDateTimeM5570h2 = editEventDialog2.m5570h(editableEvent3.getStartMillis());
                                    LocalDateTime localDateTimeM5570h3 = editEventDialog2.m5570h(editableEvent3.getEndMillis());
                                    if (z11) {
                                        editEventDialog2.f10275g = localDateTimeM5570h2.toLocalTime();
                                        editEventDialog2.f10276h = localDateTimeM5570h3.toLocalTime();
                                        editableEvent3.setStartMillis(localDateTimeM5570h2.toLocalDate().atStartOfDay(zoneId).toInstant().toEpochMilli());
                                        editableEvent3.setEndMillis(localDateTimeM5570h3.toLocalDate().atStartOfDay(zoneId).toInstant().toEpochMilli());
                                    } else {
                                        LocalDate localDate = localDateTimeM5570h2.toLocalDate();
                                        LocalDate localDate2 = localDateTimeM5570h3.toLocalDate();
                                        LocalDateTime localDateTimeNow = LocalDateTime.now();
                                        LocalTime localTime = editEventDialog2.f10275g;
                                        LocalTime localTime2 = editEventDialog2.f10276h;
                                        if (localTime != null) {
                                            localDateTimeAtTime = localDate.atTime(localTime);
                                        } else {
                                            localDateTimeAtTime = localDate.atTime(AbstractC6405j.m14274b(localDate, localDateTimeNow.toLocalDate()) ? localDateTimeNow.truncatedTo(ChronoUnit.HOURS).plusHours(1L).toLocalTime() : LocalTime.of(8, 0));
                                        }
                                        LocalDateTime localDateTimePlusHours = (localTime2 == null || localTime == null) ? localDate2.atTime(localDateTimeAtTime.toLocalTime()).plusHours(1L) : localDate2.atTime(localTime2);
                                        if (!localDateTimePlusHours.isAfter(localDateTimeAtTime)) {
                                            localDateTimePlusHours = localDateTimeAtTime.plusHours(1L);
                                        }
                                        editableEvent3.setStartMillis(localDateTimeAtTime.atZone(zoneId).toInstant().toEpochMilli());
                                        editableEvent3.setEndMillis(localDateTimePlusHours.atZone(zoneId).toInstant().toEpochMilli());
                                    }
                                    if (z11 && editEventDialog2.f10280l == EditEventDialog.Expanded.TIME) {
                                        editEventDialog2.m5566a(EditEventDialog.Expanded.NONE);
                                    }
                                    EditEventDialog.m5565f(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog2);
                                }
                            });
                            EditEventDialog.m5565f(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog);
                            Window window = editEventDialog$show$dialog$1.getWindow();
                            if (window != null) {
                                window.setSoftInputMode(21);
                            }
                            editEventDialog$show$dialog$1.setOnShowListener(new DialogInterfaceOnShowListenerC0249g(2, editText, inputMethodManager));
                            editEventDialog$show$dialog$1.show();
                            AddEventDialogStyle.f10265a.getClass();
                            AddEventDialogStyle.m5562a(editEventDialog$show$dialog$1);
                            EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog);
                            multiAddEventActivity.f10298v2 = editEventDialog$show$dialog$1;
                            return;
                    }
                }
            });
        }
        final int i14 = 2;
        viewFindViewById2.setOnClickListener(new View.OnClickListener(this) { // from class: vg.d

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ MultiAddEventActivity f42926b;

            {
                this.f42926b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i15;
                int i16 = i14;
                int i17 = i11;
                MultiAddEventActivity multiAddEventActivity = this.f42926b;
                switch (i16) {
                    case 0:
                        MultiAddEventActivity.Companion companion = MultiAddEventActivity.f10294A2;
                        multiAddEventActivity.m5579G(i17);
                        return;
                    case 1:
                        MultiAddEventActivity.Companion companion2 = MultiAddEventActivity.f10294A2;
                        multiAddEventActivity.m5579G(i17);
                        return;
                    default:
                        MultiAddEventActivity.Companion companion3 = MultiAddEventActivity.f10294A2;
                        final EditEventDialog editEventDialog = new EditEventDialog(multiAddEventActivity, (EditableEvent) multiAddEventActivity.f10296t2.get(i17), new C3361v(i17, 2, multiAddEventActivity));
                        View viewInflate = LayoutInflater.from(multiAddEventActivity).inflate(R.layout.ai_select_add_event_edit, (ViewGroup) null);
                        final EditText editText = (EditText) viewInflate.findViewById(R.id.editTitle);
                        SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(R.id.allDaySwitch);
                        final TextView textView3 = (TextView) viewInflate.findViewById(R.id.startDate);
                        final TextView textView4 = (TextView) viewInflate.findViewById(R.id.startTime);
                        final TextView textView5 = (TextView) viewInflate.findViewById(R.id.endDate);
                        final TextView textView6 = (TextView) viewInflate.findViewById(R.id.endTime);
                        final EditText editText2 = (EditText) viewInflate.findViewById(R.id.editLocation);
                        View viewFindViewById3 = viewInflate.findViewById(R.id.pickerContainer);
                        AbstractC6405j.m14277e(viewFindViewById3, "findViewById(...)");
                        editEventDialog.f10279k = viewFindViewById3;
                        View viewFindViewById4 = viewInflate.findViewById(R.id.datePicker);
                        AbstractC6405j.m14277e(viewFindViewById4, "findViewById(...)");
                        editEventDialog.f10277i = (SeslDatePicker) viewFindViewById4;
                        View viewFindViewById5 = viewInflate.findViewById(R.id.timePicker);
                        AbstractC6405j.m14277e(viewFindViewById5, "findViewById(...)");
                        editEventDialog.f10278j = (SeslTimePicker) viewFindViewById5;
                        EditableEvent editableEvent2 = editEventDialog.f10272d;
                        editText.setText(editableEvent2.getTitle());
                        String location2 = editableEvent2.getLocation();
                        if (location2 == null) {
                            location2 = "";
                        }
                        editText2.setText(location2);
                        switchCompat.setChecked(editableEvent2.getAllDay());
                        Object systemService = multiAddEventActivity.getSystemService("input_method");
                        AbstractC6405j.m14276d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                        final EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1 = new EditEventDialog$show$dialog$1(editEventDialog, inputMethodManager, new ContextThemeWrapper(multiAddEventActivity, R.style.SeslDialogTheme));
                        C5942i c5942i = editEventDialog$show$dialog$1.f26732a;
                        c5942i.f26691g = viewInflate;
                        c5942i.f26692h = false;
                        editEventDialog$show$dialog$1.setCanceledOnTouchOutside(true);
                        c5942i.m13614d(-2, multiAddEventActivity.getString(R.string.cancel), new DialogInterfaceOnClickListenerC0256a(6));
                        c5942i.m13614d(-1, multiAddEventActivity.getString(R.string.multi_add_event_done), new DialogInterface.OnClickListener() { // from class: vg.a
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i18) {
                                int i19 = EditEventDialog.f10268o;
                                if (editEventDialog$show$dialog$1.f10293s) {
                                    return;
                                }
                                EditEventDialog editEventDialog2 = editEventDialog;
                                EditableEvent editableEvent3 = editEventDialog2.f10272d;
                                editableEvent3.setTitle(AbstractC12165o.m21669X(editText.getText().toString()).toString());
                                String string = AbstractC12165o.m21669X(editText2.getText().toString()).toString();
                                if (string.length() == 0) {
                                    string = null;
                                }
                                editableEvent3.setLocation(string);
                                editEventDialog2.f10271c.invoke(editableEvent3);
                            }
                        });
                        editText.addTextChangedListener(new TextWatcher() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$$inlined$doAfterTextChanged$1
                            @Override // android.text.TextWatcher
                            public final void afterTextChanged(Editable editable) {
                                EditEventDialog editEventDialog2 = editEventDialog;
                                EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog2);
                            }

                            @Override // android.text.TextWatcher
                            public final void beforeTextChanged(CharSequence charSequence, int i18, int i19, int i110) {
                            }

                            @Override // android.text.TextWatcher
                            public final void onTextChanged(CharSequence charSequence, int i18, int i19, int i110) {
                            }
                        });
                        editText2.addTextChangedListener(new TextWatcher() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$$inlined$doAfterTextChanged$2
                            @Override // android.text.TextWatcher
                            public final void afterTextChanged(Editable editable) {
                                EditEventDialog editEventDialog2 = editEventDialog;
                                EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog2);
                            }

                            @Override // android.text.TextWatcher
                            public final void beforeTextChanged(CharSequence charSequence, int i18, int i19, int i110) {
                            }

                            @Override // android.text.TextWatcher
                            public final void onTextChanged(CharSequence charSequence, int i18, int i19, int i110) {
                            }
                        });
                        LocalDateTime localDateTimeM5570h = editEventDialog.m5570h(editableEvent2.getStartMillis());
                        SeslDatePicker seslDatePicker = editEventDialog.f10277i;
                        if (seslDatePicker == null) {
                            AbstractC6405j.m14283k("datePicker");
                            throw null;
                        }
                        int year = localDateTimeM5570h.getYear();
                        int monthValue = localDateTimeM5570h.getMonthValue() - 1;
                        int dayOfMonth = localDateTimeM5570h.getDayOfMonth();
                        C10757b c10757b = new C10757b(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog);
                        Calendar calendar = seslDatePicker.f2363l2;
                        Calendar calendar2 = seslDatePicker.f2362k2;
                        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = seslDatePicker.f2332Q2;
                        seslDatePicker.f2337V1.set(1, year);
                        seslDatePicker.f2337V1.set(2, monthValue);
                        seslDatePicker.f2337V1.set(5, dayOfMonth);
                        if (seslDatePicker.f2337V1.before(calendar2)) {
                            seslDatePicker.f2337V1 = SeslDatePicker.m1558h(calendar2, seslDatePicker.f2347c);
                        }
                        if (seslDatePicker.f2337V1.after(calendar)) {
                            seslDatePicker.f2337V1 = SeslDatePicker.m1558h(calendar, seslDatePicker.f2347c);
                        }
                        seslDatePicker.f2348c3 = c10757b;
                        seslDatePicker.m1569r(true);
                        seslDatePicker.m1564l();
                        seslDatePickerSpinnerLayout.m1578g(calendar2.getTimeInMillis());
                        seslDatePickerSpinnerLayout.m1577f(calendar.getTimeInMillis());
                        if (seslDatePicker.f2365n2 == 0) {
                            seslDatePickerSpinnerLayout.setVisibility(4);
                            i15 = 0;
                            seslDatePickerSpinnerLayout.setEnabled(false);
                        } else {
                            i15 = 0;
                        }
                        SeslDatePicker.m1557g(seslDatePicker.f2356h2, year, monthValue, dayOfMonth);
                        SeslDatePicker.m1557g(seslDatePicker.f2358i2, year, monthValue, dayOfMonth);
                        SeslDatePicker seslDatePicker2 = editEventDialog.f10277i;
                        if (seslDatePicker2 == null) {
                            AbstractC6405j.m14283k("datePicker");
                            throw null;
                        }
                        seslDatePicker2.setCurrentViewType(i15);
                        SeslTimePicker seslTimePicker = editEventDialog.f10278j;
                        if (seslTimePicker == null) {
                            AbstractC6405j.m14283k("timePicker");
                            throw null;
                        }
                        seslTimePicker.setIs24HourView(Boolean.valueOf(DateFormat.is24HourFormat(multiAddEventActivity)));
                        SeslTimePicker seslTimePicker2 = editEventDialog.f10278j;
                        if (seslTimePicker2 == null) {
                            AbstractC6405j.m14283k("timePicker");
                            throw null;
                        }
                        seslTimePicker2.setOnTimeChangedListener(new C10757b(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog));
                        textView3.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 0));
                        textView5.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 1));
                        textView4.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 2));
                        textView6.setOnClickListener(new ViewOnClickListenerC10758c(inputMethodManager, editEventDialog$show$dialog$1, editText, editText2, editEventDialog, 3));
                        switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.a
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                                LocalDateTime localDateTimeAtTime;
                                int i18 = EditEventDialog.f10268o;
                                AbstractC6405j.m14278f(compoundButton, "<unused var>");
                                EditEventDialog editEventDialog2 = editEventDialog;
                                if (z11 == editEventDialog2.f10272d.getAllDay()) {
                                    return;
                                }
                                ZoneId zoneId = editEventDialog2.f10273e;
                                EditableEvent editableEvent3 = editEventDialog2.f10272d;
                                editableEvent3.setAllDay(z11);
                                LocalDateTime localDateTimeM5570h2 = editEventDialog2.m5570h(editableEvent3.getStartMillis());
                                LocalDateTime localDateTimeM5570h3 = editEventDialog2.m5570h(editableEvent3.getEndMillis());
                                if (z11) {
                                    editEventDialog2.f10275g = localDateTimeM5570h2.toLocalTime();
                                    editEventDialog2.f10276h = localDateTimeM5570h3.toLocalTime();
                                    editableEvent3.setStartMillis(localDateTimeM5570h2.toLocalDate().atStartOfDay(zoneId).toInstant().toEpochMilli());
                                    editableEvent3.setEndMillis(localDateTimeM5570h3.toLocalDate().atStartOfDay(zoneId).toInstant().toEpochMilli());
                                } else {
                                    LocalDate localDate = localDateTimeM5570h2.toLocalDate();
                                    LocalDate localDate2 = localDateTimeM5570h3.toLocalDate();
                                    LocalDateTime localDateTimeNow = LocalDateTime.now();
                                    LocalTime localTime = editEventDialog2.f10275g;
                                    LocalTime localTime2 = editEventDialog2.f10276h;
                                    if (localTime != null) {
                                        localDateTimeAtTime = localDate.atTime(localTime);
                                    } else {
                                        localDateTimeAtTime = localDate.atTime(AbstractC6405j.m14274b(localDate, localDateTimeNow.toLocalDate()) ? localDateTimeNow.truncatedTo(ChronoUnit.HOURS).plusHours(1L).toLocalTime() : LocalTime.of(8, 0));
                                    }
                                    LocalDateTime localDateTimePlusHours = (localTime2 == null || localTime == null) ? localDate2.atTime(localDateTimeAtTime.toLocalTime()).plusHours(1L) : localDate2.atTime(localTime2);
                                    if (!localDateTimePlusHours.isAfter(localDateTimeAtTime)) {
                                        localDateTimePlusHours = localDateTimeAtTime.plusHours(1L);
                                    }
                                    editableEvent3.setStartMillis(localDateTimeAtTime.atZone(zoneId).toInstant().toEpochMilli());
                                    editableEvent3.setEndMillis(localDateTimePlusHours.atZone(zoneId).toInstant().toEpochMilli());
                                }
                                if (z11 && editEventDialog2.f10280l == EditEventDialog.Expanded.TIME) {
                                    editEventDialog2.m5566a(EditEventDialog.Expanded.NONE);
                                }
                                EditEventDialog.m5565f(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog2);
                            }
                        });
                        EditEventDialog.m5565f(editText, editText2, textView3, textView5, textView4, textView6, editEventDialog$show$dialog$1, editEventDialog);
                        Window window = editEventDialog$show$dialog$1.getWindow();
                        if (window != null) {
                            window.setSoftInputMode(21);
                        }
                        editEventDialog$show$dialog$1.setOnShowListener(new DialogInterfaceOnShowListenerC0249g(2, editText, inputMethodManager));
                        editEventDialog$show$dialog$1.show();
                        AddEventDialogStyle.f10265a.getClass();
                        AddEventDialogStyle.m5562a(editEventDialog$show$dialog$1);
                        EditEventDialog.m5564e(editText, editText2, editEventDialog$show$dialog$1, editEventDialog);
                        multiAddEventActivity.f10298v2 = editEventDialog$show$dialog$1;
                        return;
                }
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public final void m5577E() {
        if (this.f10300x2) {
            return;
        }
        this.f10300x2 = true;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f10296t2) {
            if (((EditableEvent) obj).getSelected()) {
                arrayList.add(obj);
            }
        }
        AbstractC0878d0.m2345C(AbstractC0568v0.m1521f(this), null, null, new MultiAddEventActivity$insertSelected$1(this, arrayList, null), 3);
    }

    /* JADX INFO: renamed from: F */
    public final void m5578F() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.ai_select_add_event_list, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.eventList);
        this.f10299w2 = linearLayout;
        C5478g it = AbstractC7333p.m15777g(this.f10296t2).iterator();
        while (it.f25227c) {
            int iNextInt = it.nextInt();
            linearLayout.addView(LayoutInflater.from(this).inflate(R.layout.ai_select_add_event_item, (ViewGroup) linearLayout, false));
            m5576D(iNextInt);
        }
        C0099k c0099k = new C0099k(new ContextThemeWrapper(this, R.style.SeslDialogTheme));
        C5936f c5936f = (C5936f) c0099k.f268c;
        c5936f.f26609p = viewInflate;
        c5936f.f26602i = c5936f.f26594a.getText(R.string.cancel);
        c5936f.f26603j = null;
        c0099k.m329z(R.string.multi_add_event_add, null);
        DialogInterfaceC5952n dialogInterfaceC5952nM322s = c0099k.m322s();
        dialogInterfaceC5952nM322s.f26732a.f26679E = true;
        dialogInterfaceC5952nM322s.setOnDismissListener(new DialogInterfaceOnDismissListenerC0250h(8, this));
        dialogInterfaceC5952nM322s.show();
        AddEventDialogStyle.f10265a.getClass();
        AddEventDialogStyle.m5562a(dialogInterfaceC5952nM322s);
        dialogInterfaceC5952nM322s.m13641c(-1).setOnClickListener(new ViewOnClickListenerC0248f(23, this));
        this.f10297u2 = dialogInterfaceC5952nM322s;
        m5580H();
    }

    /* JADX INFO: renamed from: G */
    public final void m5579G(int i11) {
        ArrayList arrayList = this.f10296t2;
        ((EditableEvent) arrayList.get(i11)).setSelected(!((EditableEvent) arrayList.get(i11)).getSelected());
        m5576D(i11);
        m5580H();
    }

    /* JADX INFO: renamed from: H */
    public final void m5580H() {
        Button buttonM13641c;
        int i11;
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f10297u2;
        if (dialogInterfaceC5952n == null || (buttonM13641c = dialogInterfaceC5952n.m13641c(-1)) == null) {
            return;
        }
        ArrayList arrayList = this.f10296t2;
        if (arrayList == null || !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            i11 = 0;
            while (it.hasNext()) {
                if (((EditableEvent) it.next()).getSelected() && (i11 = i11 + 1) < 0) {
                    AbstractC7333p.m15784n();
                    throw null;
                }
            }
        } else {
            i11 = 0;
        }
        buttonM13641c.setText((arrayList.size() == 1 || i11 == 0) ? getString(R.string.multi_add_event_add) : getResources().getQuantityString(R.plurals.multi_add_event_add_count, i11, Integer.valueOf(i11)));
        buttonM13641c.setEnabled(i11 > 0);
    }

    @Override // p228j.AbstractActivityC5956p, p039c.AbstractActivityC1250l, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        DialogInterfaceC5952n dialogInterfaceC5952n;
        AbstractC6405j.m14278f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        int i11 = newConfig.uiMode & 48;
        if (i11 == this.f10302z2) {
            DialogInterfaceC5952n dialogInterfaceC5952n2 = this.f10297u2;
            if (dialogInterfaceC5952n2 != null) {
                AddEventDialogStyle.f10265a.getClass();
                AddEventDialogStyle.m5562a(dialogInterfaceC5952n2);
            }
            EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1 = this.f10298v2;
            if (editEventDialog$show$dialog$1 != null) {
                AddEventDialogStyle.f10265a.getClass();
                AddEventDialogStyle.m5562a(editEventDialog$show$dialog$1);
                return;
            }
            return;
        }
        this.f10302z2 = i11;
        if (this.f10300x2 || (dialogInterfaceC5952n = this.f10297u2) == null || !dialogInterfaceC5952n.isShowing()) {
            return;
        }
        EditEventDialog$show$dialog$1 editEventDialog$show$dialog$2 = this.f10298v2;
        if (editEventDialog$show$dialog$2 != null) {
            editEventDialog$show$dialog$2.dismiss();
        }
        this.f10298v2 = null;
        DialogInterfaceC5952n dialogInterfaceC5952n3 = this.f10297u2;
        if (dialogInterfaceC5952n3 != null) {
            dialogInterfaceC5952n3.setOnDismissListener(null);
        }
        DialogInterfaceC5952n dialogInterfaceC5952n4 = this.f10297u2;
        if (dialogInterfaceC5952n4 != null) {
            dialogInterfaceC5952n4.dismiss();
        }
        m5578F();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("extra_events");
        List list = C7339v.f30921a;
        if (stringExtra != null) {
            EditableEvent.INSTANCE.getClass();
            List list2 = (List) new C13107k().m22572e(stringExtra, new C5130a<List<? extends EditableEvent>>() { // from class: com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditableEvent$Companion$fromJson$type$1
            }.getType());
            if (list2 != null) {
                list = list2;
            }
        }
        ArrayList arrayList = this.f10296t2;
        arrayList.addAll(list);
        if (arrayList.isEmpty()) {
            finish();
        } else {
            this.f10302z2 = getResources().getConfiguration().uiMode & 48;
            m5578F();
        }
    }

    @Override // p228j.AbstractActivityC5956p, androidx.fragment.app.AbstractActivityC0464l0, android.app.Activity
    public final void onDestroy() {
        this.f10301y2 = true;
        EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1 = this.f10298v2;
        if (editEventDialog$show$dialog$1 != null) {
            editEventDialog$show$dialog$1.dismiss();
        }
        this.f10298v2 = null;
        DialogInterfaceC5952n dialogInterfaceC5952n = this.f10297u2;
        if (dialogInterfaceC5952n != null) {
            dialogInterfaceC5952n.dismiss();
        }
        this.f10297u2 = null;
        super.onDestroy();
    }

    @Override // androidx.fragment.app.AbstractActivityC0464l0, p039c.AbstractActivityC1250l, android.app.Activity
    public final void onRequestPermissionsResult(int i11, String[] permissions, int[] grantResults) {
        AbstractC6405j.m14278f(permissions, "permissions");
        AbstractC6405j.m14278f(grantResults, "grantResults");
        super.onRequestPermissionsResult(i11, permissions, grantResults);
        if (i11 == 1001) {
            Integer numValueOf = grantResults.length == 0 ? null : Integer.valueOf(grantResults[0]);
            if (numValueOf != null && numValueOf.intValue() == 0) {
                m5577E();
            }
        }
    }
}
