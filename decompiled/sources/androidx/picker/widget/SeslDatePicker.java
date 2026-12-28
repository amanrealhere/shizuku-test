package androidx.picker.widget;

import a10.C0009b;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.text.format.Time;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.PathInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewAnimator;
import androidx.viewpager.widget.ViewPager;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditEventDialog$show$dialog$1;
import com.samsung.android.app.smartcapture.aiassist.contextual.multievent.EditableEvent;
import com.samsung.android.lib.episode.EternalContract;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Formatter;
import java.util.Locale;
import kotlin.jvm.internal.AbstractC6405j;
import p006a5.HandlerC0111a;
import p012ab.RunnableC0209u;
import p211i5.AbstractC5643a;
import p228j.ViewOnClickListenerC5926a;
import p278l5.C6584d;
import p278l5.C6586e;
import p278l5.C6592h;
import p278l5.C6595i0;
import p278l5.C6602m;
import p278l5.InterfaceC6590g;
import p278l5.InterfaceC6594i;
import p278l5.InterfaceC6596j;
import p278l5.InterfaceC6598k;
import p278l5.InterfaceC6600l;
import p278l5.InterfaceC6604n;
import p278l5.RunnableC6588f;
import p278l5.ViewOnFocusChangeListenerC6578a;
import p278l5.ViewOnKeyListenerC6582c;
import p278l5.ViewOnTouchListenerC6580b;
import p545x9.AbstractC11804m6;
import p545x9.AbstractC11818n8;
import p578y9.AbstractC12691w0;
import q00.AbstractC8471a;
import vg.C10757b;

/* JADX INFO: loaded from: classes.dex */
public class SeslDatePicker extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {

