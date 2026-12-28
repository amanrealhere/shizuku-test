package p278l5;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.provider.Settings;
import android.util.StateSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.oneui.graphics.drawable.SeslStrokeDrawable;
import androidx.picker.widget.SeslDatePicker;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sesl.token.SeslTokenTypography;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import fj.RunnableC4750h;
import java.util.Calendar;
import java.util.Locale;
import p083d4.AbstractC3898n0;
import p211i5.AbstractC5643a;
import p540x3.C11607b;
import p545x9.AbstractC11782k8;
import p578y9.AbstractC12522mb;
import q00.AbstractC8471a;

/* JADX INFO: renamed from: l5.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C6595i0 extends View {

    /* JADX INFO: renamed from: f3 */
    public static int f28791f3 = -1;

    /* JADX INFO: renamed from: g3 */
    public static int f28792g3 = -1;

    /* JADX INFO: renamed from: h3 */
    public static int f28793h3 = -1;

    /* JADX INFO: renamed from: A2 */
    public int f28794A2;

    /* JADX INFO: renamed from: B2 */
    public int f28795B2;

    /* JADX INFO: renamed from: C2 */
    public int f28796C2;

    /* JADX INFO: renamed from: D2 */
    public boolean f28797D2;

    /* JADX INFO: renamed from: E2 */
    public boolean f28798E2;

    /* JADX INFO: renamed from: F2 */
    public Paint f28799F2;

    /* JADX INFO: renamed from: G2 */
    public Paint f28800G2;

    /* JADX INFO: renamed from: H */
    public int f28801H;

    /* JADX INFO: renamed from: H2 */
    public Paint f28802H2;

    /* JADX INFO: renamed from: I2 */
    public Paint f28803I2;

    /* JADX INFO: renamed from: J2 */
    public Paint f28804J2;

    /* JADX INFO: renamed from: K2 */
    public Paint f28805K2;

    /* JADX INFO: renamed from: L */
    public int f28806L;

    /* JADX INFO: renamed from: L2 */
    public Paint f28807L2;

    /* JADX INFO: renamed from: M */
    public int f28808M;

    /* JADX INFO: renamed from: M2 */
    public Paint f28809M2;

    /* JADX INFO: renamed from: N2 */
    public final Calendar f28810N2;

    /* JADX INFO: renamed from: O2 */
    public Calendar f28811O2;

    /* JADX INFO: renamed from: P2 */
    public Calendar f28812P2;

    /* JADX INFO: renamed from: Q */
    public int f28813Q;

    /* JADX INFO: renamed from: Q2 */
    public final Calendar f28814Q2;

    /* JADX INFO: renamed from: R2 */
    public final Calendar f28815R2;

    /* JADX INFO: renamed from: S2 */
    public final C6593h0 f28816S2;

    /* JADX INFO: renamed from: T2 */
    public SeslDatePicker f28817T2;

    /* JADX INFO: renamed from: U2 */
    public final boolean f28818U2;

    /* JADX INFO: renamed from: V1 */
    public int f28819V1;

    /* JADX INFO: renamed from: V2 */
    public SeslDatePicker f28820V2;

    /* JADX INFO: renamed from: W2 */
    public boolean f28821W2;

    /* JADX INFO: renamed from: X2 */
    public boolean f28822X2;

    /* JADX INFO: renamed from: Y2 */
    public int f28823Y2;

    /* JADX INFO: renamed from: Z2 */
    public boolean f28824Z2;

    /* JADX INFO: renamed from: a */
    public final int f28825a;

    /* JADX INFO: renamed from: a3 */
    public GradientDrawable f28826a3;

    /* JADX INFO: renamed from: b */
    public final int f28827b;

    /* JADX INFO: renamed from: b3 */
    public SeslStrokeDrawable f28828b3;

    /* JADX INFO: renamed from: c */
    public final int f28829c;

    /* JADX INFO: renamed from: c3 */
    public final Rect f28830c3;

    /* JADX INFO: renamed from: d */
    public boolean f28831d;

    /* JADX INFO: renamed from: d3 */
    public final float f28832d3;

    /* JADX INFO: renamed from: e */
    public final Context f28833e;

    /* JADX INFO: renamed from: e3 */
    public final float f28834e3;

    /* JADX INFO: renamed from: f */
    public final Typeface f28835f;

    /* JADX INFO: renamed from: h2 */
    public int f28836h2;

    /* JADX INFO: renamed from: i2 */
    public final int f28837i2;

    /* JADX INFO: renamed from: j2 */
    public int f28838j2;

    /* JADX INFO: renamed from: k2 */
    public int f28839k2;

    /* JADX INFO: renamed from: l2 */
    public int f28840l2;

    /* JADX INFO: renamed from: m2 */
    public int f28841m2;

    /* JADX INFO: renamed from: n2 */
    public int f28842n2;

    /* JADX INFO: renamed from: o2 */
    public int f28843o2;

    /* JADX INFO: renamed from: p2 */
    public final int f28844p2;

    /* JADX INFO: renamed from: q2 */
    public final int f28845q2;

    /* JADX INFO: renamed from: r2 */
    public final int f28846r2;

    /* JADX INFO: renamed from: s */
    public final Typeface f28847s;

    /* JADX INFO: renamed from: s2 */
    public final int f28848s2;

    /* JADX INFO: renamed from: t2 */
    public final int f28849t2;

    /* JADX INFO: renamed from: u2 */
    public final int[] f28850u2;

    /* JADX INFO: renamed from: v2 */
    public int f28851v2;

    /* JADX INFO: renamed from: w2 */
    public int f28852w2;

    /* JADX INFO: renamed from: x2 */
    public final int f28853x2;

    /* JADX INFO: renamed from: y2 */
    public int f28854y2;

    /* JADX INFO: renamed from: z2 */
    public int f28855z2;

    public C6595i0(Context context) {
        super(context, null);
        this.f28850u2 = new int[7];
        this.f28851v2 = 0;
        this.f28852w2 = 0;
        this.f28853x2 = 0;
        this.f28854y2 = -1;
        this.f28855z2 = 1;
        this.f28794A2 = 7;
        this.f28795B2 = 1;
        this.f28796C2 = 31;
        this.f28797D2 = false;
        this.f28798E2 = false;
        this.f28810N2 = Calendar.getInstance();
        this.f28811O2 = Calendar.getInstance();
        this.f28812P2 = Calendar.getInstance();
        this.f28814Q2 = Calendar.getInstance();
        this.f28815R2 = Calendar.getInstance();
        new Path();
        this.f28821W2 = false;
        this.f28822X2 = false;
        this.f28823Y2 = -1;
        this.f28824Z2 = false;
        this.f28830c3 = new Rect();
        this.f28833e = context;
        this.f28831d = m14653j();
        Resources resources = context.getResources();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true);
        int i11 = typedValue.resourceId;
        if (i11 != 0) {
            this.f28848s2 = resources.getColor(i11);
        } else {
            this.f28848s2 = typedValue.data;
        }
        Typeface typefaceCreate = Typeface.create("sec", 0);
        this.f28835f = Typeface.create(typefaceCreate, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular, false);
        Typeface typefaceCreate2 = Typeface.create(typefaceCreate, SeslTokenTypography.FontWeight.basic_token_sys_font_weight_600_semibold, false);
        this.f28847s = typefaceCreate2;
        Typeface.create(typefaceCreate2, 1);
        this.f28845q2 = resources.getColor(R.color.sesl_date_picker_sunday_number_text_color_light);
        this.f28846r2 = resources.getColor(R.color.sesl_date_picker_saturday_text_color_light);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC5643a.f25725a, android.R.attr.datePickerStyle, 0);
        try {
            this.f28844p2 = typedArrayObtainStyledAttributes.getColor(5, resources.getColor(R.color.sesl_date_picker_normal_day_number_text_color_light));
            this.f28849t2 = typedArrayObtainStyledAttributes.getColor(9, resources.getColor(R.color.sesl_date_picker_selected_day_number_text_color_light));
            this.f28825a = typedArrayObtainStyledAttributes.getInteger(4, resources.getInteger(R.integer.sesl_day_number_disabled_alpha_light));
            typedArrayObtainStyledAttributes.recycle();
            this.f28808M = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_week_height);
            this.f28836h2 = resources.getDimensionPixelSize(R.dimen.sesl_date_picker_selected_day_circle_radius);
            this.f28837i2 = resources.getDimensionPixelSize(R.dimen.sesl_date_picker_selected_day_circle_stroke);
            this.f28819V1 = resources.getDimensionPixelSize(R.dimen.sesl_date_picker_day_number_text_size);
            this.f28813Q = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_width);
            this.f28853x2 = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_view_padding);
            C6593h0 c6593h0 = new C6593h0(this, this);
            this.f28816S2 = c6593h0;
            AbstractC3898n0.m11322h(this, c6593h0);
            setImportantForAccessibility(1);
            this.f28818U2 = true;
            this.f28832d3 = resources.getDimensionPixelSize(R.dimen.sesl_number_picker_focus_stroke_corner_radius);
            this.f28834e3 = resources.getDimensionPixelSize(R.dimen.sesl_number_picker_focus_stroke_width);
            setFocusable(true);
            setDefaultFocusHighlightEnabled(false);
            if (AbstractC11782k8.m21092d(context)) {
                this.f28825a = resources.getInteger(R.integer.sesl_day_number_theme_disabled_alpha);
            }
            this.f28827b = resources.getInteger(R.integer.sesl_day_number_theme_disabled_alpha);
            this.f28829c = resources.getInteger(R.integer.sesl_date_picker_abnormal_start_end_date_background_alpha);
            m14659g();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m14652e(int i11, int i12) {
        switch (i11) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
                return 31;
            case 1:
                if (i12 % 4 == 0) {
                    return (i12 % 100 != 0 || i12 % SeslTokenTypography.FontWeight.basic_token_sys_font_weight_400_regular == 0) ? 29 : 28;
                }
                return 28;
            case 3:
            case 5:
            case 8:
            case 10:
                return 30;
            default:
                throw new IllegalArgumentException("Invalid Month");
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m14653j() {
        byte directionality;
        Locale locale = Locale.getDefault();
        return !"ur".equals(locale.getLanguage()) && ((directionality = Character.getDirectionality(locale.getDisplayName(locale).charAt(0))) == 1 || directionality == 2);
    }

    /* JADX INFO: renamed from: a */
    public final void m14654a() {
        C6593h0 c6593h0 = this.f28816S2;
        int i11 = c6593h0.f24627h;
        if (i11 != Integer.MIN_VALUE) {
            c6593h0.getAccessibilityNodeProvider(c6593h0.f28790p).mo11167d(i11, 128, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m14655b(Canvas canvas, int i11) {
        if (isFocused() && this.f28823Y2 == i11) {
            int i12 = this.f28808M;
            int i13 = this.f28813Q / 7;
            int iM14656c = m14656c() + (i11 - 1);
            int i14 = iM14656c / 7;
            int i15 = ((iM14656c % 7) * i13) + this.f28853x2;
            int i16 = i14 * i12;
            Rect rect = this.f28830c3;
            rect.set(i15, i16, i13 + i15, i12 + i16);
            if (SeslStrokeDrawable.m823g()) {
                this.f28828b3.setBounds(rect);
                this.f28828b3.setState(getDrawableState());
                this.f28828b3.draw(canvas);
            } else {
                this.f28826a3.setBounds(rect);
                this.f28826a3.setState(getDrawableState());
                this.f28826a3.draw(canvas);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m14656c() {
        int i11 = this.f28852w2;
        int i12 = this.f28855z2;
        if (i11 < i12) {
            i11 += 7;
        }
        return i11 - i12;
    }

    /* JADX INFO: renamed from: d */
    public final int m14657d(float f11, float f12) {
        if (this.f28831d) {
            f11 = this.f28813Q - f11;
        }
        int i11 = this.f28853x2;
        float f13 = i11;
        if (f11 < f13) {
            return Integer.MIN_VALUE;
        }
        int i12 = this.f28813Q;
        if (f11 > i11 + i12) {
            return Integer.MIN_VALUE;
        }
        return ((((int) f12) / this.f28808M) * 7) + (((int) (((f11 - f13) * 7.0f) / i12)) - m14656c()) + 1;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f28816S2.m12765d(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    /* JADX INFO: renamed from: f */
    public final void m14658f(int i11, boolean z9) {
        int i12;
        boolean z11;
        int i13;
        if (!this.f28821W2 || i11 >= this.f28795B2) {
            if (!this.f28822X2 || i11 <= this.f28796C2) {
                int i14 = this.f28806L;
                int i15 = this.f28801H;
                if (i11 <= 0) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.clear();
                    calendar.set(this.f28806L, this.f28801H, 1);
                    calendar.add(5, i11 - 1);
                    int i16 = calendar.get(1);
                    i12 = calendar.get(2);
                    i13 = calendar.get(5);
                    i14 = i16;
                    z11 = true;
                } else if (i11 > this.f28794A2) {
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.clear();
                    calendar2.set(this.f28806L, this.f28801H, this.f28794A2);
                    calendar2.add(5, i11 - this.f28794A2);
                    int i17 = calendar2.get(1);
                    i12 = calendar2.get(2);
                    i13 = calendar2.get(5);
                    i14 = i17;
                    z11 = false;
                } else {
                    i12 = i15;
                    z11 = false;
                    i13 = i11;
                }
                if (z9) {
                    f28791f3 = i13;
                    f28792g3 = i12;
                    f28793h3 = i14;
                }
                if (i11 <= 0 || i11 > this.f28794A2) {
                    m14663l(i14, i12, i13, z11);
                    return;
                }
                int i18 = this.f28806L;
                int i19 = this.f28801H;
                if (this.f28817T2 != null) {
                    playSoundEffect(0);
                    this.f28817T2.m1565m(this, i18, i19, i11);
                }
                this.f28816S2.m12771n(m14656c() + i11, 1);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m14659g() {
        Paint paint = new Paint();
        this.f28802H2 = paint;
        boolean z9 = true;
        paint.setAntiAlias(true);
        this.f28802H2.setColor(this.f28848s2);
        Paint paint2 = this.f28802H2;
        Paint.Align align = Paint.Align.CENTER;
        paint2.setTextAlign(align);
        Paint paint3 = this.f28802H2;
        float f11 = this.f28837i2;
        paint3.setStrokeWidth(f11);
        this.f28802H2.setFakeBoldText(true);
        Paint paint4 = this.f28802H2;
        Paint.Style style = Paint.Style.FILL;
        paint4.setStyle(style);
        Paint paint5 = new Paint(this.f28802H2);
        this.f28803I2 = paint5;
        int i11 = this.f28844p2;
        paint5.setColor(i11);
        this.f28803I2.setAlpha(this.f28829c);
        Paint paint6 = new Paint();
        this.f28799F2 = paint6;
        paint6.setAntiAlias(true);
        this.f28799F2.setTextSize(this.f28819V1);
        this.f28799F2.setTypeface(this.f28835f);
        this.f28799F2.setTextAlign(align);
        this.f28799F2.setStyle(style);
        this.f28799F2.setFakeBoldText(false);
        Paint paint7 = new Paint(this.f28799F2);
        this.f28800G2 = paint7;
        paint7.setTypeface(this.f28847s);
        Paint paint8 = new Paint(this.f28799F2);
        this.f28804J2 = paint8;
        paint8.setColor(i11);
        this.f28804J2.setAntiAlias(true);
        this.f28804J2.setStrokeWidth(f11);
        this.f28804J2.setStyle(Paint.Style.STROKE);
        this.f28805K2 = new Paint(this.f28802H2);
        this.f28807L2 = new Paint(this.f28799F2);
        this.f28809M2 = new Paint(this.f28802H2);
        m14664m();
        Context context = this.f28833e;
        boolean z11 = Settings.Global.getInt(context.getContentResolver(), "bold_text", 0) != 0;
        this.f28798E2 = z11;
        if (z11) {
            this.f28799F2.setFakeBoldText(true);
            this.f28802H2.setFakeBoldText(true);
            this.f28807L2.setFakeBoldText(true);
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(android.R.attr.isLightTheme, typedValue, true) && typedValue.data == 0) {
            z9 = false;
        }
        int color = context.getColor(z9 ? R.color.sesl_focus_stroke_inner_color_light : R.color.sesl_focus_stroke_inner_color_dark);
        SeslStrokeDrawable seslStrokeDrawable = new SeslStrokeDrawable(context, (Drawable) null);
        this.f28828b3 = seslStrokeDrawable;
        seslStrokeDrawable.f1491Z.f44975u = (int[]) SeslStrokeDrawable.f1483o2.clone();
        seslStrokeDrawable.f1498h2 = StateSet.stateSetMatches(seslStrokeDrawable.f1491Z.f44975u, seslStrokeDrawable.getState());
        seslStrokeDrawable.invalidateSelf();
        SeslStrokeDrawable seslStrokeDrawable2 = this.f28828b3;
        C11607b c11607b = seslStrokeDrawable2.f1491Z;
        if (c11607b.f44958d != color) {
            c11607b.f44958d = color;
            seslStrokeDrawable2.m840t();
            seslStrokeDrawable2.invalidateSelf();
        }
        this.f28828b3.m836n(this.f28834e3);
        SeslStrokeDrawable seslStrokeDrawable3 = this.f28828b3;
        float f12 = this.f28832d3;
        seslStrokeDrawable3.m838p(f12);
        int color2 = context.getColor(z9 ? R.color.sesl_ripple_color_light : R.color.sesl_ripple_color_dark);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.f28826a3 = gradientDrawable;
        gradientDrawable.setShape(0);
        this.f28826a3.setColor(color2);
        this.f28826a3.setAlpha(Math.round(204.0f));
        this.f28826a3.setCornerRadius(f12);
    }

    /* JADX INFO: renamed from: h */
    public final boolean m14660h() {
        int i11 = this.f28806L;
        int i12 = this.f28841m2;
        return (i11 == i12 && this.f28801H == this.f28842n2 - 1) || (i11 == i12 - 1 && this.f28801H == 11 && this.f28842n2 == 0);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m14661i() {
        int i11 = this.f28806L;
        int i12 = this.f28838j2;
        return (i11 == i12 && this.f28801H == this.f28839k2 + 1) || (i11 == i12 + 1 && this.f28801H == 0 && this.f28839k2 == 11);
    }

    /* JADX INFO: renamed from: k */
    public final boolean m14662k(int i11, int i12, int i13) {
        Calendar calendar = this.f28815R2;
        return calendar.get(1) == i11 && calendar.get(2) == i12 && calendar.get(5) == i13;
    }

    /* JADX INFO: renamed from: l */
    public final void m14663l(int i11, int i12, int i13, boolean z9) {
        Calendar calendar = this.f28814Q2;
        calendar.clear();
        calendar.set(i11, i12, i13);
        if (z9) {
            Calendar calendar2 = Calendar.getInstance();
            calendar2.clear();
            calendar2.set(this.f28811O2.get(1), this.f28811O2.get(2), this.f28811O2.get(5));
            if (calendar.before(calendar2)) {
                return;
            }
        } else if (calendar.after(this.f28812P2)) {
            return;
        }
        if (this.f28820V2 != null) {
            playSoundEffect(0);
            SeslDatePicker seslDatePicker = this.f28820V2;
            C6586e c6586e = seslDatePicker.f2322J2;
            seslDatePicker.f2349d = true;
            C6595i0 c6595i0 = (C6595i0) c6586e.f28765c.get((i12 - seslDatePicker.getMinMonth()) + ((i11 - seslDatePicker.getMinYear()) * 12));
            seslDatePicker.f2372t2 = c6595i0 == null ? 1 : c6595i0.f28852w2 - (c6595i0.f28855z2 - 1);
            seslDatePicker.m1565m(this, i11, i12, i13);
            seslDatePicker.m1569r(true);
        }
        this.f28816S2.m12771n(i13, 1);
    }

    /* JADX INFO: renamed from: m */
    public final void m14664m() {
        this.f28805K2.setColor(0);
        this.f28807L2.setColor(0);
        this.f28809M2.setColor(0);
    }

    /* JADX INFO: renamed from: n */
    public final void m14665n(int i11, int i12, int i13, int i14, int i15, int i16, Calendar calendar, Calendar calendar2, int i17, int i18, int i19, int i21, int i22, int i23, int i24, int i25, int i26) {
        int i27;
        this.f28851v2 = i26;
        if (this.f28808M < 10) {
            this.f28808M = 10;
        }
        this.f28854y2 = i11;
        if (i12 >= 0 && i12 <= 11) {
            this.f28801H = i12;
        }
        this.f28806L = i13;
        Calendar calendar3 = this.f28810N2;
        calendar3.clear();
        calendar3.set(2, this.f28801H);
        calendar3.set(1, this.f28806L);
        calendar3.set(5, 1);
        this.f28811O2 = calendar;
        this.f28812P2 = calendar2;
        this.f28852w2 = calendar3.get(7);
        this.f28794A2 = m14652e(this.f28801H, this.f28806L);
        if (i14 < 1 || i14 > 7) {
            this.f28855z2 = calendar3.getFirstDayOfWeek();
        } else {
            this.f28855z2 = i14;
        }
        if (this.f28801H == calendar.get(2) && this.f28806L == calendar.get(1)) {
            i15 = calendar.get(5);
        }
        int i28 = (this.f28801H == calendar2.get(2) && this.f28806L == calendar2.get(1)) ? calendar2.get(5) : i16;
        if (i15 > 0 && i28 < 32) {
            this.f28795B2 = i15;
        }
        if (i28 > 0 && i28 < 32 && i28 >= i15) {
            this.f28796C2 = i28;
        }
        this.f28816S2.m12766g();
        this.f28838j2 = i17;
        this.f28839k2 = i18;
        this.f28840l2 = i19;
        this.f28841m2 = i22;
        this.f28842n2 = i23;
        this.f28843o2 = i24;
        if (this.f28806L == f28793h3 && this.f28801H == f28792g3 && (i27 = f28791f3) != -1) {
            this.f28823Y2 = i27;
            f28791f3 = -1;
            f28792g3 = -1;
            f28793h3 = -1;
            if (isAttachedToWindow()) {
                requestFocus();
            } else {
                post(new RunnableC4750h(17, this));
            }
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f28831d = m14653j();
        this.f28816S2.m12766g();
        Context context = this.f28833e;
        Resources resources = context.getResources();
        this.f28808M = resources.getDimensionPixelOffset(R.dimen.sesl_date_picker_calendar_week_height);
        this.f28836h2 = resources.getDimensionPixelSize(R.dimen.sesl_date_picker_selected_day_circle_radius);
        this.f28819V1 = resources.getDimensionPixelSize(R.dimen.sesl_date_picker_day_number_text_size);
        boolean z9 = this.f28798E2;
        boolean z11 = Settings.Global.getInt(context.getContentResolver(), "bold_text", 0) != 0;
        this.f28798E2 = z11;
        if (z9 != z11) {
            this.f28799F2.setFakeBoldText(z11);
            this.f28802H2.setFakeBoldText(this.f28798E2);
            this.f28807L2.setFakeBoldText(this.f28798E2);
        }
        m14659g();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0213 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0215  */
    /* JADX WARN: Code duplicated, block: B:109:0x021c  */
    /* JADX WARN: Code duplicated, block: B:10:0x0065  */
    /* JADX WARN: Code duplicated, block: B:110:0x021e  */
    /* JADX WARN: Code duplicated, block: B:112:0x024d  */
    /* JADX WARN: Code duplicated, block: B:114:0x0253  */
    /* JADX WARN: Code duplicated, block: B:116:0x025a  */
    /* JADX WARN: Code duplicated, block: B:117:0x025e  */
    /* JADX WARN: Code duplicated, block: B:121:0x028d  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:133:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:135:0x0307  */
    /* JADX WARN: Code duplicated, block: B:139:0x0313  */
    /* JADX WARN: Code duplicated, block: B:141:0x0317  */
    /* JADX WARN: Code duplicated, block: B:143:0x0326  */
    /* JADX WARN: Code duplicated, block: B:161:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:165:0x0404  */
    /* JADX WARN: Code duplicated, block: B:173:0x042b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0443  */
    /* JADX WARN: Code duplicated, block: B:177:0x0449  */
    /* JADX WARN: Code duplicated, block: B:184:0x0460  */
    /* JADX WARN: Code duplicated, block: B:186:0x0467  */
    /* JADX WARN: Code duplicated, block: B:189:0x048b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:190:0x0495  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:19:0x0076 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:225:0x0582  */
    /* JADX WARN: Code duplicated, block: B:251:0x02eb A[EDGE_INSN: B:251:0x02eb->B:131:0x02eb BREAK  A[LOOP:0: B:35:0x00ac->B:130:0x02cf], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:56:0x011f  */
    /* JADX WARN: Code duplicated, block: B:94:0x019e  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dc  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i11;
        boolean z9;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z11;
        int i17;
        int i18;
        float f11;
        int i19;
        int i21;
        float f12;
        int[] iArr;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        String str;
        int i27;
        boolean z12;
        int i28;
        Calendar calendar;
        int i29;
        String str2;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        Canvas canvas2;
        Paint paint;
        int i46;
        int i47;
        int i48;
        int i49;
        int i51;
        int i52;
        Paint paint2;
        Paint paint3;
        int i53;
        int i54;
        int i55;
        int i56;
        int i57;
        int i58;
        float f13;
        float f14;
        int i59;
        int i60;
        int i61;
        int i62;
        int i63;
        Canvas canvas3 = canvas;
        int i64 = (this.f28808M * 2) / 3;
        int i65 = this.f28813Q / 14;
        int iM14656c = m14656c();
        float f15 = this.f28819V1 / 2.7f;
        int i66 = this.f28838j2;
        float f16 = this.f28839k2;
        int i67 = this.f28840l2;
        int i68 = this.f28841m2;
        float f17 = this.f28842n2;
        int i69 = this.f28843o2;
        int i70 = this.f28806L;
        float f18 = this.f28801H;
        int i71 = 2;
        int i72 = (i66 * 10000) + ((int) (f16 * 100.0f));
        int i73 = (i68 * 10000) + ((int) (f17 * 100.0f));
        int i74 = (i70 * 10000) + ((int) (f18 * 100.0f));
        if (this.f28851v2 != 0) {
            i11 = 1;
            if (i72 + i67 > i73 + i69) {
                z9 = true;
            }
            if (z9) {
                i12 = -1;
                i13 = -1;
            } else {
                if (i66 != i68 && f16 == f17 && i70 == i66 && f18 == f16) {
                    i12 = i69;
                } else {
                    if (i72 >= i74 && i74 < i73 && (i70 != i68 || f18 != f17)) {
                        i12 = this.f28794A2 + 1;
                    } else if (i70 != i66 && f18 == f16) {
                        i12 = this.f28794A2 + 1;
                    } else if (i70 == i68 || f18 != f17) {
                        i12 = -1;
                        i13 = -1;
                    } else {
                        i12 = i69;
                    }
                    i13 = 0;
                }
                i13 = i67;
            }
            this.f28797D2 = AbstractC12522mb.m22031b(this);
            i14 = iM14656c;
            i15 = i64;
            i16 = 0;
            z11 = z9;
            i17 = i11;
            while (true) {
                i18 = this.f28794A2;
                f11 = f16;
                i19 = iM14656c;
                i21 = this.f28837i2;
                f12 = f18;
                iArr = this.f28850u2;
                i22 = this.f28825a;
                i23 = this.f28853x2;
                i24 = this.f28849t2;
                if (i17 <= i18) {
                    break;
                }
                if (this.f28831d) {
                    i49 = (6 - i14) * 2;
                } else {
                    i49 = i14 * 2;
                }
                i51 = ((i49 + 1) * i65) + i23;
                i52 = i65;
                this.f28799F2.setColor(iArr[(i14 + this.f28855z2) % 7]);
                if (i17 >= this.f28795B2 || i17 > this.f28796C2) {
                    this.f28799F2.setAlpha(i22);
                }
                paint2 = this.f28799F2;
                if (this.f28797D2 && paint2.getAlpha() != i22) {
                    this.f28800G2.setColor(this.f28799F2.getColor());
                    paint2 = this.f28800G2;
                }
                paint3 = paint2;
                m14664m();
                if (i17 >= this.f28795B2) {
                    int i75 = this.f28796C2;
                }
                if (z11) {
                    if ((i66 != i70 && f11 == f12 && i67 == i17 && ((i63 = this.f28851v2) == i71 || i63 == 3)) || (i68 == i70 && f17 == f12 && i69 == i17 && ((i60 = this.f28851v2) == i11 || i60 == 3))) {
                        canvas3.drawCircle(i51, i15 - f15, this.f28836h2, this.f28802H2);
                        paint3.setColor(i24);
                    }
                    if ((i68 != i70 && f17 == f12 && i69 == i17 && ((i62 = this.f28851v2) == 2 || i62 == 3)) || (i66 == i70 && f11 == f12 && i67 == i17 && ((i61 = this.f28851v2) == 1 || i61 == 3))) {
                        canvas3.drawCircle(i51, i15 - f15, this.f28836h2, this.f28803I2);
                    }
                    i15 = i15;
                    i69 = i69;
                    i67 = i67;
                    i57 = i68;
                    i55 = i12;
                    i58 = i52;
                    i54 = i13;
                    i66 = i66;
                    f12 = f12;
                    i51 = i51;
                    i70 = i70;
                } else {
                    i53 = i12;
                    i54 = i13;
                    if (i54 < i17) {
                        i55 = i53;
                        if (i17 < i55) {
                            float f19 = i51 - i52;
                            int i76 = this.f28836h2;
                            float f21 = (i15 - f15) - i76;
                            i66 = i66;
                            i67 = i67;
                            i69 = i69;
                            i56 = -1;
                            i51 = i51;
                            i15 = i15;
                            f12 = f12;
                            canvas3 = canvas;
                            canvas3.drawRect(f19, f21, (i52 * 2) + f19, (i76 * 2) + f21, this.f28802H2);
                            paint3.setColor(i24);
                        } else {
                            i56 = -1;
                        }
                        if (i54 == i56 && i54 == i55 && i17 == i54) {
                            canvas3.drawCircle(i51, i15 - f15, this.f28836h2, this.f28802H2);
                            paint3.setColor(i24);
                            i57 = i68;
                            i58 = i52;
                        } else if (i55 == i17) {
                            float f22 = i15 - f15;
                            if (this.f28831d) {
                                f14 = i51;
                            } else {
                                f14 = i51 - i52;
                            }
                            int i77 = this.f28836h2;
                            float f23 = f22 - i77;
                            i57 = i68;
                            i58 = i52;
                            canvas3.drawRect(f14, f23, i52 + f14, (i77 * 2) + f23, this.f28802H2);
                            canvas3.drawCircle(i51, f22, this.f28836h2, this.f28802H2);
                            paint3.setColor(i24);
                        } else {
                            i57 = i68;
                            i58 = i52;
                            if (i54 == i17) {
                                float f24 = i15 - f15;
                                if (this.f28831d) {
                                    f13 = i51 - i58;
                                } else {
                                    f13 = i51;
                                }
                                int i78 = this.f28836h2;
                                float f25 = f24 - i78;
                                canvas3.drawRect(f13, f25, i58 + f13, (i78 * 2) + f25, this.f28802H2);
                                canvas3.drawCircle(i51, f24, this.f28836h2, this.f28802H2);
                                paint3.setColor(i24);
                            }
                        }
                    } else {
                        i55 = i53;
                        i56 = -1;
                    }
                    if (i54 == i56) {
                        if (i55 == i17) {
                            float f26 = i15 - f15;
                            if (this.f28831d) {
                                f14 = i51;
                            } else {
                                f14 = i51 - i52;
                            }
                            int i79 = this.f28836h2;
                            float f27 = f26 - i79;
                            i57 = i68;
                            i58 = i52;
                            canvas3.drawRect(f14, f27, i52 + f14, (i79 * 2) + f27, this.f28802H2);
                            canvas3.drawCircle(i51, f26, this.f28836h2, this.f28802H2);
                            paint3.setColor(i24);
                        } else {
                            i57 = i68;
                            i58 = i52;
                            if (i54 == i17) {
                                float f28 = i15 - f15;
                                if (this.f28831d) {
                                    f13 = i51 - i58;
                                } else {
                                    f13 = i51;
                                }
                                int i710 = this.f28836h2;
                                float f29 = f28 - i710;
                                canvas3.drawRect(f13, f29, i58 + f13, (i710 * 2) + f29, this.f28802H2);
                                canvas3.drawCircle(i51, f28, this.f28836h2, this.f28802H2);
                                paint3.setColor(i24);
                            }
                        }
                    } else if (i55 == i17) {
                        float f210 = i15 - f15;
                        if (this.f28831d) {
                            f14 = i51;
                        } else {
                            f14 = i51 - i52;
                        }
                        int i711 = this.f28836h2;
                        float f211 = f210 - i711;
                        i57 = i68;
                        i58 = i52;
                        canvas3.drawRect(f14, f211, i52 + f14, (i711 * 2) + f211, this.f28802H2);
                        canvas3.drawCircle(i51, f210, this.f28836h2, this.f28802H2);
                        paint3.setColor(i24);
                    } else {
                        i57 = i68;
                        i58 = i52;
                        if (i54 == i17) {
                            float f212 = i15 - f15;
                            if (this.f28831d) {
                                f13 = i51 - i58;
                            } else {
                                f13 = i51;
                            }
                            int i712 = this.f28836h2;
                            float f213 = f212 - i712;
                            canvas3.drawRect(f13, f213, i58 + f13, (i712 * 2) + f213, this.f28802H2);
                            canvas3.drawCircle(i51, f212, this.f28836h2, this.f28802H2);
                            paint3.setColor(i24);
                        }
                    }
                }
                if (m14662k(this.f28806L, this.f28801H, i17)) {
                    canvas3.drawCircle(i51, i15 - f15, this.f28836h2 - (i21 / 2.0f), this.f28804J2);
                }
                if (this.f28851v2 == 0 && i17 == i55) {
                    paint3.setColor(i24);
                }
                m14655b(canvas3, i17);
                canvas3.drawText(String.format("%d", Integer.valueOf(i17)), i51, i15, paint3);
                i59 = i14 + 1;
                if (i59 == 7) {
                    i15 = this.f28808M + i15;
                    i16++;
                    i14 = 0;
                } else {
                    i14 = i59;
                    i15 = i15;
                }
                i17++;
                int i80 = i55;
                i13 = i54;
                i12 = i80;
                i65 = i58;
                i69 = i69;
                f16 = f11;
                iM14656c = i19;
                i70 = i70;
                f18 = f12;
                i66 = i66;
                i67 = i67;
                i68 = i57;
                i71 = 2;
                i11 = 1;
            }
            int i81 = i13;
            i25 = i12;
            i26 = i65;
            str = "%d";
            i27 = i21;
            z12 = this.f28822X2;
            i28 = this.f28827b;
            calendar = this.f28814Q2;
            if (!z12) {
                i35 = this.f28801H + 1;
                i36 = this.f28806L;
                if (i35 > 11) {
                    i36++;
                    i35 = 0;
                }
                i37 = i16;
                i38 = 1;
                while (i37 != 6) {
                    if (this.f28831d) {
                        i39 = (6 - i14) * 2;
                    } else {
                        i39 = i14 * 2;
                    }
                    i41 = ((i39 + 1) * i26) + i23;
                    String str3 = str;
                    i42 = i35;
                    this.f28799F2.setColor(iArr[(i14 + this.f28855z2) % 7]);
                    this.f28799F2.setAlpha(i28);
                    if (this.f28851v2 != 0 || i25 != this.f28794A2 + 1) {
                        i43 = i26;
                        i44 = i41;
                        i45 = i15;
                        canvas2 = canvas;
                    } else if (i38 < this.f28843o2 || !m14660h()) {
                        i43 = i26;
                        i44 = i41;
                        i45 = i15;
                        canvas2 = canvas;
                        float f31 = i44 - i43;
                        int i82 = this.f28836h2;
                        float f32 = (i45 - f15) - i82;
                        canvas2.drawRect(f31, f32, (i43 * 2) + f31, (i82 * 2) + f32, this.f28802H2);
                    } else if (i38 == this.f28843o2) {
                        float f33 = i15 - f15;
                        float f34 = this.f28831d ? i41 : i41 - i26;
                        int i83 = this.f28836h2;
                        int i84 = i15;
                        float f35 = f33 - i83;
                        i43 = i26;
                        i44 = i41;
                        i45 = i84;
                        canvas2 = canvas;
                        canvas2.drawRect(f34, f35, i26 + f34, (i83 * 2) + f35, this.f28802H2);
                        canvas2.drawCircle(i44, f33, this.f28836h2, this.f28802H2);
                    } else {
                        i43 = i26;
                        i44 = i41;
                        i45 = i15;
                        canvas2 = canvas;
                    }
                    calendar.clear();
                    calendar.set(i36, i42, i38);
                    if (calendar.after(this.f28812P2)) {
                        this.f28799F2.setAlpha(i22);
                    }
                    paint = this.f28799F2;
                    if (this.f28797D2 && paint.getAlpha() != i22) {
                        this.f28800G2.setColor(this.f28799F2.getColor());
                        paint = this.f28800G2;
                    }
                    m14664m();
                    if (m14662k(i36, i42, i38)) {
                        this.f28804J2.setAlpha(i28);
                        i27 = i27;
                        canvas2.drawCircle(i44, i45 - f15, this.f28836h2 - (i27 / 2.0f), this.f28804J2);
                    } else {
                        i27 = i27;
                    }
                    if (this.f28851v2 != 0) {
                        i47 = i25;
                        if (i47 == this.f28794A2 + 1 || (i38 > this.f28843o2 && m14660h())) {
                            i46 = i24;
                        } else {
                            i46 = i24;
                            paint.setColor(i46);
                        }
                    } else {
                        i46 = i24;
                        i47 = i25;
                    }
                    m14655b(canvas2, this.f28794A2 + i38);
                    int i85 = i46;
                    canvas2.drawText(String.format(str3, Integer.valueOf(i38)), i44, i45, paint);
                    i48 = i14 + 1;
                    if (i48 == 7) {
                        i15 = this.f28808M + i45;
                        i37++;
                        i14 = 0;
                    } else {
                        i14 = i48;
                        i15 = i45;
                    }
                    i38++;
                    i25 = i47;
                    str = str3;
                    i35 = i42;
                    i36 = i36;
                    i24 = i85;
                    i23 = i23;
                    i37 = i37;
                    i26 = i43;
                }
                canvas3 = canvas;
            }
            int i86 = i23;
            int i87 = i24;
            int i88 = i26;
            String str4 = str;
            if (i19 > 0 || this.f28821W2) {
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.clear();
            calendar2.set(this.f28806L, this.f28801H, 1);
            int i89 = i19;
            calendar2.add(5, -i89);
            int i90 = this.f28801H - 1;
            int i91 = this.f28806L;
            if (i90 < 0) {
                i91--;
                i29 = 11;
            } else {
                i29 = i90;
            }
            int i92 = i91;
            int i93 = calendar2.get(5);
            int i94 = 0;
            while (i94 < i89) {
                int i95 = (((this.f28831d ? (6 - i94) * 2 : i94 * 2) + 1) * i88) + i86;
                int i96 = (this.f28808M * 2) / 3;
                this.f28799F2.setColor(iArr[(this.f28855z2 + i94) % 7]);
                this.f28799F2.setAlpha(i28);
                if (this.f28851v2 == 0 || i81 != 0) {
                    str2 = str4;
                    i31 = i95;
                    i32 = i96;
                } else if (i93 > this.f28840l2 || !m14661i()) {
                    str2 = str4;
                    i31 = i95;
                    i32 = i96;
                    float f36 = i31 - i88;
                    int i97 = this.f28836h2;
                    float f37 = (i32 - f15) - i97;
                    canvas3.drawRect(f36, f37, (i88 * 2) + f36, (i97 * 2) + f37, this.f28802H2);
                } else if (i93 == this.f28840l2) {
                    float f38 = i96 - f15;
                    float f39 = this.f28831d ? i95 - i88 : i95;
                    int i98 = this.f28836h2;
                    float f41 = f38 - i98;
                    str2 = str4;
                    i31 = i95;
                    i32 = i96;
                    canvas3 = canvas;
                    canvas3.drawRect(f39, f41, i88 + f39, (i98 * 2) + f41, this.f28802H2);
                    canvas3.drawCircle(i31, f38, this.f28836h2, this.f28802H2);
                } else {
                    str2 = str4;
                    i31 = i95;
                    i32 = i96;
                }
                calendar.clear();
                calendar.set(i92, i29, i93);
                Calendar calendar3 = Calendar.getInstance();
                calendar3.clear();
                calendar3.set(this.f28811O2.get(1), this.f28811O2.get(2), this.f28811O2.get(5));
                if (calendar.before(this.f28811O2)) {
                    this.f28799F2.setAlpha(i22);
                }
                Paint paint4 = this.f28799F2;
                if (this.f28797D2 && paint4.getAlpha() != i22) {
                    this.f28800G2.setColor(this.f28799F2.getColor());
                    paint4 = this.f28800G2;
                }
                m14664m();
                if (m14662k(i92, i29, i93)) {
                    this.f28804J2.setAlpha(i28);
                    i33 = i27;
                    canvas3.drawCircle(i31, i32 - f15, this.f28836h2 - (i33 / 2.0f), this.f28804J2);
                } else {
                    i33 = i27;
                }
                if (this.f28851v2 == 0 || r7 != 0 || (i93 < this.f28840l2 && m14661i())) {
                    i34 = i87;
                } else {
                    i34 = i87;
                    paint4.setColor(i34);
                }
                m14655b(canvas3, (i94 - i89) + 1);
                str4 = str2;
                canvas3.drawText(String.format(str4, Integer.valueOf(i93)), i31, i32, paint4);
                i93++;
                i94++;
                i87 = i34;
                i27 = i33;
                i89 = i89;
            }
            return;
        }
        i11 = 1;
        z9 = false;
        if (z9) {
            i12 = -1;
            i13 = -1;
        } else if (i66 != i68) {
            if (i72 >= i74) {
                if (i70 != i66) {
                }
                if (i70 == i68) {
                }
                i12 = -1;
                i13 = -1;
            } else {
                if (i70 != i66) {
                }
                if (i70 == i68) {
                }
                i12 = -1;
                i13 = -1;
            }
        } else if (i72 >= i74) {
            if (i70 != i66) {
            }
            if (i70 == i68) {
            }
            i12 = -1;
            i13 = -1;
        } else {
            if (i70 != i66) {
            }
            if (i70 == i68) {
            }
            i12 = -1;
            i13 = -1;
        }
        this.f28797D2 = AbstractC12522mb.m22031b(this);
        i14 = iM14656c;
        i15 = i64;
        i16 = 0;
        z11 = z9;
        i17 = i11;
        while (true) {
            i18 = this.f28794A2;
            f11 = f16;
            i19 = iM14656c;
            i21 = this.f28837i2;
            f12 = f18;
            iArr = this.f28850u2;
            i22 = this.f28825a;
            i23 = this.f28853x2;
            i24 = this.f28849t2;
            if (i17 <= i18) {
                break;
                break;
            }
            if (this.f28831d) {
                i49 = (6 - i14) * 2;
            } else {
                i49 = i14 * 2;
            }
            i51 = ((i49 + 1) * i65) + i23;
            i52 = i65;
            this.f28799F2.setColor(iArr[(i14 + this.f28855z2) % 7]);
            if (i17 >= this.f28795B2) {
                this.f28799F2.setAlpha(i22);
            } else {
                this.f28799F2.setAlpha(i22);
            }
            paint2 = this.f28799F2;
            if (this.f28797D2) {
                this.f28800G2.setColor(this.f28799F2.getColor());
                paint2 = this.f28800G2;
            }
            paint3 = paint2;
            m14664m();
            if (i17 >= this.f28795B2) {
                int i713 = this.f28796C2;
            }
            if (z11) {
                if (i66 != i70) {
                }
                if (i68 != i70) {
                    canvas3.drawCircle(i51, i15 - f15, this.f28836h2, this.f28803I2);
                } else {
                    canvas3.drawCircle(i51, i15 - f15, this.f28836h2, this.f28803I2);
                }
                i15 = i15;
                i69 = i69;
                i67 = i67;
                i57 = i68;
                i55 = i12;
                i58 = i52;
                i54 = i13;
                i66 = i66;
                f12 = f12;
                i51 = i51;
                i70 = i70;
            } else {
                i53 = i12;
                i54 = i13;
                if (i54 < i17) {
                    i55 = i53;
                    if (i17 < i55) {
                        float f110 = i51 - i52;
                        int i714 = this.f28836h2;
                        float f214 = (i15 - f15) - i714;
                        i66 = i66;
                        i67 = i67;
                        i69 = i69;
                        i56 = -1;
                        i51 = i51;
                        i15 = i15;
                        f12 = f12;
                        canvas3 = canvas;
                        canvas3.drawRect(f110, f214, (i52 * 2) + f110, (i714 * 2) + f214, this.f28802H2);
                        paint3.setColor(i24);
                    } else {
                        i56 = -1;
                    }
                    if (i54 == i56) {
                        if (i55 == i17) {
                            float f215 = i15 - f15;
                            if (this.f28831d) {
                                f14 = i51;
                            } else {
                                f14 = i51 - i52;
                            }
                            int i715 = this.f28836h2;
                            float f216 = f215 - i715;
                            i57 = i68;
                            i58 = i52;
                            canvas3.drawRect(f14, f216, i52 + f14, (i715 * 2) + f216, this.f28802H2);
                            canvas3.drawCircle(i51, f215, this.f28836h2, this.f28802H2);
                            paint3.setColor(i24);
                        } else {
                            i57 = i68;
                            i58 = i52;
                            if (i54 == i17) {
                                float f217 = i15 - f15;
                                if (this.f28831d) {
                                    f13 = i51 - i58;
                                } else {
                                    f13 = i51;
                                }
                                int i716 = this.f28836h2;
                                float f218 = f217 - i716;
                                canvas3.drawRect(f13, f218, i58 + f13, (i716 * 2) + f218, this.f28802H2);
                                canvas3.drawCircle(i51, f217, this.f28836h2, this.f28802H2);
                                paint3.setColor(i24);
                            }
                        }
                    } else if (i55 == i17) {
                        float f219 = i15 - f15;
                        if (this.f28831d) {
                            f14 = i51;
                        } else {
                            f14 = i51 - i52;
                        }
                        int i717 = this.f28836h2;
                        float f2110 = f219 - i717;
                        i57 = i68;
                        i58 = i52;
                        canvas3.drawRect(f14, f2110, i52 + f14, (i717 * 2) + f2110, this.f28802H2);
                        canvas3.drawCircle(i51, f219, this.f28836h2, this.f28802H2);
                        paint3.setColor(i24);
                    } else {
                        i57 = i68;
                        i58 = i52;
                        if (i54 == i17) {
                            float f2111 = i15 - f15;
                            if (this.f28831d) {
                                f13 = i51 - i58;
                            } else {
                                f13 = i51;
                            }
                            int i718 = this.f28836h2;
                            float f2112 = f2111 - i718;
                            canvas3.drawRect(f13, f2112, i58 + f13, (i718 * 2) + f2112, this.f28802H2);
                            canvas3.drawCircle(i51, f2111, this.f28836h2, this.f28802H2);
                            paint3.setColor(i24);
                        }
                    }
                } else {
                    i55 = i53;
                    i56 = -1;
                }
                if (i54 == i56) {
                    if (i55 == i17) {
                        float f2113 = i15 - f15;
                        if (this.f28831d) {
                            f14 = i51;
                        } else {
                            f14 = i51 - i52;
                        }
                        int i719 = this.f28836h2;
                        float f2114 = f2113 - i719;
                        i57 = i68;
                        i58 = i52;
                        canvas3.drawRect(f14, f2114, i52 + f14, (i719 * 2) + f2114, this.f28802H2);
                        canvas3.drawCircle(i51, f2113, this.f28836h2, this.f28802H2);
                        paint3.setColor(i24);
                    } else {
                        i57 = i68;
                        i58 = i52;
                        if (i54 == i17) {
                            float f2115 = i15 - f15;
                            if (this.f28831d) {
                                f13 = i51 - i58;
                            } else {
                                f13 = i51;
                            }
                            int i7110 = this.f28836h2;
                            float f2116 = f2115 - i7110;
                            canvas3.drawRect(f13, f2116, i58 + f13, (i7110 * 2) + f2116, this.f28802H2);
                            canvas3.drawCircle(i51, f2115, this.f28836h2, this.f28802H2);
                            paint3.setColor(i24);
                        }
                    }
                } else if (i55 == i17) {
                    float f2117 = i15 - f15;
                    if (this.f28831d) {
                        f14 = i51;
                    } else {
                        f14 = i51 - i52;
                    }
                    int i7111 = this.f28836h2;
                    float f2118 = f2117 - i7111;
                    i57 = i68;
                    i58 = i52;
                    canvas3.drawRect(f14, f2118, i52 + f14, (i7111 * 2) + f2118, this.f28802H2);
                    canvas3.drawCircle(i51, f2117, this.f28836h2, this.f28802H2);
                    paint3.setColor(i24);
                } else {
                    i57 = i68;
                    i58 = i52;
                    if (i54 == i17) {
                        float f2119 = i15 - f15;
                        if (this.f28831d) {
                            f13 = i51 - i58;
                        } else {
                            f13 = i51;
                        }
                        int i7112 = this.f28836h2;
                        float f21110 = f2119 - i7112;
                        canvas3.drawRect(f13, f21110, i58 + f13, (i7112 * 2) + f21110, this.f28802H2);
                        canvas3.drawCircle(i51, f2119, this.f28836h2, this.f28802H2);
                        paint3.setColor(i24);
                    }
                }
            }
            if (m14662k(this.f28806L, this.f28801H, i17)) {
                canvas3.drawCircle(i51, i15 - f15, this.f28836h2 - (i21 / 2.0f), this.f28804J2);
            }
            if (this.f28851v2 == 0) {
                paint3.setColor(i24);
            }
            m14655b(canvas3, i17);
            canvas3.drawText(String.format("%d", Integer.valueOf(i17)), i51, i15, paint3);
            i59 = i14 + 1;
            if (i59 == 7) {
                i15 = this.f28808M + i15;
                i16++;
                i14 = 0;
            } else {
                i14 = i59;
                i15 = i15;
            }
            i17++;
            int i810 = i55;
            i13 = i54;
            i12 = i810;
            i65 = i58;
            i69 = i69;
            f16 = f11;
            iM14656c = i19;
            i70 = i70;
            f18 = f12;
            i66 = i66;
            i67 = i67;
            i68 = i57;
            i71 = 2;
            i11 = 1;
        }
        int i811 = i13;
        i25 = i12;
        i26 = i65;
        str = "%d";
        i27 = i21;
        z12 = this.f28822X2;
        i28 = this.f28827b;
        calendar = this.f28814Q2;
        if (!z12) {
            i35 = this.f28801H + 1;
            i36 = this.f28806L;
            if (i35 > 11) {
                i36++;
                i35 = 0;
            }
            i37 = i16;
            i38 = 1;
            while (i37 != 6) {
                if (this.f28831d) {
                    i39 = (6 - i14) * 2;
                } else {
                    i39 = i14 * 2;
                }
                i41 = ((i39 + 1) * i26) + i23;
                String str5 = str;
                i42 = i35;
                this.f28799F2.setColor(iArr[(i14 + this.f28855z2) % 7]);
                this.f28799F2.setAlpha(i28);
                if (this.f28851v2 != 0) {
                    i43 = i26;
                    i44 = i41;
                    i45 = i15;
                    canvas2 = canvas;
                } else {
                    i43 = i26;
                    i44 = i41;
                    i45 = i15;
                    canvas2 = canvas;
                }
                calendar.clear();
                calendar.set(i36, i42, i38);
                if (calendar.after(this.f28812P2)) {
                    this.f28799F2.setAlpha(i22);
                }
                paint = this.f28799F2;
                if (this.f28797D2) {
                    this.f28800G2.setColor(this.f28799F2.getColor());
                    paint = this.f28800G2;
                }
                m14664m();
                if (m14662k(i36, i42, i38)) {
                    this.f28804J2.setAlpha(i28);
                    i27 = i27;
                    canvas2.drawCircle(i44, i45 - f15, this.f28836h2 - (i27 / 2.0f), this.f28804J2);
                } else {
                    i27 = i27;
                }
                if (this.f28851v2 != 0) {
                    i47 = i25;
                    if (i47 == this.f28794A2 + 1) {
                        i46 = i24;
                    } else {
                        i46 = i24;
                    }
                } else {
                    i46 = i24;
                    i47 = i25;
                }
                m14655b(canvas2, this.f28794A2 + i38);
                int i812 = i46;
                canvas2.drawText(String.format(str5, Integer.valueOf(i38)), i44, i45, paint);
                i48 = i14 + 1;
                if (i48 == 7) {
                    i15 = this.f28808M + i45;
                    i37++;
                    i14 = 0;
                } else {
                    i14 = i48;
                    i15 = i45;
                }
                i38++;
                i25 = i47;
                str = str5;
                i35 = i42;
                i36 = i36;
                i24 = i812;
                i23 = i23;
                i37 = i37;
                i26 = i43;
            }
            canvas3 = canvas;
        }
        int i813 = i23;
        int i814 = i24;
        int i815 = i26;
        String str6 = str;
        if (i19 > 0) {
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z9, int i11, Rect rect) {
        int i12;
        super.onFocusChanged(z9, i11, rect);
        if (z9) {
            if (this.f28806L == f28793h3 && this.f28801H == f28792g3 && (i12 = f28791f3) != -1) {
                this.f28823Y2 = i12;
            }
            if (this.f28823Y2 == -1) {
                if (i11 == 130) {
                    this.f28823Y2 = 1;
                } else if (i11 == 33) {
                    this.f28823Y2 = this.f28794A2;
                } else {
                    int i13 = this.f28854y2;
                    this.f28823Y2 = i13 != -1 ? i13 : 1;
                }
            }
        } else if (f28791f3 == -1) {
            this.f28823Y2 = -1;
        }
        this.f28816S2.m12766g();
        invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x0039  */
    /* JADX WARN: Code duplicated, block: B:36:0x0059  */
    /* JADX WARN: Code duplicated, block: B:38:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0063  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        int i12;
        int iM14656c = m14656c();
        int i13 = this.f28823Y2;
        if (i13 == -1 && !isFocused() && (i13 = this.f28854y2) == -1) {
            i13 = 1;
        }
        int i14 = i13 + iM14656c;
        if (i11 == 62 || i11 == 66 || i11 == 160) {
            if (keyEvent.hasNoModifiers()) {
                m14658f(i13, true);
                return true;
            }
            i12 = i14;
        } else {
            switch (i11) {
                case 19:
                    if (!keyEvent.hasNoModifiers()) {
                        i12 = i14;
                    } else {
                        i12 = i14 - 7;
                    }
                    break;
                case 20:
                    if (!keyEvent.hasNoModifiers()) {
                        i12 = i14;
                    } else {
                        i12 = i14 + 7;
                    }
                    break;
                case 21:
                    if (!keyEvent.hasNoModifiers()) {
                        i12 = i14;
                    } else if (!this.f28831d) {
                        i12 = i14 - 1;
                    } else {
                        i12 = i14 + 1;
                    }
                    break;
                case 22:
                    if (!keyEvent.hasNoModifiers()) {
                        i12 = i14;
                    } else if (!this.f28831d) {
                        i12 = i14 + 1;
                    } else {
                        i12 = i14 - 1;
                    }
                    break;
                case 23:
                    if (keyEvent.hasNoModifiers()) {
                        m14658f(i13, true);
                        return true;
                    }
                    i12 = i14;
                    break;
                default:
                    return super.onKeyDown(i11, keyEvent);
            }
        }
        if (i12 != i14) {
            if (i12 >= 1 && i12 <= 42) {
                this.f28823Y2 = i12 - iM14656c;
                this.f28816S2.m12766g();
                invalidate();
                return true;
            }
            if (i11 == 21 || i11 == 22) {
                return true;
            }
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z9, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        boolean z11 = this.f28824Z2;
        C6593h0 c6593h0 = this.f28816S2;
        if (!z11 && this.f28823Y2 == -1 && (i16 = this.f28854y2) != -1) {
            c6593h0.m12771n(m14656c() + i16, SpenSettingSelectionInfo.FIND_TYPE_VIDEO);
        } else if (!z11 && (i15 = this.f28823Y2) != -1) {
            c6593h0.m12771n(m14656c() + i15, SpenSettingSelectionInfo.FIND_TYPE_VIDEO);
        }
        if (z9) {
            c6593h0.m12766g();
        }
        super.onLayout(z9, i11, i12, i13, i14);
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        int i13 = this.f28813Q;
        if (i13 != -1) {
            int size = View.MeasureSpec.getSize(i11);
            int mode = View.MeasureSpec.getMode(i11);
            if (mode == Integer.MIN_VALUE) {
                int iMin = Math.min(size, i13);
                this.f28813Q = iMin;
                i11 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
            } else if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
            } else {
                if (mode != 1073741824) {
                    throw new IllegalArgumentException(AbstractC8471a.m17545f(mode, "Unknown measure mode: "));
                }
                this.f28813Q = size;
            }
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        this.f28816S2.m12766g();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int iM14657d;
        if (motionEvent.getAction() == 1 && (iM14657d = m14657d(motionEvent.getX(), motionEvent.getY())) != Integer.MIN_VALUE) {
            if (iM14657d > 0) {
                this.f28823Y2 = iM14657d;
            }
            m14658f(iM14657d, false);
        }
        return true;
    }

    @Override // android.view.View
    public final void setAccessibilityDelegate(View.AccessibilityDelegate accessibilityDelegate) {
        if (this.f28818U2) {
            return;
        }
        super.setAccessibilityDelegate(accessibilityDelegate);
    }
}
