package p190ha;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.samsung.android.app.smartcapture.R;
import com.samsung.android.sdk.cover.ScoverState;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import p089da.AbstractC3985a;
import p145fb.C4724e;
import p420ra.AbstractC8939k;
import p474u9.AbstractC10248r8;

/* JADX INFO: renamed from: ha.c */
/* JADX INFO: loaded from: classes.dex */
public final class C5368c {

    /* JADX INFO: renamed from: a */
    public final C5367b f24885a;

    /* JADX INFO: renamed from: b */
    public final C5367b f24886b = new C5367b();

    /* JADX INFO: renamed from: c */
    public final float f24887c;

    /* JADX INFO: renamed from: d */
    public final float f24888d;

    /* JADX INFO: renamed from: e */
    public final float f24889e;

    /* JADX INFO: renamed from: f */
    public final float f24890f;

    /* JADX INFO: renamed from: g */
    public final float f24891g;

    /* JADX INFO: renamed from: h */
    public final float f24892h;

    /* JADX INFO: renamed from: i */
    public final int f24893i;

    /* JADX INFO: renamed from: j */
    public final int f24894j;

    /* JADX INFO: renamed from: k */
    public final int f24895k;

    /* JADX INFO: renamed from: l */
    public final int f24896l;

    public C5368c(Context context) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        C5367b c5367b = new C5367b();
        int i11 = c5367b.f24862a;
        if (i11 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i11);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e2) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i11));
                notFoundException.initCause(e2);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayM18235e = AbstractC8939k.m18235e(context, attributeSetAsAttributeSet, AbstractC3985a.f20718c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.f24887c = typedArrayM18235e.getDimensionPixelSize(5, -1);
        this.f24893i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f24894j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f24888d = typedArrayM18235e.getDimensionPixelSize(15, -1);
        this.f24889e = typedArrayM18235e.getDimension(13, resources.getDimension(R.dimen.m3_badge_size));
        this.f24891g = typedArrayM18235e.getDimension(18, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f24890f = typedArrayM18235e.getDimension(4, resources.getDimension(R.dimen.m3_badge_size));
        this.f24892h = typedArrayM18235e.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f24895k = typedArrayM18235e.getInt(25, 1);
        this.f24896l = typedArrayM18235e.getInt(2, 0);
        C5367b c5367b2 = this.f24886b;
        int i12 = c5367b.f24855L;
        c5367b2.f24855L = i12 == -2 ? ScoverState.TYPE_NFC_SMART_COVER : i12;
        int i13 = c5367b.f24857Q;
        if (i13 != -2) {
            c5367b2.f24857Q = i13;
        } else if (typedArrayM18235e.hasValue(24)) {
            this.f24886b.f24857Q = typedArrayM18235e.getInt(24, 0);
        } else {
            this.f24886b.f24857Q = -1;
        }
        String str = c5367b.f24856M;
        if (str != null) {
            this.f24886b.f24856M = str;
        } else if (typedArrayM18235e.hasValue(8)) {
            this.f24886b.f24856M = typedArrayM18235e.getString(8);
        }
        C5367b c5367b3 = this.f24886b;
        c5367b3.f24858V1 = c5367b.f24858V1;
        CharSequence charSequence = c5367b.f24868h2;
        c5367b3.f24868h2 = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        C5367b c5367b4 = this.f24886b;
        int i14 = c5367b.f24869i2;
        c5367b4.f24869i2 = i14 == 0 ? R.plurals.mtrl_badge_content_description : i14;
        int i15 = c5367b.f24870j2;
        c5367b4.f24870j2 = i15 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i15;
        Boolean bool = c5367b.f24872l2;
        c5367b4.f24872l2 = Boolean.valueOf(bool == null || bool.booleanValue());
        C5367b c5367b5 = this.f24886b;
        int i16 = c5367b.f24859X;
        c5367b5.f24859X = i16 == -2 ? typedArrayM18235e.getInt(22, -2) : i16;
        C5367b c5367b6 = this.f24886b;
        int i17 = c5367b.f24860Y;
        c5367b6.f24860Y = i17 == -2 ? typedArrayM18235e.getInt(23, -2) : i17;
        C5367b c5367b7 = this.f24886b;
        Integer num = c5367b.f24866e;
        c5367b7.f24866e = Integer.valueOf(num == null ? typedArrayM18235e.getResourceId(6, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        C5367b c5367b8 = this.f24886b;
        Integer num2 = c5367b.f24867f;
        c5367b8.f24867f = Integer.valueOf(num2 == null ? typedArrayM18235e.getResourceId(7, 0) : num2.intValue());
        C5367b c5367b9 = this.f24886b;
        Integer num3 = c5367b.f24879s;
        c5367b9.f24879s = Integer.valueOf(num3 == null ? typedArrayM18235e.getResourceId(16, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        C5367b c5367b10 = this.f24886b;
        Integer num4 = c5367b.f24854H;
        c5367b10.f24854H = Integer.valueOf(num4 == null ? typedArrayM18235e.getResourceId(17, 0) : num4.intValue());
        C5367b c5367b11 = this.f24886b;
        Integer num5 = c5367b.f24863b;
        c5367b11.f24863b = Integer.valueOf(num5 == null ? AbstractC10248r8.m19518a(context, typedArrayM18235e, 1).getDefaultColor() : num5.intValue());
        C5367b c5367b12 = this.f24886b;
        Integer num6 = c5367b.f24865d;
        c5367b12.f24865d = Integer.valueOf(num6 == null ? typedArrayM18235e.getResourceId(9, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = c5367b.f24864c;
        if (num7 != null) {
            this.f24886b.f24864c = num7;
        } else if (typedArrayM18235e.hasValue(10)) {
            this.f24886b.f24864c = Integer.valueOf(AbstractC10248r8.m19518a(context, typedArrayM18235e, 10).getDefaultColor());
        } else {
            this.f24886b.f24864c = Integer.valueOf(new C4724e(context, this.f24886b.f24865d.intValue()).f23054k.getDefaultColor());
        }
        C5367b c5367b13 = this.f24886b;
        Integer num8 = c5367b.f24871k2;
        c5367b13.f24871k2 = Integer.valueOf(num8 == null ? typedArrayM18235e.getInt(3, 8388661) : num8.intValue());
        C5367b c5367b14 = this.f24886b;
        Integer num9 = c5367b.f24873m2;
        c5367b14.f24873m2 = Integer.valueOf(num9 == null ? typedArrayM18235e.getDimensionPixelSize(12, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : num9.intValue());
        C5367b c5367b15 = this.f24886b;
        Integer num10 = c5367b.f24874n2;
        c5367b15.f24874n2 = Integer.valueOf(num10 == null ? typedArrayM18235e.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : num10.intValue());
        C5367b c5367b16 = this.f24886b;
        Integer num11 = c5367b.f24875o2;
        c5367b16.f24875o2 = Integer.valueOf(num11 == null ? typedArrayM18235e.getDimensionPixelOffset(19, 0) : num11.intValue());
        C5367b c5367b17 = this.f24886b;
        Integer num12 = c5367b.f24876p2;
        c5367b17.f24876p2 = Integer.valueOf(num12 == null ? typedArrayM18235e.getDimensionPixelOffset(26, 0) : num12.intValue());
        C5367b c5367b18 = this.f24886b;
        Integer num13 = c5367b.f24877q2;
        c5367b18.f24877q2 = Integer.valueOf(num13 == null ? typedArrayM18235e.getDimensionPixelOffset(20, c5367b18.f24875o2.intValue()) : num13.intValue());
        C5367b c5367b19 = this.f24886b;
        Integer num14 = c5367b.f24878r2;
        c5367b19.f24878r2 = Integer.valueOf(num14 == null ? typedArrayM18235e.getDimensionPixelOffset(27, c5367b19.f24876p2.intValue()) : num14.intValue());
        C5367b c5367b20 = this.f24886b;
        Integer num15 = c5367b.f24882u2;
        c5367b20.f24882u2 = Integer.valueOf(num15 == null ? typedArrayM18235e.getDimensionPixelOffset(21, 0) : num15.intValue());
        C5367b c5367b21 = this.f24886b;
        Integer num16 = c5367b.f24880s2;
        c5367b21.f24880s2 = Integer.valueOf(num16 == null ? 0 : num16.intValue());
        C5367b c5367b22 = this.f24886b;
        Integer num17 = c5367b.f24881t2;
        c5367b22.f24881t2 = Integer.valueOf(num17 == null ? 0 : num17.intValue());
        C5367b c5367b23 = this.f24886b;
        Boolean bool2 = c5367b.f24883v2;
        c5367b23.f24883v2 = Boolean.valueOf(bool2 == null ? typedArrayM18235e.getBoolean(0, false) : bool2.booleanValue());
        typedArrayM18235e.recycle();
        Locale locale = c5367b.f24861Z;
        if (locale == null) {
            this.f24886b.f24861Z = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.f24886b.f24861Z = locale;
        }
        this.f24885a = c5367b;
    }
}