    /* JADX INFO: renamed from: k3 */
    public static final PathInterpolator f2311k3 = new PathInterpolator(0.22f, 0.25f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: A2 */
    public final int f2312A2;

    /* JADX INFO: renamed from: B2 */
    public int f2313B2;

    /* JADX INFO: renamed from: C2 */
    public int f2314C2;

    /* JADX INFO: renamed from: D2 */
    public final int f2315D2;

    /* JADX INFO: renamed from: E2 */
    public int f2316E2;

    /* JADX INFO: renamed from: F2 */
    public int f2317F2;

    /* JADX INFO: renamed from: G2 */
    public int f2318G2;

    /* JADX INFO: renamed from: H */
    public boolean f2319H;

    /* JADX INFO: renamed from: H2 */
    public int f2320H2;

    /* JADX INFO: renamed from: I2 */
    public final String f2321I2;

    /* JADX INFO: renamed from: J2 */
    public final C6586e f2322J2;

    /* JADX INFO: renamed from: K2 */
    public final ViewPager f2323K2;

    /* JADX INFO: renamed from: L */
    public boolean f2324L;

    /* JADX INFO: renamed from: L2 */
    public final RelativeLayout f2325L2;

    /* JADX INFO: renamed from: M */
    public boolean f2326M;

    /* JADX INFO: renamed from: M2 */
    public final TextView f2327M2;

    /* JADX INFO: renamed from: N2 */
    public final LinearLayout f2328N2;

    /* JADX INFO: renamed from: O2 */
    public final C6592h f2329O2;

    /* JADX INFO: renamed from: P2 */
    public final ViewAnimator f2330P2;

    /* JADX INFO: renamed from: Q */
    public boolean f2331Q;

    /* JADX INFO: renamed from: Q2 */
    public final SeslDatePickerSpinnerLayout f2332Q2;

    /* JADX INFO: renamed from: R2 */
    public final LinearLayout f2333R2;

    /* JADX INFO: renamed from: S2 */
    public final RelativeLayout f2334S2;

    /* JADX INFO: renamed from: T2 */
    public final LinearLayout f2335T2;

    /* JADX INFO: renamed from: U2 */
    public SimpleDateFormat f2336U2;

    /* JADX INFO: renamed from: V1 */
    public Calendar f2337V1;

    /* JADX INFO: renamed from: V2 */
    public final ImageButton f2338V2;

    /* JADX INFO: renamed from: W2 */
    public final ImageButton f2339W2;

    /* JADX INFO: renamed from: X2 */
    public final View f2340X2;

    /* JADX INFO: renamed from: Y2 */
    public final View f2341Y2;

    /* JADX INFO: renamed from: Z2 */
    public final View f2342Z2;

    /* JADX INFO: renamed from: a */
    public RunnableC6588f f2343a;

    /* JADX INFO: renamed from: a3 */
    public final ObjectAnimator f2344a3;

    /* JADX INFO: renamed from: b */
    public final Context f2345b;

    /* JADX INFO: renamed from: b3 */
    public final ObjectAnimator f2346b3;

    /* JADX INFO: renamed from: c */
    public Locale f2347c;

    /* JADX INFO: renamed from: c3 */
    public C10757b f2348c3;

    /* JADX INFO: renamed from: d */
    public boolean f2349d;

    /* JADX INFO: renamed from: d3 */
    public boolean f2350d3;

    /* JADX INFO: renamed from: e */
    public boolean f2351e;

    /* JADX INFO: renamed from: e3 */
    public FrameLayout f2352e3;

    /* JADX INFO: renamed from: f */
    public boolean f2353f;

    /* JADX INFO: renamed from: f3 */
    public Window f2354f3;

    /* JADX INFO: renamed from: g3 */
    public int f2355g3;

    /* JADX INFO: renamed from: h2 */
    public final Calendar f2356h2;

    /* JADX INFO: renamed from: h3 */
    public int f2357h3;

    /* JADX INFO: renamed from: i2 */
    public final Calendar f2358i2;

    /* JADX INFO: renamed from: i3 */
    public final HandlerC0111a f2359i3;

    /* JADX INFO: renamed from: j2 */
    public final Calendar f2360j2;

    /* JADX INFO: renamed from: j3 */
    public final ViewOnClickListenerC5926a f2361j3;

    /* JADX INFO: renamed from: k2 */
    public final Calendar f2362k2;

    /* JADX INFO: renamed from: l2 */
    public final Calendar f2363l2;

    /* JADX INFO: renamed from: m2 */
    public final Calendar f2364m2;

    /* JADX INFO: renamed from: n2 */
    public int f2365n2;

    /* JADX INFO: renamed from: o2 */
    public int f2366o2;

    /* JADX INFO: renamed from: p2 */
    public int f2367p2;

    /* JADX INFO: renamed from: q2 */
    public int f2368q2;

    /* JADX INFO: renamed from: r2 */
    public int f2369r2;

    /* JADX INFO: renamed from: s */
    public boolean f2370s;

    /* JADX INFO: renamed from: s2 */
    public int f2371s2;

    /* JADX INFO: renamed from: t2 */
    public int f2372t2;

    /* JADX INFO: renamed from: u2 */
    public int f2373u2;

    /* JADX INFO: renamed from: v2 */
    public final int f2374v2;

    /* JADX INFO: renamed from: w2 */
    public int f2375w2;

    /* JADX INFO: renamed from: x2 */
    public int f2376x2;

    /* JADX INFO: renamed from: y2 */
    public int f2377y2;

    /* JADX INFO: renamed from: z2 */
    public int f2378z2;

    public SeslDatePicker(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public static String m1552a(SeslDatePicker seslDatePicker, Calendar calendar) {
        if (seslDatePicker.f2353f) {
            return new SimpleDateFormat("LLLL y", seslDatePicker.f2347c).format(calendar.getTime());
        }
        int i11 = seslDatePicker.f2345b.getResources().getConfiguration().screenWidthDp;
        StringBuilder sb2 = new StringBuilder(50);
        Formatter formatter = new Formatter(sb2, seslDatePicker.f2347c);
        sb2.setLength(0);
        long timeInMillis = calendar.getTimeInMillis();
        return i11 <= 250 ? DateUtils.formatDateRange(seslDatePicker.getContext(), formatter, timeInMillis, timeInMillis, 65572, Time.getCurrentTimezone()).toString().toUpperCase() : DateUtils.formatDateRange(seslDatePicker.getContext(), formatter, timeInMillis, timeInMillis, 36, Time.getCurrentTimezone()).toString();
    }

    /* JADX INFO: renamed from: d */
    public static void m1555d(SeslDatePicker seslDatePicker, float f11, boolean z9) {
        ImageButton imageButton = seslDatePicker.f2338V2;
        imageButton.setImageAlpha((int) (255.0f * f11));
        imageButton.setVisibility(f11 == 0.0f ? 8 : 0);
        if (z9) {
            imageButton.setBackgroundResource(seslDatePicker.f2315D2);
            imageButton.setEnabled(true);
            imageButton.setFocusable(true);
        } else {
            imageButton.setBackground(null);
            imageButton.setEnabled(false);
            imageButton.setFocusable(false);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1556e(SeslDatePicker seslDatePicker, float f11, boolean z9) {
        ImageButton imageButton = seslDatePicker.f2339W2;
        imageButton.setImageAlpha((int) (255.0f * f11));
        imageButton.setVisibility(f11 == 0.0f ? 8 : 0);
        if (z9) {
            imageButton.setBackgroundResource(seslDatePicker.f2315D2);
            imageButton.setEnabled(true);
            imageButton.setFocusable(true);
        } else {
            imageButton.setBackground(null);
            imageButton.setEnabled(false);
            imageButton.setFocusable(false);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m1557g(Calendar calendar, int i11, int i12, int i13) {
        calendar.clear();
        calendar.set(1, i11);
        calendar.set(2, i12);
        calendar.set(5, i13);
    }

    private static String getCalendarPackageName() {
        String strM21123a = AbstractC11818n8.m21123a("SEC_FLOATING_FEATURE_CALENDAR_CONFIG_PACKAGE_NAME");
        if (strM21123a == null) {
            strM21123a = "com.android.calendar";
        }
        if ("com.android.calendar".equals(strM21123a)) {
            return strM21123a;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDayOffset() {
        C6595i0 c6595i0 = (C6595i0) this.f2322J2.f28765c.get(this.f2316E2);
        this.f2372t2 = c6595i0 == null ? 1 : c6595i0.f28852w2 - (c6595i0.f28855z2 - 1);
        int i11 = (((this.f2337V1.get(5) % 7) + this.f2372t2) - 1) % 7;
        if (i11 == 0) {
            return 7;
        }
        return i11;
    }

    private String getFormattedCurrentDate() {
        return DateUtils.formatDateTime(this.f2345b, this.f2337V1.getTimeInMillis(), 20);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b  */
    private String getMonthViewColorStringForSpecific() {
        String str;
        String simOperator;
        try {
            if ("wifi-only".equalsIgnoreCase(AbstractC12691w0.m22207a("ro.carrier"))) {
                String strM22207a = AbstractC12691w0.m22207a("persist.sys.selected_country_iso");
                if (TextUtils.isEmpty(strM22207a)) {
                    strM22207a = AbstractC12691w0.m22207a("ro.csc.countryiso_code");
                }
                if ("AE".equals(strM22207a)) {
                    return "XXXXXBR";
                }
            } else {
                Method methodM21106e = AbstractC11804m6.m21106e("android.os.SemSystemProperties", "getSalesCode", new Class[0]);
                if (methodM21106e != null) {
                    Object objM21109h = AbstractC11804m6.m21109h(null, methodM21106e, new Object[0]);
                    if (objM21109h instanceof String) {
                        str = (String) objM21109h;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if ("XSG".equals(str) && (simOperator = ((TelephonyManager) this.f2345b.getSystemService(EternalContract.DEVICE_TYPE_PHONE)).getSimOperator()) != null && simOperator.length() > 3 && Integer.parseInt(simOperator.substring(0, 3)) == 424) {
                    return "XXXXXBR";
                }
            }
            return null;
        } catch (NoClassDefFoundError e2) {
            Log.e("SeslDatePicker", "msg : " + e2.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public static Calendar m1558h(Calendar calendar, Locale locale) {
        if (calendar == null) {
            return Calendar.getInstance(locale);
        }
        long timeInMillis = calendar.getTimeInMillis();
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.setTimeInMillis(timeInMillis);
        return calendar2;
    }

    /* JADX INFO: renamed from: o */
    public static Activity m1559o(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m1559o(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCalendarCurrentPage(int i11) {
        float f11 = Settings.Global.getFloat(this.f2345b.getContentResolver(), "animator_duration_scale", 1.0f);
        ViewPager viewPager = this.f2323K2;
        if (f11 == 0.0f) {
            viewPager.m2122w(i11, false);
        } else {
            viewPager.setCurrentItem(i11);
        }
    }

    private void setCalendarHeaderPadding(boolean z9) {
        LinearLayout linearLayout = this.f2335T2;
        if (!z9) {
            linearLayout.setPadding(0, getPaddingTop(), 0, getPaddingBottom());
        } else {
            Context context = this.f2345b;
            linearLayout.setPadding(context.getResources().getDimensionPixelSize(R.dimen.sesl_date_picker_calendar_header_layout_padding_left), getPaddingTop(), context.getResources().getDimensionPixelSize(R.dimen.sesl_date_picker_calendar_header_layout_padding_right), getPaddingBottom());
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.getText().add(getFormattedCurrentDate());
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    /* JADX INFO: renamed from: f */
    public final void m1560f() {
        ObjectAnimator objectAnimator = this.f2346b3;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f2344a3;
        if (objectAnimator2 == null || !objectAnimator2.isRunning()) {
            return;
        }
        objectAnimator2.cancel();
    }

    public int getCurrentViewType() {
        return this.f2365n2;
    }

    public int getDateMode() {
        return this.f2318G2;
    }

    public int getDayOfMonth() {
        return this.f2337V1.get(5);
    }

    public Calendar getEndDate() {
        return this.f2358i2;
    }

    public int getFirstDayOfWeek() {
        int i11 = this.f2320H2;
        return i11 != 0 ? i11 : this.f2337V1.getFirstDayOfWeek();
    }

    public int[] getLunarEndDate() {
        return new int[]{0, 0, 0, 0};
    }

    public int[] getLunarStartDate() {
        return new int[]{0, 0, 0, 0};
    }

    public long getMaxDate() {
        return this.f2363l2.getTimeInMillis();
    }

    public int getMaxDay() {
        return this.f2363l2.get(5);
    }

    public int getMaxMonth() {
        return this.f2363l2.get(2);
    }

    public int getMaxYear() {
        return this.f2363l2.get(1);
    }

    public long getMinDate() {
        return this.f2362k2.getTimeInMillis();
    }

    public int getMinDay() {
        return this.f2362k2.get(5);
    }

    public int getMinMonth() {
        return this.f2362k2.get(2);
    }

    public int getMinYear() {
        return this.f2362k2.get(1);
    }

    public int getMonth() {
        return this.f2337V1.get(2);
    }

    public Calendar getStartDate() {
        return this.f2356h2;
    }

    public int getYear() {
        return this.f2337V1.get(1);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m1561i() {
        if ("ur".equals(this.f2347c.getLanguage())) {
            return false;
        }
        Locale locale = this.f2347c;
        byte directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0));
        return directionality == 1 || directionality == 2;
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.f2324L;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m1562j() {
        String language = this.f2347c.getLanguage();
        Locale locale = Locale.SIMPLIFIED_CHINESE;
        return language.equals(locale.getLanguage()) && this.f2347c.getCountry().equals(locale.getCountry());
    }

    /* JADX INFO: renamed from: k */
    public final void m1563k(boolean z9) {
        View view = this.f2342Z2;
        LinearLayout linearLayout = this.f2335T2;
        if (z9) {
            linearLayout.setOnClickListener(null);
            linearLayout.setClickable(false);
            setCalendarHeaderPadding(false);
            view.setVisibility(8);
            return;
        }
        if (linearLayout.hasOnClickListeners()) {
            return;
        }
        linearLayout.setOnClickListener(this.f2361j3);
        linearLayout.setClickable(true);
        setCalendarHeaderPadding(true);
        view.setVisibility(0);
    }

    /* JADX INFO: renamed from: l */
    public final void m1564l() {
        if (this.f2348c3 != null) {
            int i11 = this.f2337V1.get(1);
            int i12 = this.f2337V1.get(2);
            int i13 = this.f2337V1.get(5);
            C10757b c10757b = this.f2348c3;
            EditEventDialog editEventDialog = c10757b.f42911a;
            TextView textView = c10757b.f42912b;
            TextView textView2 = c10757b.f42913c;
            TextView textView3 = c10757b.f42914d;
            TextView textView4 = c10757b.f42915e;
            EditEventDialog$show$dialog$1 editEventDialog$show$dialog$1 = c10757b.f42916f;
            EditText editText = c10757b.f42917g;
            EditText editText2 = c10757b.f42918h;
            boolean z9 = editEventDialog.f10282n;
            ZoneId zoneId = editEventDialog.f10273e;
            EditableEvent editableEvent = editEventDialog.f10272d;
            if (z9 || i12 < 0 || i13 < 1) {
                return;
            }
            LocalDate localDateOf = LocalDate.of(i11, i12 + 1, i13);
            int dateMode = getDateMode();
            AbstractC6405j.m14275c(localDateOf);
            if (dateMode == 2) {
                editEventDialog.f10274f = true;
                if (editableEvent.getAllDay()) {
                    LocalDate localDate = editEventDialog.m5570h(editableEvent.getStartMillis()).toLocalDate();
                    editableEvent.setEndMillis(localDateOf.atStartOfDay(zoneId).toInstant().toEpochMilli());
                    if (localDateOf.isBefore(localDate)) {
                        editableEvent.setStartMillis(editableEvent.getEndMillis());
                    }
                } else {
                    LocalDateTime localDateTimeAtTime = localDateOf.atTime(editEventDialog.m5570h(editableEvent.getEndMillis()).toLocalTime());
                    AbstractC6405j.m14277e(localDateTimeAtTime, "atTime(...)");
                    editEventDialog.m5567b(localDateTimeAtTime);
                }
            } else if (editableEvent.getAllDay()) {
                LocalDate localDate2 = editEventDialog.m5570h(editableEvent.getEndMillis()).toLocalDate();
                editableEvent.setStartMillis(localDateOf.atStartOfDay(zoneId).toInstant().toEpochMilli());
                if (localDateOf.isAfter(localDate2)) {
                    editableEvent.setEndMillis(editableEvent.getStartMillis());
                }
            } else {
                LocalDateTime localDateTimeAtTime2 = localDateOf.atTime(editEventDialog.m5570h(editableEvent.getStartMillis()).toLocalTime());
                AbstractC6405j.m14277e(localDateTimeAtTime2, "atTime(...)");
                editEventDialog.m5568c(localDateTimeAtTime2);
            }
            EditEventDialog.m5565f(editText, editText2, textView, textView2, textView3, textView4, editEventDialog$show$dialog$1, editEventDialog);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1565m(C6595i0 c6595i0, int i11, int i12, int i13) {
        if (!this.f2349d) {
            this.f2372t2 = c6595i0.f28852w2 - (c6595i0.f28855z2 - 1);
        }
        int i14 = this.f2337V1.get(1);
        int i15 = this.f2337V1.get(2);
        this.f2337V1.set(1, i11);
        this.f2337V1.set(2, i12);
        this.f2337V1.set(5, i13);
        HandlerC0111a handlerC0111a = this.f2359i3;
        Message messageObtainMessage = handlerC0111a.obtainMessage();
        messageObtainMessage.what = 1000;
        handlerC0111a.sendMessage(messageObtainMessage);
        int i16 = this.f2318G2;
        Calendar calendar = this.f2356h2;
        Calendar calendar2 = this.f2358i2;
        if (i16 == 1) {
            if (calendar.compareTo(calendar2) == 0 || this.f2337V1.compareTo(calendar2) >= 0) {
                m1557g(calendar2, i11, i12, i13);
            }
            m1557g(calendar, i11, i12, i13);
        } else if (i16 == 2) {
            if (this.f2337V1.compareTo(calendar) < 0) {
                m1557g(calendar, i11, i12, i13);
            }
            m1557g(calendar2, i11, i12, i13);
        } else if (i16 != 3) {
            m1557g(calendar, i11, i12, i13);
            m1557g(calendar2, i11, i12, i13);
        } else {
            this.f2326M = true;
            int i17 = (((i13 % 7) + this.f2372t2) - 1) % 7;
            m1570s(i17 != 0 ? i17 : 7, i11, i12, i13);
        }
        if (this.f2318G2 != 0) {
            calendar.after(calendar2);
        }
        m1564l();
        boolean z9 = this.f2316E2 != ((i11 - getMinYear()) * 12) + (i12 - getMinMonth());
        if (i11 != i14 || i12 != i15 || i13 != this.f2373u2 || z9) {
            this.f2373u2 = i13;
            this.f2322J2.m17300d();
        }
        int minDay = (getMinMonth() == i12 && getMinYear() == i11) ? getMinDay() : 1;
        c6595i0.m14665n(i13, i12, i11, getFirstDayOfWeek(), minDay, (getMaxMonth() == i12 && getMaxYear() == i11) ? getMaxDay() : 31, this.f2362k2, this.f2363l2, calendar.get(1), calendar.get(2), calendar.get(5), 0, calendar2.get(1), calendar2.get(2), calendar2.get(5), 0, this.f2318G2);
        c6595i0.invalidate();
        this.f2349d = false;
    }

    /* JADX INFO: renamed from: n */
    public final void m1566n() {
        RunnableC6588f runnableC6588f = this.f2343a;
        if (runnableC6588f != null) {
            removeCallbacks(runnableC6588f);
            new Handler().postDelayed(new RunnableC0209u(18, this), 200L);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.sesl_date_picker_calendar_header_prev_button) {
            if (this.f2319H) {
                int i11 = this.f2316E2;
                if (i11 == this.f2317F2 - 1) {
                    return;
                }
                setCalendarCurrentPage(i11 + 1);
                return;
            }
            int i12 = this.f2316E2;
            if (i12 == 0) {
                return;
            }
            setCalendarCurrentPage(i12 - 1);
            return;
        }
        if (id2 == R.id.sesl_date_picker_calendar_header_next_button) {
            if (this.f2319H) {
                int i13 = this.f2316E2;
                if (i13 == 0) {
                    return;
                }
                setCalendarCurrentPage(i13 - 1);
                return;
            }
            int i14 = this.f2316E2;
            if (i14 == this.f2317F2 - 1) {
                return;
            }
            setCalendarCurrentPage(i14 + 1);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f2319H = m1561i();
        this.f2353f = "fa".equals(this.f2347c.getLanguage());
        Locale locale = configuration.getLocales().get(0);
        if (!this.f2347c.equals(locale)) {
            this.f2347c = locale;
            if (m1562j()) {
                this.f2336U2 = new SimpleDateFormat("EEEEE", locale);
            } else {
                this.f2336U2 = new SimpleDateFormat("EEE", locale);
            }
        }
        Resources resources = this.f2345b.getResources();
        this.f2333R2.setGravity(1);
        this.f2370s = true;
        this.f2375w2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_header_height);
        this.f2376x2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_height);
        this.f2313B2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_day_height);
        this.f2366o2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_gap_between_header_and_weekend);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_gap_between_weekend_and_calender);
        this.f2367p2 = dimensionPixelOffset;
        this.f2368q2 = this.f2375w2 + this.f2366o2 + this.f2313B2 + dimensionPixelOffset + this.f2376x2;
        if (this.f2319H) {
            this.f2351e = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        m1566n();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009a  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        Object objM21109h;
        boolean zBooleanValue;
        Method methodM21108g;
        Window window;
        super.onLayout(z9, i11, i12, i13, i14);
        if (getLayoutParams().height == -2 || getMeasuredHeight() <= this.f2368q2) {
            if (this.f2352e3 == null && (window = this.f2354f3) != null) {
                this.f2352e3 = (FrameLayout) window.findViewById(R.id.customPanel);
            }
            int measuredHeight = this.f2357h3;
            FrameLayout frameLayout = this.f2352e3;
            if (frameLayout != null) {
                measuredHeight = frameLayout.getMeasuredHeight();
                if (this.f2354f3 != null) {
                    measuredHeight -= this.f2355g3;
                }
            }
            if (this.f2365n2 == 0 || !this.f2332Q2.f2385a) {
                Activity activityM1559o = m1559o(this.f2345b);
                Configuration configuration = getContext().getResources().getConfiguration();
                Method methodM21105d = AbstractC11804m6.m21105d(Configuration.class, "hidden_semGetWindowConfiguration", new Class[0]);
                if (methodM21105d == null || (objM21109h = AbstractC11804m6.m21109h(configuration, methodM21105d, new Object[0])) == null || !objM21109h.getClass().getName().equals("android.app.WindowConfiguration")) {
                    objM21109h = null;
                }
                if (objM21109h == null || (methodM21108g = AbstractC11804m6.m21108g("android.app.WindowConfiguration", "isEmbedded", new Class[0])) == null) {
                    zBooleanValue = false;
                } else {
                    Object objM21109h2 = AbstractC11804m6.m21109h(objM21109h, methodM21108g, new Object[0]);
                    if (objM21109h2 instanceof Boolean) {
                        zBooleanValue = ((Boolean) objM21109h2).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                }
                if (this.f2331Q) {
                    setCurrentViewType(0);
                    m1563k(true);
                    this.f2330P2.setMeasureAllChildren(false);
                } else if (activityM1559o == null || !activityM1559o.isInMultiWindowMode() || zBooleanValue) {
                    m1563k(false);
                } else if (measuredHeight <= 0 || measuredHeight >= this.f2368q2) {
                    m1563k(false);
                } else {
                    setCurrentViewType(1);
                    m1563k(true);
                }
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.sesl_date_picker_calendar_header_prev_button && this.f2316E2 != 0) {
            long longPressTimeout = ViewConfiguration.getLongPressTimeout();
            Runnable runnable = this.f2343a;
            if (runnable == null) {
                this.f2343a = new RunnableC6588f(this);
            } else {
                removeCallbacks(runnable);
            }
            RunnableC6588f runnableC6588f = this.f2343a;
            runnableC6588f.f28774b = false;
            postDelayed(runnableC6588f, longPressTimeout);
            return false;
        }
        if (id2 == R.id.sesl_date_picker_calendar_header_next_button && this.f2316E2 != this.f2317F2 - 1) {
            long longPressTimeout2 = ViewConfiguration.getLongPressTimeout();
            Runnable runnable2 = this.f2343a;
            if (runnable2 == null) {
                this.f2343a = new RunnableC6588f(this);
            } else {
                removeCallbacks(runnable2);
            }
            RunnableC6588f runnableC6588f2 = this.f2343a;
            runnableC6588f2.f28774b = true;
            postDelayed(runnableC6588f2, longPressTimeout2);
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int size;
        this.f2357h3 = View.MeasureSpec.getSize(i12);
        int i13 = this.f2377y2;
        if (i13 != -1) {
            int mode = View.MeasureSpec.getMode(i11);
            if (mode == Integer.MIN_VALUE) {
                int i14 = getResources().getConfiguration().smallestScreenWidthDp;
                size = i14 >= 600 ? getResources().getDimensionPixelSize(R.dimen.sesl_date_picker_dialog_min_width) : (int) (TypedValue.applyDimension(1, i14, getResources().getDisplayMetrics()) + 0.5f);
            } else {
                size = View.MeasureSpec.getSize(i11);
            }
            int i15 = this.f2312A2;
            if (mode == Integer.MIN_VALUE) {
                int i16 = size - (i15 * 2);
                this.f2377y2 = i16;
                this.f2314C2 = i16;
                i11 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            } else if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
            } else {
                if (mode != 1073741824) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(mode, "Unknown measure mode: "));
                }
                int i17 = size - (i15 * 2);
                this.f2377y2 = i17;
                this.f2314C2 = i17;
            }
        }
        if (!this.f2370s && this.f2378z2 == this.f2377y2) {
            super.onMeasure(i11, i12);
            return;
        }
        this.f2370s = false;
        this.f2378z2 = this.f2377y2;
        this.f2334S2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        this.f2328N2.setLayoutParams(new LinearLayout.LayoutParams(this.f2314C2, this.f2313B2));
        this.f2329O2.setLayoutParams(new LinearLayout.LayoutParams(this.f2314C2, this.f2313B2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f2377y2, this.f2376x2);
        ViewPager viewPager = this.f2323K2;
        viewPager.setLayoutParams(layoutParams);
        if (this.f2319H && this.f2351e) {
            viewPager.f3357R2 = true;
        }
        this.f2340X2.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f2366o2));
        this.f2341Y2.setLayoutParams(new LinearLayout.LayoutParams(-1, this.f2367p2));
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(((View.BaseSavedState) parcelable).getSuperState());
        C6602m c6602m = (C6602m) parcelable;
        this.f2337V1.set(c6602m.f28858a, c6602m.f28859b, c6602m.f28860c);
        this.f2362k2.setTimeInMillis(c6602m.f28861d);
        this.f2363l2.setTimeInMillis(c6602m.f28862e);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new C6602m(super.onSaveInstanceState(), this.f2337V1.get(1), this.f2337V1.get(2), this.f2337V1.get(5), this.f2362k2.getTimeInMillis(), this.f2363l2.getTimeInMillis());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0098  */
    /* JADX INFO: renamed from: p */
    public final void m1567p(int i11, boolean z9) {
        int i12;
        int i13;
        int i14;
        int i15;
        ViewAnimator viewAnimator = this.f2330P2;
        View view = this.f2342Z2;
        HandlerC0111a handlerC0111a = this.f2359i3;
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = this.f2332Q2;
        boolean z11 = true;
        if (i11 != 0) {
            if (i11 != 1) {
                return;
            }
            if (this.f2365n2 != i11) {
                m1560f();
                view.setRotation(-180.0f);
                int i16 = this.f2318G2;
                if (i16 != 1) {
                    if (i16 != 2) {
                        i15 = this.f2337V1.get(1);
                        i13 = this.f2337V1.get(2);
                        i14 = this.f2337V1.get(5);
                    } else {
                        Calendar calendar = this.f2358i2;
                        i12 = calendar.get(1);
                        i13 = calendar.get(2);
                        i14 = calendar.get(5);
                    }
                    seslDatePickerSpinnerLayout.m1581k(i15, i13, i14);
                    viewAnimator.setDisplayedChild(1);
                    seslDatePickerSpinnerLayout.setEnabled(true);
                    this.f2365n2 = i11;
                    Message messageObtainMessage = handlerC0111a.obtainMessage();
                    messageObtainMessage.what = 1000;
                    handlerC0111a.sendMessage(messageObtainMessage);
                } else {
                    Calendar calendar2 = this.f2356h2;
                    i12 = calendar2.get(1);
                    i13 = calendar2.get(2);
                    i14 = calendar2.get(5);
                }
                i15 = i12;
                seslDatePickerSpinnerLayout.m1581k(i15, i13, i14);
                viewAnimator.setDisplayedChild(1);
                seslDatePickerSpinnerLayout.setEnabled(true);
                this.f2365n2 = i11;
                Message messageObtainMessage2 = handlerC0111a.obtainMessage();
                messageObtainMessage2.what = 1000;
                handlerC0111a.sendMessage(messageObtainMessage2);
            } else {
                z11 = false;
            }
        } else if (this.f2365n2 != i11) {
            m1560f();
            view.setRotation(0.0f);
            seslDatePickerSpinnerLayout.m1582l();
            seslDatePickerSpinnerLayout.m1576d(false);
            viewAnimator.setDisplayedChild(0);
            seslDatePickerSpinnerLayout.setVisibility(4);
            seslDatePickerSpinnerLayout.setEnabled(false);
            this.f2365n2 = i11;
            Message messageObtainMessage3 = handlerC0111a.obtainMessage();
            messageObtainMessage3.what = 1000;
            handlerC0111a.sendMessage(messageObtainMessage3);
            this.f2322J2.m17300d();
        } else {
            z11 = false;
        }
        if (z9 && z11) {
            m1560f();
            if (this.f2365n2 == 0) {
                ObjectAnimator objectAnimator = this.f2344a3;
                if (objectAnimator != null) {
                    objectAnimator.start();
                }
            } else {
                ObjectAnimator objectAnimator2 = this.f2346b3;
                if (objectAnimator2 != null) {
                    objectAnimator2.start();
                }
            }
        }
        Message messageObtainMessage4 = handlerC0111a.obtainMessage();
        messageObtainMessage4.what = 1001;
        handlerC0111a.sendMessage(messageObtainMessage4);
    }

    /* JADX INFO: renamed from: q */
    public final void m1568q(int i11, int i12, int i13) {
        Calendar calendar;
        Calendar calendar2;
        int i14;
        int i15;
        C6595i0 c6595i0;
        C6595i0 c6595i1;
        Calendar calendar3 = this.f2360j2;
        calendar3.set(1, i11);
        calendar3.set(2, i12);
        calendar3.set(5, i13 > calendar3.getActualMaximum(5) ? calendar3.getActualMaximum(5) : i13);
        Calendar calendarM1558h = m1558h(calendar3, this.f2347c);
        this.f2337V1 = calendarM1558h;
        int i16 = this.f2318G2;
        Calendar calendar4 = this.f2358i2;
        Calendar calendar5 = this.f2356h2;
        if (i16 == 1) {
            if (calendar5.compareTo(calendar4) == 0 || this.f2337V1.compareTo(calendar4) > 0) {
                m1557g(calendar4, i11, i12, i13);
            }
            m1557g(calendar5, i11, i12, i13);
        } else if (i16 != 2) {
            m1557g(calendar5, i11, i12, i13);
            m1557g(calendar4, i11, i12, i13);
        } else {
            if (calendarM1558h.compareTo(calendar5) < 0) {
                m1557g(calendar5, i11, i12, i13);
            }
            m1557g(calendar4, i11, i12, i13);
        }
        C6586e c6586e = this.f2322J2;
        c6586e.m17300d();
        m1569r(true);
        m1564l();
        SparseArray sparseArray = c6586e.f28765c;
        C6595i0 c6595i2 = (C6595i0) sparseArray.get(this.f2316E2);
        if (c6595i2 != null) {
            int minDay = (getMinMonth() == i12 && getMinYear() == i11) ? getMinDay() : 1;
            int maxDay = (getMaxMonth() == i12 && getMaxYear() == i11) ? getMaxDay() : 31;
            if (this.f2318G2 == 3 && this.f2326M) {
                m1570s(getDayOffset(), i11, i12, i13);
            }
            c6595i2.m14665n(i13, i12, i11, getFirstDayOfWeek(), minDay, maxDay, this.f2362k2, this.f2363l2, calendar5.get(1), calendar5.get(2), calendar5.get(5), 0, calendar4.get(1), calendar4.get(2), calendar4.get(5), 0, this.f2318G2);
            c6595i2.invalidate();
            int i17 = this.f2316E2 - 1;
            if (i17 < 0 || (c6595i1 = (C6595i0) sparseArray.get(i17)) == null) {
                calendar = calendar4;
                calendar2 = calendar5;
                i14 = 2;
                i15 = 5;
            } else {
                calendar2 = calendar5;
                c6595i1.f28838j2 = calendar2.get(1);
                i14 = 2;
                c6595i1.f28839k2 = calendar2.get(2);
                i15 = 5;
                c6595i1.f28840l2 = calendar2.get(5);
                calendar = calendar4;
                c6595i1.f28841m2 = calendar.get(1);
                c6595i1.f28842n2 = calendar.get(2);
                c6595i1.f28843o2 = calendar.get(5);
            }
            int i18 = this.f2316E2 + 1;
            if (i18 < this.f2317F2 && (c6595i0 = (C6595i0) sparseArray.get(i18)) != null) {
                c6595i0.f28838j2 = calendar2.get(1);
                c6595i0.f28839k2 = calendar2.get(i14);
                c6595i0.f28840l2 = calendar2.get(i15);
                c6595i0.f28841m2 = calendar.get(1);
                c6595i0.f28842n2 = calendar.get(i14);
                c6595i0.f28843o2 = calendar.get(i15);
            }
        }
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = this.f2332Q2;
        if (seslDatePickerSpinnerLayout != null) {
            seslDatePickerSpinnerLayout.m1581k(i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m1569r(boolean z9) {
        int i11 = this.f2337V1.get(2);
        int minMonth = (i11 - getMinMonth()) + ((this.f2337V1.get(1) - getMinYear()) * 12);
        this.f2316E2 = minMonth;
        float f11 = Settings.Global.getFloat(this.f2345b.getContentResolver(), "animator_duration_scale", 1.0f);
        ViewPager viewPager = this.f2323K2;
        if (f11 == 0.0f) {
            viewPager.m2122w(minMonth, false);
        } else {
            viewPager.m2122w(minMonth, z9);
        }
        HandlerC0111a handlerC0111a = this.f2359i3;
        Message messageObtainMessage = handlerC0111a.obtainMessage();
        messageObtainMessage.what = 1000;
        messageObtainMessage.obj = Boolean.TRUE;
        handlerC0111a.sendMessage(messageObtainMessage);
        Message messageObtainMessage2 = handlerC0111a.obtainMessage();
        messageObtainMessage2.what = 1001;
        handlerC0111a.sendMessage(messageObtainMessage2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = this.f2332Q2;
        if (seslDatePickerSpinnerLayout == null || seslDatePickerSpinnerLayout.getVisibility() != 0) {
            return;
        }
        seslDatePickerSpinnerLayout.requestLayout();
    }

    /* JADX INFO: renamed from: s */
    public final void m1570s(int i11, int i12, int i13, int i14) {
        m1557g(this.f2356h2, i12, i13, (i14 - i11) + 1);
        m1557g(this.f2358i2, i12, i13, (7 - i11) + i14);
    }

    public void setCurrentViewType(int i11) {
        m1567p(i11, false);
    }

    public void setDateMode(int i11) {
        this.f2318G2 = i11;
        this.f2326M = false;
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = this.f2332Q2;
        Calendar calendar = this.f2356h2;
        Calendar calendar2 = this.f2358i2;
        if (i11 == 1) {
            seslDatePickerSpinnerLayout.m1581k(calendar.get(1), calendar.get(2), calendar.get(5));
        } else if (i11 == 2) {
            seslDatePickerSpinnerLayout.m1581k(calendar2.get(1), calendar2.get(2), calendar2.get(5));
        }
        if (this.f2365n2 == 1) {
            seslDatePickerSpinnerLayout.setVisibility(0);
            seslDatePickerSpinnerLayout.setEnabled(true);
        }
        C6586e c6586e = this.f2322J2;
        C6595i0 c6595i0 = (C6595i0) c6586e.f28765c.get(this.f2316E2);
        if (c6595i0 != null) {
            int i12 = this.f2337V1.get(1);
            int i13 = this.f2337V1.get(2);
            int i14 = this.f2337V1.get(5);
            int minDay = (getMinMonth() == i13 && getMinYear() == i12) ? getMinDay() : 1;
            int maxDay = (getMaxMonth() == i13 && getMaxYear() == i12) ? getMaxDay() : 31;
            c6595i0.m14665n(i14, i13, i12, getFirstDayOfWeek(), minDay, maxDay, this.f2362k2, this.f2363l2, calendar.get(1), calendar.get(2), calendar.get(5), 0, calendar2.get(1), calendar2.get(2), calendar2.get(5), 0, this.f2318G2);
            c6595i0.invalidate();
        }
        c6586e.m17300d();
    }

    public void setDateValidator(InterfaceC6590g interfaceC6590g) {
        if (interfaceC6590g != null) {
            this.f2331Q = true;
            setCurrentViewType(0);
            m1563k(true);
            this.f2330P2.setMeasureAllChildren(false);
        }
    }

    public void setDialogPaddingVertical(int i11) {
        this.f2355g3 = i11;
    }

    public void setDialogWindow(Window window) {
        if (window != null) {
            this.f2354f3 = window;
        }
    }

    public void setEditTextMode(boolean z9) {
        if (this.f2365n2 == 0) {
            return;
        }
        this.f2332Q2.m1576d(z9);
    }

    @Override // android.view.View
    public void setEnabled(boolean z9) {
        if (this.f2324L == z9) {
            return;
        }
        super.setEnabled(z9);
        this.f2324L = z9;
    }

    public void setFirstDayOfWeek(int i11) {
        if (i11 < 1 || i11 > 7) {
            throw new IllegalArgumentException("firstDayOfWeek must be between 1 and 7");
        }
        this.f2320H2 = i11;
    }

    public void setMaxDate(long j11) {
        Calendar calendar = this.f2364m2;
        calendar.setTimeInMillis(j11);
        int i11 = calendar.get(1);
        Calendar calendar2 = this.f2363l2;
        if (i11 != calendar2.get(1) || calendar.get(6) == calendar2.get(6)) {
            if (this.f2337V1.after(calendar)) {
                this.f2337V1.setTimeInMillis(j11);
                m1564l();
            }
            calendar2.setTimeInMillis(j11);
            this.f2332Q2.m1577f(calendar2.getTimeInMillis());
            this.f2322J2.m17300d();
            m1569r(false);
        }
    }

    public void setMinDate(long j11) {
        Calendar calendar = this.f2364m2;
        calendar.setTimeInMillis(j11);
        int i11 = calendar.get(1);
        Calendar calendar2 = this.f2362k2;
        if (i11 != calendar2.get(1) || calendar.get(6) == calendar2.get(6)) {
            if (this.f2337V1.before(calendar)) {
                this.f2337V1.setTimeInMillis(j11);
                m1564l();
            }
            calendar2.setTimeInMillis(j11);
            this.f2332Q2.m1578g(calendar2.getTimeInMillis());
            this.f2322J2.m17300d();
            m1569r(false);
        }
    }

    public void setOnCustomDateConfigListener(InterfaceC6594i interfaceC6594i) {
        C6586e c6586e = this.f2322J2;
        if (c6586e != null) {
            c6586e.m17300d();
        }
    }

    public void setOnEditTextModeChangedListener(InterfaceC6596j interfaceC6596j) {
        SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = this.f2332Q2;
        if (seslDatePickerSpinnerLayout.f2381L == null) {
            seslDatePickerSpinnerLayout.f2381L = this;
        }
    }

    public void setOnSimpleMonthViewDayClickListener(InterfaceC6598k interfaceC6598k) {
    }

    public void setOnViewTypeChangedListener(InterfaceC6600l interfaceC6600l) {
    }

    public void setSeparateLunarButton(boolean z9) {
        if (this.f2350d3 == z9) {
            return;
        }
        if (z9) {
            Resources resources = this.f2345b.getResources();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f2325L2.getLayoutParams();
            layoutParams.removeRule(16);
            layoutParams.leftMargin = 0;
            ((RelativeLayout.LayoutParams) this.f2338V2.getLayoutParams()).leftMargin = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_margin);
            ((RelativeLayout.LayoutParams) this.f2339W2.getLayoutParams()).rightMargin = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_margin);
        } else {
            this.f2333R2.removeView(null);
            this.f2368q2 -= this.f2375w2;
        }
        this.f2350d3 = z9;
    }

    public void setValidationCallback(InterfaceC6604n interfaceC6604n) {
    }

    public SeslDatePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.datePickerStyle);
    }

    public SeslDatePicker(Context context, AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    public SeslDatePicker(Context context, AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f2351e = false;
        int i13 = 1;
        this.f2370s = true;
        this.f2324L = true;
        this.f2331Q = false;
        this.f2365n2 = -1;
        this.f2373u2 = -1;
        this.f2374v2 = 0;
        this.f2315D2 = -1;
        this.f2318G2 = 0;
        this.f2320H2 = 0;
        this.f2321I2 = null;
        this.f2350d3 = false;
        ViewOnFocusChangeListenerC6578a viewOnFocusChangeListenerC6578a = new ViewOnFocusChangeListenerC6578a(0, this);
        this.f2359i3 = new HandlerC0111a(this, Looper.getMainLooper(), i13);
        ViewOnTouchListenerC6580b viewOnTouchListenerC6580b = new ViewOnTouchListenerC6580b(this);
        ViewOnKeyListenerC6582c viewOnKeyListenerC6582c = new ViewOnKeyListenerC6582c(0, this);
        ViewOnClickListenerC5926a viewOnClickListenerC5926a = new ViewOnClickListenerC5926a(i13, this);
        this.f2361j3 = viewOnClickListenerC5926a;
        this.f2345b = context;
        this.f2347c = Locale.getDefault();
        this.f2319H = m1561i();
        this.f2353f = "fa".equals(this.f2347c.getLanguage());
        if (m1562j()) {
            this.f2336U2 = new SimpleDateFormat("EEEEE", this.f2347c);
        } else {
            this.f2336U2 = new SimpleDateFormat("EEE", this.f2347c);
        }
        Calendar calendarM1558h = m1558h(this.f2362k2, this.f2347c);
        this.f2362k2 = calendarM1558h;
        Calendar calendarM1558h2 = m1558h(this.f2363l2, this.f2347c);
        this.f2363l2 = calendarM1558h2;
        this.f2364m2 = m1558h(calendarM1558h2, this.f2347c);
        Calendar calendarM1558h3 = m1558h(this.f2337V1, this.f2347c);
        this.f2337V1 = calendarM1558h3;
        this.f2360j2 = m1558h(calendarM1558h3, this.f2347c);
        Resources resources = getResources();
        int[] iArr = AbstractC5643a.f25725a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
        calendarM1558h.set(typedArrayObtainStyledAttributes.getInt(0, 1902), 0, 1);
        calendarM1558h2.set(typedArrayObtainStyledAttributes.getInt(1, 2100), 11, 31);
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.sesl_date_picker, (ViewGroup) this, true);
        int i14 = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (i14 != 0) {
            setFirstDayOfWeek(i14);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f2321I2 = getMonthViewColorStringForSpecific();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i11, i12);
        try {
            C6592h c6592h = new C6592h(this, context, typedArrayObtainStyledAttributes2);
            this.f2329O2 = c6592h;
            int color = typedArrayObtainStyledAttributes2.getColor(7, resources.getColor(R.color.sesl_date_picker_header_text_color_light));
            int color2 = typedArrayObtainStyledAttributes2.getColor(3, resources.getColor(R.color.sesl_date_picker_button_tint_color_light));
            typedArrayObtainStyledAttributes2.recycle();
            C6586e c6586e = new C6586e(this);
            this.f2322J2 = c6586e;
            ViewPager viewPager = (ViewPager) findViewById(R.id.sesl_date_picker_calendar);
            this.f2323K2 = viewPager;
            viewPager.setAdapter(c6586e);
            viewPager.setOnPageChangeListener(new C6584d(this));
            viewPager.f3356Q2 = true;
            viewPager.f3360U2 = true;
            this.f2374v2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_padding);
            this.f2325L2 = (RelativeLayout) findViewById(R.id.sesl_date_picker_calendar_header);
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.sesl_date_picker_calendar_header_text_spinner_layout);
            this.f2335T2 = linearLayout;
            View viewFindViewById = findViewById(R.id.sesl_date_picker_calendar_header_spinner);
            this.f2342Z2 = viewFindViewById;
            TextView textView = (TextView) findViewById(R.id.sesl_date_picker_calendar_header_text);
            this.f2327M2 = textView;
            textView.setTextColor(color);
            this.f2356h2 = m1558h(this.f2337V1, this.f2347c);
            this.f2358i2 = m1558h(this.f2337V1, this.f2347c);
            this.f2330P2 = (ViewAnimator) findViewById(R.id.sesl_date_picker_view_animator);
            SeslDatePickerSpinnerLayout seslDatePickerSpinnerLayout = (SeslDatePickerSpinnerLayout) findViewById(R.id.sesl_date_picker_spinner_view);
            this.f2332Q2 = seslDatePickerSpinnerLayout;
            C0009b c0009b = new C0009b(23, this);
            if (seslDatePickerSpinnerLayout.f2381L == null) {
                seslDatePickerSpinnerLayout.f2381L = this;
            }
            seslDatePickerSpinnerLayout.f2400q2 = c0009b;
            this.f2365n2 = 0;
            linearLayout.setOnClickListener(viewOnClickListenerC5926a);
            linearLayout.setOnFocusChangeListener(new ViewOnFocusChangeListenerC6578a(1, this));
            this.f2313B2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_day_height);
            this.f2377y2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_width);
            this.f2312A2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_margin);
            this.f2314C2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_width);
            LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.sesl_date_picker_day_of_the_week);
            this.f2328N2 = linearLayout2;
            linearLayout2.addView(c6592h);
            this.f2333R2 = (LinearLayout) findViewById(R.id.sesl_date_picker_layout);
            this.f2334S2 = (RelativeLayout) findViewById(R.id.sesl_date_picker_calendar_header_layout);
            if (this.f2319H) {
                ImageButton imageButton = (ImageButton) findViewById(R.id.sesl_date_picker_calendar_header_next_button);
                this.f2338V2 = imageButton;
                ImageButton imageButton2 = (ImageButton) findViewById(R.id.sesl_date_picker_calendar_header_prev_button);
                this.f2339W2 = imageButton2;
                imageButton.setContentDescription(context.getString(R.string.sesl_date_picker_decrement_month));
                imageButton2.setContentDescription(context.getString(R.string.sesl_date_picker_increment_month));
            } else {
                this.f2338V2 = (ImageButton) findViewById(R.id.sesl_date_picker_calendar_header_prev_button);
                this.f2339W2 = (ImageButton) findViewById(R.id.sesl_date_picker_calendar_header_next_button);
            }
            this.f2338V2.setOnClickListener(this);
            this.f2339W2.setOnClickListener(this);
            this.f2338V2.setOnLongClickListener(this);
            this.f2339W2.setOnLongClickListener(this);
            this.f2338V2.setOnTouchListener(viewOnTouchListenerC6580b);
            this.f2339W2.setOnTouchListener(viewOnTouchListenerC6580b);
            this.f2338V2.setOnKeyListener(viewOnKeyListenerC6582c);
            this.f2339W2.setOnKeyListener(viewOnKeyListenerC6582c);
            this.f2338V2.setOnFocusChangeListener(viewOnFocusChangeListenerC6578a);
            this.f2339W2.setOnFocusChangeListener(viewOnFocusChangeListenerC6578a);
            this.f2338V2.setColorFilter(color2);
            this.f2339W2.setColorFilter(color2);
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.selectableItemBackgroundBorderless, typedValue, true);
            this.f2315D2 = typedValue.resourceId;
            this.f2375w2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_header_height);
            this.f2376x2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_height);
            this.f2378z2 = this.f2377y2;
            linearLayout.setFocusable(true);
            this.f2338V2.setNextFocusRightId(R.id.sesl_date_picker_calendar_header_text);
            this.f2339W2.setNextFocusLeftId(R.id.sesl_date_picker_calendar_header_text);
            linearLayout.setNextFocusRightId(R.id.sesl_date_picker_calendar_header_next_button);
            linearLayout.setNextFocusLeftId(R.id.sesl_date_picker_calendar_header_prev_button);
            this.f2340X2 = findViewById(R.id.sesl_date_picker_between_header_and_weekend);
            this.f2366o2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_gap_between_header_and_weekend);
            this.f2341Y2 = findViewById(R.id.sesl_date_picker_between_weekend_and_calender);
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_gap_between_weekend_and_calender);
            this.f2367p2 = dimensionPixelOffset;
            this.f2368q2 = this.f2375w2 + this.f2366o2 + this.f2313B2 + dimensionPixelOffset + this.f2376x2;
            m1569r(true);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewFindViewById, "rotation", -180.0f, 0.0f);
            this.f2344a3 = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(350L);
            PathInterpolator pathInterpolator = f2311k3;
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById, "rotation", 0.0f, -180.0f);
            this.f2346b3 = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(350L);
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(android.R.attr.windowIsFloating, typedValue2, true);
            boolean z9 = typedValue2.data != 0;
            Activity activityM1559o = m1559o(context);
            if (activityM1559o != null && !z9) {
                this.f2352e3 = (FrameLayout) activityM1559o.getWindow().getDecorView().findViewById(android.R.id.content);
            } else if (activityM1559o == null) {
                Log.e("SeslDatePicker", "Cannot get window of this context. context:" + context);
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }
}
