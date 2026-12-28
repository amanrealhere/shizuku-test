package p137f3;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.samsung.android.app.sdk.deepsky.objectcapture.p056ui.OCDHelperConstant;
import com.samsung.android.app.smartcapture.datastore.Configuration;
import com.samsung.android.lib.episode.EpisodeConstant;
import com.samsung.android.motionphoto.utils.p066ex.HeicXMPComposer;
import com.samsung.android.ocr.AbstractC2834b;
import com.samsung.android.ocr.MOCRLang;
import com.samsung.android.sivs.p073ai.sdkcommon.language.LlmServiceConst;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.xmlpull.v1.XmlPullParserException;
import p026b3.AbstractC0989a;
import p043c3.C1515a;
import p043c3.C1522h;
import p110e3.AbstractC4171a;

/* JADX INFO: renamed from: f3.r */
/* JADX INFO: loaded from: classes.dex */
public final class C4552r {

    /* JADX INFO: renamed from: d */
    public static final int[] f22419d = {0, 4, 8};

    /* JADX INFO: renamed from: e */
    public static final SparseIntArray f22420e;

    /* JADX INFO: renamed from: f */
    public static final SparseIntArray f22421f;

    /* JADX INFO: renamed from: a */
    public final HashMap f22422a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final boolean f22423b = true;

    /* JADX INFO: renamed from: c */
    public final HashMap f22424c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f22420e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f22421f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(101, 6);
        sparseIntArray.append(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER, 11);
        sparseIntArray.append(OCDHelperConstant.EFFECT_HEAVY_CLICK_TIC, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(MOCRLang.KANNADA, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(Configuration.ScreenAiEngineConfiguration.FORCEAFTERONEUI95_FIELD_NUMBER, 83);
        sparseIntArray2.append(Configuration.ScreenAiEngineConfiguration.FORCEAIVERSIONOVER20271_FIELD_NUMBER, 84);
        sparseIntArray2.append(LlmServiceConst.Error.Code.DEVICE_INIT_ERROR, 85);
        sparseIntArray2.append(101, 86);
        sparseIntArray2.append(94, 97);
    }

    /* JADX INFO: renamed from: d */
    public static int[] m11985d(C4535a c4535a, String str) {
        int iIntValue;
        String[] strArrSplit = str.split(",");
        Context context = c4535a.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < strArrSplit.length) {
            String strTrim = strArrSplit[i11].trim();
            Object obj = null;
            try {
                iIntValue = AbstractC4554t.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && c4535a.isInEditMode() && (c4535a.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) c4535a.getParent();
                if (strTrim != null) {
                    HashMap map = constraintLayout.f1438h2;
                    if (map != null && map.containsKey(strTrim)) {
                        obj = constraintLayout.f1438h2.get(strTrim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    iIntValue = ((Integer) obj).intValue();
                }
            }
            iArr[i12] = iIntValue;
            i11++;
            i12++;
        }
        return i12 != strArrSplit.length ? Arrays.copyOf(iArr, i12) : iArr;
    }

    /* JADX INFO: renamed from: e */
    public static C4547m m11986e(Context context, AttributeSet attributeSet, boolean z9) {
        int i11;
        int i12;
        C4547m c4547m = new C4547m();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z9 ? AbstractC4555u.f22427c : AbstractC4555u.f22425a);
        C4550p c4550p = c4547m.f22318b;
        C4551q c4551q = c4547m.f22321e;
        C4549o c4549o = c4547m.f22319c;
        C4548n c4548n = c4547m.f22320d;
        int[] iArr = f22419d;
        String[] strArr = AbstractC0989a.f4124a;
        SparseIntArray sparseIntArray = f22420e;
        if (z9) {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            C4546l c4546l = new C4546l();
            c4546l.f22305a = new int[10];
            c4546l.f22306b = new int[10];
            c4546l.f22307c = 0;
            c4546l.f22308d = new int[10];
            c4546l.f22309e = new float[10];
            c4546l.f22310f = 0;
            c4546l.f22311g = new int[5];
            c4546l.f22312h = new String[5];
            c4546l.f22313i = 0;
            c4546l.f22314j = new int[4];
            c4546l.f22315k = new boolean[4];
            c4546l.f22316l = 0;
            c4549o.getClass();
            c4548n.getClass();
            c4551q.getClass();
            int i13 = 0;
            while (i13 < indexCount) {
                int index = typedArrayObtainStyledAttributes.getIndex(i13);
                int i14 = indexCount;
                switch (f22421f.get(index)) {
                    case 2:
                        i12 = i13;
                        c4546l.m11977b(2, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22332I));
                        continue;
                        i13 = i12 + 1;
                        indexCount = i14;
                        break;
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 25:
                    case 26:
                    case 29:
                    case 30:
                    case 32:
                    case 33:
                    case 35:
                    case EpisodeConstant.B_VERSION_CODE /* 36 */:
                    case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                    case 88:
                    case 89:
                    case MOCRLang.DEVANAGARI /* 90 */:
                    case MOCRLang.HINDI /* 91 */:
                    case MOCRLang.MARATHI /* 92 */:
                    default:
                        StringBuilder sb2 = new StringBuilder("Unknown attribute 0x");
                        i12 = i13;
                        sb2.append(Integer.toHexString(index));
                        sb2.append("   ");
                        sb2.append(sparseIntArray.get(index));
                        Log.w("ConstraintSet", sb2.toString());
                        break;
                    case 5:
                        i12 = i13;
                        c4546l.m11978c(5, typedArrayObtainStyledAttributes.getString(index));
                        continue;
                        i13 = i12 + 1;
                        indexCount = i14;
                        break;
                    case 6:
                        i12 = i13;
                        c4546l.m11977b(6, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c4548n.f22326C));
                        break;
                    case 7:
                        i12 = i13;
                        c4546l.m11977b(7, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c4548n.f22327D));
                        break;
                    case 8:
                        i12 = i13;
                        c4546l.m11977b(8, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22333J));
                        break;
                    case 11:
                        i12 = i13;
                        c4546l.m11977b(11, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22339P));
                        break;
                    case 12:
                        i12 = i13;
                        c4546l.m11977b(12, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22340Q));
                        break;
                    case 13:
                        i12 = i13;
                        c4546l.m11977b(13, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22336M));
                        break;
                    case 14:
                        i12 = i13;
                        c4546l.m11977b(14, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22338O));
                        break;
                    case 15:
                        i12 = i13;
                        c4546l.m11977b(15, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22341R));
                        break;
                    case 16:
                        i12 = i13;
                        c4546l.m11977b(16, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22337N));
                        break;
                    case 17:
                        i12 = i13;
                        c4546l.m11977b(17, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c4548n.f22356d));
                        break;
                    case 18:
                        i12 = i13;
                        c4546l.m11977b(18, typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c4548n.f22358e));
                        break;
                    case 19:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4548n.f22360f), 19);
                        break;
                    case 20:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4548n.f22387w), 20);
                        break;
                    case 21:
                        i12 = i13;
                        c4546l.m11977b(21, typedArrayObtainStyledAttributes.getLayoutDimension(index, c4548n.f22354c));
                        break;
                    case 22:
                        i12 = i13;
                        c4546l.m11977b(22, iArr[typedArrayObtainStyledAttributes.getInt(index, c4550p.f22401a)]);
                        break;
                    case 23:
                        i12 = i13;
                        c4546l.m11977b(23, typedArrayObtainStyledAttributes.getLayoutDimension(index, c4548n.f22352b));
                        break;
                    case 24:
                        i12 = i13;
                        c4546l.m11977b(24, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22329F));
                        break;
                    case 27:
                        i12 = i13;
                        c4546l.m11977b(27, typedArrayObtainStyledAttributes.getInt(index, c4548n.f22328E));
                        break;
                    case 28:
                        i12 = i13;
                        c4546l.m11977b(28, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22330G));
                        break;
                    case 31:
                        i12 = i13;
                        c4546l.m11977b(31, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22334K));
                        break;
                    case 34:
                        i12 = i13;
                        c4546l.m11977b(34, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22331H));
                        break;
                    case 37:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4548n.f22388x), 37);
                        break;
                    case 38:
                        i12 = i13;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c4547m.f22317a);
                        c4547m.f22317a = resourceId;
                        c4546l.m11977b(38, resourceId);
                        break;
                    case 39:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4548n.f22344U), 39);
                        break;
                    case MOCRLang.KOREAN /* 40 */:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4548n.f22343T), 40);
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                        i12 = i13;
                        c4546l.m11977b(41, typedArrayObtainStyledAttributes.getInt(index, c4548n.f22345V));
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                        i12 = i13;
                        c4546l.m11977b(42, typedArrayObtainStyledAttributes.getInt(index, c4548n.f22346W));
                        break;
                    case 43:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4550p.f22403c), 43);
                        break;
                    case 44:
                        i12 = i13;
                        c4546l.m11979d(44, true);
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getDimension(index, c4551q.f22418m), 44);
                        break;
                    case 45:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4551q.f22407b), 45);
                        break;
                    case 46:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4551q.f22408c), 46);
                        break;
                    case 47:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4551q.f22409d), 47);
                        break;
                    case 48:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4551q.f22410e), 48);
                        break;
                    case 49:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getDimension(index, c4551q.f22411f), 49);
                        break;
                    case MOCRLang.CYRILLIC /* 50 */:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getDimension(index, c4551q.f22412g), 50);
                        break;
                    case 51:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getDimension(index, c4551q.f22414i), 51);
                        break;
                    case 52:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getDimension(index, c4551q.f22415j), 52);
                        break;
                    case MOCRLang.RUSSIAN /* 53 */:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getDimension(index, c4551q.f22416k), 53);
                        break;
                    case MOCRLang.SERBIAN /* 54 */:
                        i12 = i13;
                        c4546l.m11977b(54, typedArrayObtainStyledAttributes.getInt(index, c4548n.f22347X));
                        break;
                    case MOCRLang.UKRAINIAN /* 55 */:
                        i12 = i13;
                        c4546l.m11977b(55, typedArrayObtainStyledAttributes.getInt(index, c4548n.f22348Y));
                        break;
                    case 56:
                        i12 = i13;
                        c4546l.m11977b(56, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22349Z));
                        break;
                    case 57:
                        i12 = i13;
                        c4546l.m11977b(57, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22351a0));
                        break;
                    case 58:
                        i12 = i13;
                        c4546l.m11977b(58, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22353b0));
                        break;
                    case 59:
                        i12 = i13;
                        c4546l.m11977b(59, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22355c0));
                        break;
                    case 60:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4551q.f22406a), 60);
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                        i12 = i13;
                        c4546l.m11977b(62, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22324A));
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4548n.f22325B), 63);
                        break;
                    case 64:
                        i12 = i13;
                        c4546l.m11977b(64, m11987g(typedArrayObtainStyledAttributes, index, c4549o.f22392a));
                        break;
                    case 65:
                        i12 = i13;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            c4546l.m11978c(65, typedArrayObtainStyledAttributes.getString(index));
                        } else {
                            c4546l.m11978c(65, strArr[typedArrayObtainStyledAttributes.getInteger(index, 0)]);
                        }
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                        i12 = i13;
                        c4546l.m11977b(66, typedArrayObtainStyledAttributes.getInt(index, 0));
                        break;
                    case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4549o.f22396e), 67);
                        break;
                    case 68:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4550p.f22404d), 68);
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 69);
                        break;
                    case MOCRLang.JAPANESE /* 70 */:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, 1.0f), 70);
                        break;
                    case 71:
                        i12 = i13;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                        i12 = i13;
                        c4546l.m11977b(72, typedArrayObtainStyledAttributes.getInt(index, c4548n.f22361f0));
                        break;
                    case 73:
                        i12 = i13;
                        c4546l.m11977b(73, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22363g0));
                        break;
                    case 74:
                        i12 = i13;
                        c4546l.m11978c(74, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 75:
                        i12 = i13;
                        c4546l.m11979d(75, typedArrayObtainStyledAttributes.getBoolean(index, c4548n.f22377n0));
                        break;
                    case 76:
                        i12 = i13;
                        c4546l.m11977b(76, typedArrayObtainStyledAttributes.getInt(index, c4549o.f22394c));
                        break;
                    case 77:
                        i12 = i13;
                        c4546l.m11978c(77, typedArrayObtainStyledAttributes.getString(index));
                        break;
                    case 78:
                        i12 = i13;
                        c4546l.m11977b(78, typedArrayObtainStyledAttributes.getInt(index, c4550p.f22402b));
                        break;
                    case 79:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4549o.f22395d), 79);
                        break;
                    case 80:
                        i12 = i13;
                        c4546l.m11979d(80, typedArrayObtainStyledAttributes.getBoolean(index, c4548n.f22373l0));
                        break;
                    case 81:
                        i12 = i13;
                        c4546l.m11979d(81, typedArrayObtainStyledAttributes.getBoolean(index, c4548n.f22375m0));
                        break;
                    case 82:
                        i12 = i13;
                        c4546l.m11977b(82, typedArrayObtainStyledAttributes.getInteger(index, c4549o.f22393b));
                        break;
                    case 83:
                        i12 = i13;
                        c4546l.m11977b(83, m11987g(typedArrayObtainStyledAttributes, index, c4551q.f22413h));
                        break;
                    case 84:
                        i12 = i13;
                        c4546l.m11977b(84, typedArrayObtainStyledAttributes.getInteger(index, c4549o.f22398g));
                        break;
                    case 85:
                        i12 = i13;
                        c4546l.m11976a(typedArrayObtainStyledAttributes.getFloat(index, c4549o.f22397f), 85);
                        break;
                    case 86:
                        i12 = i13;
                        int i15 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i15 == 1) {
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            c4549o.f22400i = resourceId2;
                            c4546l.m11977b(89, resourceId2);
                            if (c4549o.f22400i != -1) {
                                c4546l.m11977b(88, -2);
                            }
                        } else if (i15 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            c4549o.f22399h = string;
                            c4546l.m11978c(90, string);
                            if (c4549o.f22399h.indexOf("/") > 0) {
                                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                c4549o.f22400i = resourceId3;
                                c4546l.m11977b(89, resourceId3);
                                c4546l.m11977b(88, -2);
                            } else {
                                c4546l.m11977b(88, -1);
                            }
                        } else {
                            c4546l.m11977b(88, typedArrayObtainStyledAttributes.getInteger(index, c4549o.f22400i));
                        }
                        break;
                    case 87:
                        i12 = i13;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                        break;
                    case MOCRLang.NEPALI /* 93 */:
                        i12 = i13;
                        c4546l.m11977b(93, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22335L));
                        break;
                    case 94:
                        i12 = i13;
                        c4546l.m11977b(94, typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c4548n.f22342S));
                        break;
                    case 95:
                        i12 = i13;
                        m11988h(c4546l, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 96:
                        i12 = i13;
                        m11988h(c4546l, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    case 97:
                        i12 = i13;
                        c4546l.m11977b(97, typedArrayObtainStyledAttributes.getInt(index, c4548n.f22379o0));
                        break;
                    case 98:
                        i12 = i13;
                        int i16 = AbstractC4171a.f21261n2;
                        if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index);
                        } else {
                            c4547m.f22317a = typedArrayObtainStyledAttributes.getResourceId(index, c4547m.f22317a);
                        }
                        break;
                    case 99:
                        i12 = i13;
                        c4546l.m11979d(99, typedArrayObtainStyledAttributes.getBoolean(index, c4548n.f22362g));
                        break;
                }
                i13 = i12 + 1;
                indexCount = i14;
            }
        } else {
            int i17 = 0;
            for (int indexCount2 = typedArrayObtainStyledAttributes.getIndexCount(); i17 < indexCount2; indexCount2 = i11) {
                int index2 = typedArrayObtainStyledAttributes.getIndex(i17);
                if (index2 != 1 && 23 != index2) {
                    if (24 != index2) {
                        c4549o.getClass();
                        c4548n.getClass();
                        c4551q.getClass();
                    }
                }
                switch (sparseIntArray.get(index2)) {
                    case 1:
                        i11 = indexCount2;
                        c4548n.f22380p = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22380p);
                        continue;
                        i17++;
                        break;
                    case 2:
                        i11 = indexCount2;
                        c4548n.f22332I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22332I);
                        continue;
                        i17++;
                        break;
                    case 3:
                        i11 = indexCount2;
                        c4548n.f22378o = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22378o);
                        continue;
                        i17++;
                        break;
                    case 4:
                        i11 = indexCount2;
                        c4548n.f22376n = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22376n);
                        continue;
                        i17++;
                        break;
                    case 5:
                        i11 = indexCount2;
                        c4548n.f22389y = typedArrayObtainStyledAttributes.getString(index2);
                        continue;
                        i17++;
                        break;
                    case 6:
                        i11 = indexCount2;
                        c4548n.f22326C = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c4548n.f22326C);
                        continue;
                        i17++;
                        break;
                    case 7:
                        i11 = indexCount2;
                        c4548n.f22327D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c4548n.f22327D);
                        continue;
                        i17++;
                        break;
                    case 8:
                        i11 = indexCount2;
                        c4548n.f22333J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22333J);
                        continue;
                        i17++;
                        break;
                    case 9:
                        i11 = indexCount2;
                        c4548n.f22386v = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22386v);
                        continue;
                        i17++;
                        break;
                    case 10:
                        i11 = indexCount2;
                        c4548n.f22385u = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22385u);
                        continue;
                        i17++;
                        break;
                    case 11:
                        i11 = indexCount2;
                        c4548n.f22339P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22339P);
                        continue;
                        i17++;
                        break;
                    case 12:
                        i11 = indexCount2;
                        c4548n.f22340Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22340Q);
                        continue;
                        i17++;
                        break;
                    case 13:
                        i11 = indexCount2;
                        c4548n.f22336M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22336M);
                        continue;
                        i17++;
                        break;
                    case 14:
                        i11 = indexCount2;
                        c4548n.f22338O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22338O);
                        continue;
                        i17++;
                        break;
                    case 15:
                        i11 = indexCount2;
                        c4548n.f22341R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22341R);
                        continue;
                        i17++;
                        break;
                    case 16:
                        i11 = indexCount2;
                        c4548n.f22337N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22337N);
                        continue;
                        i17++;
                        break;
                    case 17:
                        i11 = indexCount2;
                        c4548n.f22356d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c4548n.f22356d);
                        continue;
                        i17++;
                        break;
                    case 18:
                        i11 = indexCount2;
                        c4548n.f22358e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index2, c4548n.f22358e);
                        continue;
                        i17++;
                        break;
                    case 19:
                        i11 = indexCount2;
                        c4548n.f22360f = typedArrayObtainStyledAttributes.getFloat(index2, c4548n.f22360f);
                        continue;
                        i17++;
                        break;
                    case 20:
                        i11 = indexCount2;
                        c4548n.f22387w = typedArrayObtainStyledAttributes.getFloat(index2, c4548n.f22387w);
                        continue;
                        i17++;
                        break;
                    case 21:
                        i11 = indexCount2;
                        c4548n.f22354c = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c4548n.f22354c);
                        continue;
                        i17++;
                        break;
                    case 22:
                        i11 = indexCount2;
                        int i18 = typedArrayObtainStyledAttributes.getInt(index2, c4550p.f22401a);
                        c4550p.f22401a = i18;
                        c4550p.f22401a = iArr[i18];
                        continue;
                        i17++;
                        break;
                    case 23:
                        i11 = indexCount2;
                        c4548n.f22352b = typedArrayObtainStyledAttributes.getLayoutDimension(index2, c4548n.f22352b);
                        continue;
                        i17++;
                        break;
                    case 24:
                        i11 = indexCount2;
                        c4548n.f22329F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22329F);
                        continue;
                        i17++;
                        break;
                    case 25:
                        i11 = indexCount2;
                        c4548n.f22364h = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22364h);
                        continue;
                        i17++;
                        break;
                    case 26:
                        i11 = indexCount2;
                        c4548n.f22366i = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22366i);
                        continue;
                        i17++;
                        break;
                    case 27:
                        i11 = indexCount2;
                        c4548n.f22328E = typedArrayObtainStyledAttributes.getInt(index2, c4548n.f22328E);
                        continue;
                        i17++;
                        break;
                    case 28:
                        i11 = indexCount2;
                        c4548n.f22330G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22330G);
                        continue;
                        i17++;
                        break;
                    case 29:
                        i11 = indexCount2;
                        c4548n.f22368j = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22368j);
                        continue;
                        i17++;
                        break;
                    case 30:
                        i11 = indexCount2;
                        c4548n.f22370k = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22370k);
                        continue;
                        i17++;
                        break;
                    case 31:
                        i11 = indexCount2;
                        c4548n.f22334K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22334K);
                        continue;
                        i17++;
                        break;
                    case 32:
                        i11 = indexCount2;
                        c4548n.f22383s = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22383s);
                        continue;
                        i17++;
                        break;
                    case 33:
                        i11 = indexCount2;
                        c4548n.f22384t = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22384t);
                        continue;
                        i17++;
                        break;
                    case 34:
                        i11 = indexCount2;
                        c4548n.f22331H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22331H);
                        continue;
                        i17++;
                        break;
                    case 35:
                        i11 = indexCount2;
                        c4548n.f22374m = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22374m);
                        continue;
                        i17++;
                        break;
                    case EpisodeConstant.B_VERSION_CODE /* 36 */:
                        i11 = indexCount2;
                        c4548n.f22372l = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22372l);
                        continue;
                        i17++;
                        break;
                    case 37:
                        i11 = indexCount2;
                        c4548n.f22388x = typedArrayObtainStyledAttributes.getFloat(index2, c4548n.f22388x);
                        continue;
                        i17++;
                        break;
                    case 38:
                        i11 = indexCount2;
                        c4547m.f22317a = typedArrayObtainStyledAttributes.getResourceId(index2, c4547m.f22317a);
                        continue;
                        i17++;
                        break;
                    case 39:
                        i11 = indexCount2;
                        c4548n.f22344U = typedArrayObtainStyledAttributes.getFloat(index2, c4548n.f22344U);
                        continue;
                        i17++;
                        break;
                    case MOCRLang.KOREAN /* 40 */:
                        i11 = indexCount2;
                        c4548n.f22343T = typedArrayObtainStyledAttributes.getFloat(index2, c4548n.f22343T);
                        continue;
                        i17++;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETEXTEXTRACTION_FIELD_NUMBER /* 41 */:
                        i11 = indexCount2;
                        c4548n.f22345V = typedArrayObtainStyledAttributes.getInt(index2, c4548n.f22345V);
                        continue;
                        i17++;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLELAZYTEXTEXTRACTION_FIELD_NUMBER /* 42 */:
                        i11 = indexCount2;
                        c4548n.f22346W = typedArrayObtainStyledAttributes.getInt(index2, c4548n.f22346W);
                        continue;
                        i17++;
                        break;
                    case 43:
                        i11 = indexCount2;
                        c4550p.f22403c = typedArrayObtainStyledAttributes.getFloat(index2, c4550p.f22403c);
                        continue;
                        i17++;
                        break;
                    case 44:
                        i11 = indexCount2;
                        c4551q.f22417l = true;
                        c4551q.f22418m = typedArrayObtainStyledAttributes.getDimension(index2, c4551q.f22418m);
                        continue;
                        i17++;
                        break;
                    case 45:
                        i11 = indexCount2;
                        c4551q.f22407b = typedArrayObtainStyledAttributes.getFloat(index2, c4551q.f22407b);
                        continue;
                        i17++;
                        break;
                    case 46:
                        i11 = indexCount2;
                        c4551q.f22408c = typedArrayObtainStyledAttributes.getFloat(index2, c4551q.f22408c);
                        continue;
                        i17++;
                        break;
                    case 47:
                        i11 = indexCount2;
                        c4551q.f22409d = typedArrayObtainStyledAttributes.getFloat(index2, c4551q.f22409d);
                        continue;
                        i17++;
                        break;
                    case 48:
                        i11 = indexCount2;
                        c4551q.f22410e = typedArrayObtainStyledAttributes.getFloat(index2, c4551q.f22410e);
                        continue;
                        i17++;
                        break;
                    case 49:
                        i11 = indexCount2;
                        c4551q.f22411f = typedArrayObtainStyledAttributes.getDimension(index2, c4551q.f22411f);
                        continue;
                        i17++;
                        break;
                    case MOCRLang.CYRILLIC /* 50 */:
                        i11 = indexCount2;
                        c4551q.f22412g = typedArrayObtainStyledAttributes.getDimension(index2, c4551q.f22412g);
                        continue;
                        i17++;
                        break;
                    case 51:
                        i11 = indexCount2;
                        c4551q.f22414i = typedArrayObtainStyledAttributes.getDimension(index2, c4551q.f22414i);
                        continue;
                        i17++;
                        break;
                    case 52:
                        i11 = indexCount2;
                        c4551q.f22415j = typedArrayObtainStyledAttributes.getDimension(index2, c4551q.f22415j);
                        continue;
                        i17++;
                        break;
                    case MOCRLang.RUSSIAN /* 53 */:
                        i11 = indexCount2;
                        c4551q.f22416k = typedArrayObtainStyledAttributes.getDimension(index2, c4551q.f22416k);
                        continue;
                        i17++;
                        break;
                    case MOCRLang.SERBIAN /* 54 */:
                        i11 = indexCount2;
                        c4548n.f22347X = typedArrayObtainStyledAttributes.getInt(index2, c4548n.f22347X);
                        continue;
                        i17++;
                        break;
                    case MOCRLang.UKRAINIAN /* 55 */:
                        i11 = indexCount2;
                        c4548n.f22348Y = typedArrayObtainStyledAttributes.getInt(index2, c4548n.f22348Y);
                        continue;
                        i17++;
                        break;
                    case 56:
                        i11 = indexCount2;
                        c4548n.f22349Z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22349Z);
                        continue;
                        i17++;
                        break;
                    case 57:
                        i11 = indexCount2;
                        c4548n.f22351a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22351a0);
                        continue;
                        i17++;
                        break;
                    case 58:
                        i11 = indexCount2;
                        c4548n.f22353b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22353b0);
                        continue;
                        i17++;
                        break;
                    case 59:
                        i11 = indexCount2;
                        c4548n.f22355c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22355c0);
                        continue;
                        i17++;
                        break;
                    case 60:
                        i11 = indexCount2;
                        c4551q.f22406a = typedArrayObtainStyledAttributes.getFloat(index2, c4551q.f22406a);
                        continue;
                        i17++;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLEOBJECTDETECTION_FIELD_NUMBER /* 61 */:
                        i11 = indexCount2;
                        c4548n.f22390z = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22390z);
                        continue;
                        i17++;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULE_FIELD_NUMBER /* 62 */:
                        i11 = indexCount2;
                        c4548n.f22324A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22324A);
                        continue;
                        i17++;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLEWINESEARCHCAPSULEDISPLAYVIVINOINSTALLPOPUP_FIELD_NUMBER /* 63 */:
                        i11 = indexCount2;
                        c4548n.f22325B = typedArrayObtainStyledAttributes.getFloat(index2, c4548n.f22325B);
                        continue;
                        i17++;
                        break;
                    case 64:
                        i11 = indexCount2;
                        c4549o.f22392a = m11987g(typedArrayObtainStyledAttributes, index2, c4549o.f22392a);
                        continue;
                        i17++;
                        break;
                    case 65:
                        i11 = indexCount2;
                        if (typedArrayObtainStyledAttributes.peekValue(index2).type == 3) {
                            typedArrayObtainStyledAttributes.getString(index2);
                            c4549o.getClass();
                        } else {
                            String str = strArr[typedArrayObtainStyledAttributes.getInteger(index2, 0)];
                            c4549o.getClass();
                        }
                        i17++;
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDETECTION_FIELD_NUMBER /* 66 */:
                        i11 = indexCount2;
                        typedArrayObtainStyledAttributes.getInt(index2, 0);
                        c4549o.getClass();
                        continue;
                        i17++;
                        break;
                    case HeicXMPComposer.HEIC_SEF_XMP_PADDING /* 67 */:
                        i11 = indexCount2;
                        c4549o.f22396e = typedArrayObtainStyledAttributes.getFloat(index2, c4549o.f22396e);
                        break;
                    case 68:
                        i11 = indexCount2;
                        c4550p.f22404d = typedArrayObtainStyledAttributes.getFloat(index2, c4550p.f22404d);
                        break;
                    case Configuration.ScreenAiEngineConfiguration.ENABLETABLEDEWARP_FIELD_NUMBER /* 69 */:
                        i11 = indexCount2;
                        c4548n.f22357d0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case MOCRLang.JAPANESE /* 70 */:
                        i11 = indexCount2;
                        c4548n.f22359e0 = typedArrayObtainStyledAttributes.getFloat(index2, 1.0f);
                        break;
                    case 71:
                        i11 = indexCount2;
                        Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                        break;
                    case Configuration.ScreenAiEngineConfiguration.TABLESOLUTION_FIELD_NUMBER /* 72 */:
                        i11 = indexCount2;
                        c4548n.f22361f0 = typedArrayObtainStyledAttributes.getInt(index2, c4548n.f22361f0);
                        break;
                    case 73:
                        i11 = indexCount2;
                        c4548n.f22363g0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22363g0);
                        break;
                    case 74:
                        i11 = indexCount2;
                        c4548n.f22369j0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 75:
                        i11 = indexCount2;
                        c4548n.f22377n0 = typedArrayObtainStyledAttributes.getBoolean(index2, c4548n.f22377n0);
                        break;
                    case 76:
                        i11 = indexCount2;
                        c4549o.f22394c = typedArrayObtainStyledAttributes.getInt(index2, c4549o.f22394c);
                        break;
                    case 77:
                        i11 = indexCount2;
                        c4548n.f22371k0 = typedArrayObtainStyledAttributes.getString(index2);
                        break;
                    case 78:
                        i11 = indexCount2;
                        c4550p.f22402b = typedArrayObtainStyledAttributes.getInt(index2, c4550p.f22402b);
                        break;
                    case 79:
                        i11 = indexCount2;
                        c4549o.f22395d = typedArrayObtainStyledAttributes.getFloat(index2, c4549o.f22395d);
                        break;
                    case 80:
                        i11 = indexCount2;
                        c4548n.f22373l0 = typedArrayObtainStyledAttributes.getBoolean(index2, c4548n.f22373l0);
                        break;
                    case 81:
                        i11 = indexCount2;
                        c4548n.f22375m0 = typedArrayObtainStyledAttributes.getBoolean(index2, c4548n.f22375m0);
                        break;
                    case 82:
                        i11 = indexCount2;
                        c4549o.f22393b = typedArrayObtainStyledAttributes.getInteger(index2, c4549o.f22393b);
                        break;
                    case 83:
                        i11 = indexCount2;
                        c4551q.f22413h = m11987g(typedArrayObtainStyledAttributes, index2, c4551q.f22413h);
                        break;
                    case 84:
                        i11 = indexCount2;
                        c4549o.f22398g = typedArrayObtainStyledAttributes.getInteger(index2, c4549o.f22398g);
                        break;
                    case 85:
                        i11 = indexCount2;
                        c4549o.f22397f = typedArrayObtainStyledAttributes.getFloat(index2, c4549o.f22397f);
                        break;
                    case 86:
                        i11 = indexCount2;
                        int i19 = typedArrayObtainStyledAttributes.peekValue(index2).type;
                        if (i19 == 1) {
                            c4549o.f22400i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                        } else if (i19 == 3) {
                            String string2 = typedArrayObtainStyledAttributes.getString(index2);
                            c4549o.f22399h = string2;
                            if (string2.indexOf("/") > 0) {
                                c4549o.f22400i = typedArrayObtainStyledAttributes.getResourceId(index2, -1);
                            }
                        } else {
                            typedArrayObtainStyledAttributes.getInteger(index2, c4549o.f22400i);
                        }
                        break;
                    case 87:
                        i11 = indexCount2;
                        Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index2) + "   " + sparseIntArray.get(index2));
                        break;
                    case 88:
                    case 89:
                    case MOCRLang.DEVANAGARI /* 90 */:
                    default:
                        StringBuilder sb3 = new StringBuilder("Unknown attribute 0x");
                        i11 = indexCount2;
                        sb3.append(Integer.toHexString(index2));
                        sb3.append("   ");
                        sb3.append(sparseIntArray.get(index2));
                        Log.w("ConstraintSet", sb3.toString());
                        break;
                    case MOCRLang.HINDI /* 91 */:
                        i11 = indexCount2;
                        c4548n.f22381q = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22381q);
                        break;
                    case MOCRLang.MARATHI /* 92 */:
                        i11 = indexCount2;
                        c4548n.f22382r = m11987g(typedArrayObtainStyledAttributes, index2, c4548n.f22382r);
                        break;
                    case MOCRLang.NEPALI /* 93 */:
                        i11 = indexCount2;
                        c4548n.f22335L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22335L);
                        break;
                    case 94:
                        i11 = indexCount2;
                        c4548n.f22342S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index2, c4548n.f22342S);
                        break;
                    case 95:
                        i11 = indexCount2;
                        m11988h(c4548n, typedArrayObtainStyledAttributes, index2, 0);
                        continue;
                        i17++;
                        break;
                    case 96:
                        i11 = indexCount2;
                        m11988h(c4548n, typedArrayObtainStyledAttributes, index2, 1);
                        break;
                    case 97:
                        i11 = indexCount2;
                        c4548n.f22379o0 = typedArrayObtainStyledAttributes.getInt(index2, c4548n.f22379o0);
                        break;
                }
                i17++;
            }
            if (c4548n.f22369j0 != null) {
                c4548n.f22367i0 = null;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return c4547m;
    }

    /* JADX INFO: renamed from: g */
    public static int m11987g(TypedArray typedArray, int i11, int i12) {
        int resourceId = typedArray.getResourceId(i11, i12);
        return resourceId == -1 ? typedArray.getInt(i11, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX INFO: renamed from: h */
    public static void m11988h(Object obj, TypedArray typedArray, int i11, int i12) {
        int dimensionPixelSize;
        C4546l c4546l;
        C4548n c4548n;
        C4542h c4542h;
        if (obj == null) {
            return;
        }
        int i13 = typedArray.peekValue(i11).type;
        boolean z9 = true;
        int i14 = 0;
        if (i13 != 3) {
            if (i13 != 5) {
                dimensionPixelSize = typedArray.getInt(i11, 0);
                if (dimensionPixelSize == -4) {
                    i14 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z9 = false;
                }
                if (obj instanceof C4542h) {
                    c4542h = (C4542h) obj;
                    if (i12 == 0) {
                        ((ViewGroup.MarginLayoutParams) c4542h).width = i14;
                        c4542h.f22243W = z9;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c4542h).height = i14;
                        c4542h.f22244X = z9;
                        return;
                    }
                }
                if (obj instanceof C4548n) {
                    c4548n = (C4548n) obj;
                    if (i12 == 0) {
                        c4548n.f22352b = i14;
                        c4548n.f22373l0 = z9;
                        return;
                    } else {
                        c4548n.f22354c = i14;
                        c4548n.f22375m0 = z9;
                        return;
                    }
                }
                if (obj instanceof C4546l) {
                    c4546l = (C4546l) obj;
                    if (i12 == 0) {
                        c4546l.m11977b(23, i14);
                        c4546l.m11979d(80, z9);
                        return;
                    } else {
                        c4546l.m11977b(21, i14);
                        c4546l.m11979d(81, z9);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i11, 0);
            z9 = false;
            i14 = dimensionPixelSize;
            if (obj instanceof C4542h) {
                c4542h = (C4542h) obj;
                if (i12 == 0) {
                    ((ViewGroup.MarginLayoutParams) c4542h).width = i14;
                    c4542h.f22243W = z9;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) c4542h).height = i14;
                    c4542h.f22244X = z9;
                    return;
                }
            }
            if (obj instanceof C4548n) {
                c4548n = (C4548n) obj;
                if (i12 == 0) {
                    c4548n.f22352b = i14;
                    c4548n.f22373l0 = z9;
                    return;
                } else {
                    c4548n.f22354c = i14;
                    c4548n.f22375m0 = z9;
                    return;
                }
            }
            if (obj instanceof C4546l) {
                c4546l = (C4546l) obj;
                if (i12 == 0) {
                    c4546l.m11977b(23, i14);
                    c4546l.m11979d(80, z9);
                    return;
                } else {
                    c4546l.m11977b(21, i14);
                    c4546l.m11979d(81, z9);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i11);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof C4542h) {
                    C4542h c4542h2 = (C4542h) obj;
                    if (i12 == 0) {
                        ((ViewGroup.MarginLayoutParams) c4542h2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c4542h2).height = 0;
                    }
                    m11989i(c4542h2, strTrim2);
                    return;
                }
                if (obj instanceof C4548n) {
                    ((C4548n) obj).f22389y = strTrim2;
                    return;
                } else {
                    if (obj instanceof C4546l) {
                        ((C4546l) obj).m11978c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f11 = Float.parseFloat(strTrim2);
                    if (obj instanceof C4542h) {
                        C4542h c4542h3 = (C4542h) obj;
                        if (i12 == 0) {
                            ((ViewGroup.MarginLayoutParams) c4542h3).width = 0;
                            c4542h3.f22228H = f11;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c4542h3).height = 0;
                            c4542h3.f22229I = f11;
                            return;
                        }
                    }
                    if (obj instanceof C4548n) {
                        C4548n c4548n2 = (C4548n) obj;
                        if (i12 == 0) {
                            c4548n2.f22352b = 0;
                            c4548n2.f22344U = f11;
                            return;
                        } else {
                            c4548n2.f22354c = 0;
                            c4548n2.f22343T = f11;
                            return;
                        }
                    }
                    if (obj instanceof C4546l) {
                        C4546l c4546l2 = (C4546l) obj;
                        if (i12 == 0) {
                            c4546l2.m11977b(23, 0);
                            c4546l2.m11976a(f11, 39);
                            return;
                        } else {
                            c4546l2.m11977b(21, 0);
                            c4546l2.m11976a(f11, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof C4542h) {
                        C4542h c4542h4 = (C4542h) obj;
                        if (i12 == 0) {
                            ((ViewGroup.MarginLayoutParams) c4542h4).width = 0;
                            c4542h4.f22238R = fMax;
                            c4542h4.f22232L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) c4542h4).height = 0;
                            c4542h4.f22239S = fMax;
                            c4542h4.f22233M = 2;
                            return;
                        }
                    }
                    if (obj instanceof C4548n) {
                        C4548n c4548n3 = (C4548n) obj;
                        if (i12 == 0) {
                            c4548n3.f22352b = 0;
                            c4548n3.f22357d0 = fMax;
                            c4548n3.f22347X = 2;
                            return;
                        } else {
                            c4548n3.f22354c = 0;
                            c4548n3.f22359e0 = fMax;
                            c4548n3.f22348Y = 2;
                            return;
                        }
                    }
                    if (obj instanceof C4546l) {
                        C4546l c4546l3 = (C4546l) obj;
                        if (i12 == 0) {
                            c4546l3.m11977b(23, 0);
                            c4546l3.m11977b(54, 2);
                        } else {
                            c4546l3.m11977b(21, 0);
                            c4546l3.m11977b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m11989i(C4542h c4542h, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i11 = 0;
            int i12 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i11 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i12 = i11;
                i11 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i11);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i11, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f11 = Float.parseFloat(strSubstring3);
                        float f12 = Float.parseFloat(strSubstring4);
                        if (f11 > 0.0f && f12 > 0.0f) {
                            if (i12 == 1) {
                                Math.abs(f12 / f11);
                            } else {
                                Math.abs(f11 / f12);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        c4542h.f22227G = str;
    }

    /* JADX INFO: renamed from: j */
    public static String m11990j(int i11) {
        switch (i11) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: a */
    public final void m11991a(ConstraintLayout constraintLayout) {
        HashSet hashSet;
        int i11;
        int i12;
        HashMap map;
        String resourceEntryName;
        C4552r c4552r = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = c4552r.f22424c;
        HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = constraintLayout.getChildAt(i13);
            int id2 = childAt.getId();
            if (!map2.containsKey(Integer.valueOf(id2))) {
                StringBuilder sb2 = new StringBuilder("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sb2.append(resourceEntryName);
                Log.w("ConstraintSet", sb2.toString());
            } else {
                if (c4552r.f22423b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1) {
                    if (map2.containsKey(Integer.valueOf(id2))) {
                        hashSet2.remove(Integer.valueOf(id2));
                        C4547m c4547m = (C4547m) map2.get(Integer.valueOf(id2));
                        if (c4547m != null) {
                            C4550p c4550p = c4547m.f22318b;
                            C4548n c4548n = c4547m.f22320d;
                            C4551q c4551q = c4547m.f22321e;
                            if (childAt instanceof C4535a) {
                                c4548n.f22365h0 = 1;
                                C4535a c4535a = (C4535a) childAt;
                                c4535a.setId(id2);
                                c4535a.setType(c4548n.f22361f0);
                                c4535a.setMargin(c4548n.f22363g0);
                                c4535a.setAllowsGoneWidget(c4548n.f22377n0);
                                int[] iArr = c4548n.f22367i0;
                                if (iArr != null) {
                                    c4535a.setReferencedIds(iArr);
                                } else {
                                    String str = c4548n.f22369j0;
                                    if (str != null) {
                                        int[] iArrM11985d = m11985d(c4535a, str);
                                        c4548n.f22367i0 = iArrM11985d;
                                        c4535a.setReferencedIds(iArrM11985d);
                                    }
                                }
                            }
                            C4542h c4542h = (C4542h) childAt.getLayoutParams();
                            c4542h.m11970a();
                            c4547m.m11980a(c4542h);
                            HashMap map3 = c4547m.f22322f;
                            Class<?> cls = childAt.getClass();
                            for (String str2 : map3.keySet()) {
                                C4538d c4538d = (C4538d) map3.get(str2);
                                HashSet hashSet3 = hashSet2;
                                String strM8492i = !c4538d.f22205a ? AbstractC2834b.m8492i("set", str2) : str2;
                                try {
                                    i12 = i13;
                                    try {
                                        int i14 = AbstractC4536b.f22204a[c4538d.f22206b.ordinal()];
                                        Class cls2 = Float.TYPE;
                                        Class cls3 = Integer.TYPE;
                                        switch (i14) {
                                            case 1:
                                                map = map3;
                                                cls.getMethod(strM8492i, cls3).invoke(childAt, Integer.valueOf(c4538d.f22207c));
                                                break;
                                            case 2:
                                                map = map3;
                                                cls.getMethod(strM8492i, Boolean.TYPE).invoke(childAt, Boolean.valueOf(c4538d.f22210f));
                                                break;
                                            case 3:
                                                map = map3;
                                                cls.getMethod(strM8492i, CharSequence.class).invoke(childAt, c4538d.f22209e);
                                                break;
                                            case 4:
                                                map = map3;
                                                cls.getMethod(strM8492i, cls3).invoke(childAt, Integer.valueOf(c4538d.f22211g));
                                                break;
                                            case 5:
                                                Method method = cls.getMethod(strM8492i, Drawable.class);
                                                map = map3;
                                                try {
                                                    ColorDrawable colorDrawable = new ColorDrawable();
                                                    colorDrawable.setColor(c4538d.f22211g);
                                                    method.invoke(childAt, colorDrawable);
                                                } catch (IllegalAccessException e2) {
                                                    e = e2;
                                                    StringBuilder sbM8501r = AbstractC2834b.m8501r(" Custom Attribute \"", str2, "\" not found on ");
                                                    sbM8501r.append(cls.getName());
                                                    Log.e("TransitionLayout", sbM8501r.toString());
                                                    e.printStackTrace();
                                                } catch (NoSuchMethodException e11) {
                                                    e = e11;
                                                    Log.e("TransitionLayout", e.getMessage());
                                                    Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                                    Log.e("TransitionLayout", cls.getName() + " must have a method " + strM8492i);
                                                } catch (InvocationTargetException e12) {
                                                    e = e12;
                                                    StringBuilder sbM8501r2 = AbstractC2834b.m8501r(" Custom Attribute \"", str2, "\" not found on ");
                                                    sbM8501r2.append(cls.getName());
                                                    Log.e("TransitionLayout", sbM8501r2.toString());
                                                    e.printStackTrace();
                                                }
                                                break;
                                            case 6:
                                                cls.getMethod(strM8492i, cls3).invoke(childAt, Integer.valueOf(c4538d.f22207c));
                                                map = map3;
                                                break;
                                            case 7:
                                                cls.getMethod(strM8492i, cls2).invoke(childAt, Float.valueOf(c4538d.f22208d));
                                                map = map3;
                                                break;
                                            case 8:
                                                cls.getMethod(strM8492i, cls2).invoke(childAt, Float.valueOf(c4538d.f22208d));
                                                map = map3;
                                                break;
                                            default:
                                                map = map3;
                                                break;
                                        }
                                    } catch (IllegalAccessException e13) {
                                        e = e13;
                                        map = map3;
                                        StringBuilder sbM8501r3 = AbstractC2834b.m8501r(" Custom Attribute \"", str2, "\" not found on ");
                                        sbM8501r3.append(cls.getName());
                                        Log.e("TransitionLayout", sbM8501r3.toString());
                                        e.printStackTrace();
                                        hashSet2 = hashSet3;
                                        map3 = map;
                                        i13 = i12;
                                    } catch (NoSuchMethodException e14) {
                                        e = e14;
                                        map = map3;
                                        Log.e("TransitionLayout", e.getMessage());
                                        Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
                                        Log.e("TransitionLayout", cls.getName() + " must have a method " + strM8492i);
                                        hashSet2 = hashSet3;
                                        map3 = map;
                                        i13 = i12;
                                    } catch (InvocationTargetException e15) {
                                        e = e15;
                                        map = map3;
                                        StringBuilder sbM8501r4 = AbstractC2834b.m8501r(" Custom Attribute \"", str2, "\" not found on ");
                                        sbM8501r4.append(cls.getName());
                                        Log.e("TransitionLayout", sbM8501r4.toString());
                                        e.printStackTrace();
                                        hashSet2 = hashSet3;
                                        map3 = map;
                                        i13 = i12;
                                    }
                                } catch (IllegalAccessException e16) {
                                    e = e16;
                                    i12 = i13;
                                } catch (NoSuchMethodException e17) {
                                    e = e17;
                                    i12 = i13;
                                } catch (InvocationTargetException e18) {
                                    e = e18;
                                    i12 = i13;
                                }
                                hashSet2 = hashSet3;
                                map3 = map;
                                i13 = i12;
                            }
                            hashSet = hashSet2;
                            i11 = i13;
                            childAt.setLayoutParams(c4542h);
                            if (c4550p.f22402b == 0) {
                                childAt.setVisibility(c4550p.f22401a);
                            }
                            childAt.setAlpha(c4550p.f22403c);
                            childAt.setRotation(c4551q.f22406a);
                            childAt.setRotationX(c4551q.f22407b);
                            childAt.setRotationY(c4551q.f22408c);
                            childAt.setScaleX(c4551q.f22409d);
                            childAt.setScaleY(c4551q.f22410e);
                            if (c4551q.f22413h != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(c4551q.f22413h);
                                if (viewFindViewById != null) {
                                    float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                    float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left = right - childAt.getLeft();
                                        float top = bottom - childAt.getTop();
                                        childAt.setPivotX(left);
                                        childAt.setPivotY(top);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(c4551q.f22411f)) {
                                    childAt.setPivotX(c4551q.f22411f);
                                }
                                if (!Float.isNaN(c4551q.f22412g)) {
                                    childAt.setPivotY(c4551q.f22412g);
                                }
                            }
                            childAt.setTranslationX(c4551q.f22414i);
                            childAt.setTranslationY(c4551q.f22415j);
                            childAt.setTranslationZ(c4551q.f22416k);
                            if (c4551q.f22417l) {
                                childAt.setElevation(c4551q.f22418m);
                            }
                        }
                    } else {
                        hashSet = hashSet2;
                        i11 = i13;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id2);
                    }
                }
                i13 = i11 + 1;
                c4552r = this;
                hashSet2 = hashSet;
            }
            hashSet = hashSet2;
            i11 = i13;
            i13 = i11 + 1;
            c4552r = this;
            hashSet2 = hashSet;
        }
        for (Integer num : hashSet2) {
            C4547m c4547m2 = (C4547m) map2.get(num);
            if (c4547m2 != null) {
                C4548n c4548n2 = c4547m2.f22320d;
                if (c4548n2.f22365h0 == 1) {
                    Context context = constraintLayout.getContext();
                    C4535a c4535a2 = new C4535a(context);
                    c4535a2.f22212a = new int[32];
                    c4535a2.f22218s = new HashMap();
                    c4535a2.f22214c = context;
                    C1515a c1515a = new C1515a();
                    c1515a.f6091p0 = new C1522h[4];
                    c1515a.f6092q0 = 0;
                    c1515a.f6093r0 = 0;
                    c1515a.f6094s0 = true;
                    c1515a.f6095t0 = 0;
                    c1515a.f6096u0 = false;
                    c4535a2.f22203M = c1515a;
                    c4535a2.f22215d = c1515a;
                    c4535a2.m11969e();
                    c4535a2.setVisibility(8);
                    c4535a2.setId(num.intValue());
                    int[] iArr2 = c4548n2.f22367i0;
                    if (iArr2 != null) {
                        c4535a2.setReferencedIds(iArr2);
                    } else {
                        String str3 = c4548n2.f22369j0;
                        if (str3 != null) {
                            int[] iArrM11985d2 = m11985d(c4535a2, str3);
                            c4548n2.f22367i0 = iArrM11985d2;
                            c4535a2.setReferencedIds(iArrM11985d2);
                        }
                    }
                    c4535a2.setType(c4548n2.f22361f0);
                    c4535a2.setMargin(c4548n2.f22363g0);
                    C4556v c4556v = ConstraintLayout.f1426m2;
                    C4542h c4542h2 = new C4542h(-2, -2);
                    c4535a2.m11969e();
                    c4547m2.m11980a(c4542h2);
                    constraintLayout.addView(c4535a2, c4542h2);
                }
                if (c4548n2.f22350a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    C4556v c4556v2 = ConstraintLayout.f1426m2;
                    C4542h c4542h3 = new C4542h(-2, -2);
                    c4547m2.m11980a(c4542h3);
                    constraintLayout.addView(guideline, c4542h3);
                }
            }
        }
        for (int i15 = 0; i15 < childCount; i15++) {
            constraintLayout.getChildAt(i15);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11992b(ConstraintLayout constraintLayout) {
        int i11;
        HashMap map;
        HashMap map2;
        C4552r c4552r = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map3 = c4552r.f22424c;
        map3.clear();
        int i12 = 0;
        while (i12 < childCount) {
            View childAt = constraintLayout.getChildAt(i12);
            C4542h c4542h = (C4542h) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (c4552r.f22423b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!map3.containsKey(Integer.valueOf(id2))) {
                map3.put(Integer.valueOf(id2), new C4547m());
            }
            C4547m c4547m = (C4547m) map3.get(Integer.valueOf(id2));
            if (c4547m == null) {
                i11 = childCount;
                map = map3;
            } else {
                C4550p c4550p = c4547m.f22318b;
                C4548n c4548n = c4547m.f22320d;
                C4551q c4551q = c4547m.f22321e;
                HashMap map4 = new HashMap();
                Class<?> cls = childAt.getClass();
                HashMap map5 = c4552r.f22422a;
                for (String str : map5.keySet()) {
                    C4538d c4538d = (C4538d) map5.get(str);
                    int i13 = childCount;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map2 = map3;
                            try {
                                map4.put(str, new C4538d(c4538d, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                            } catch (IllegalAccessException e2) {
                                e = e2;
                                e.printStackTrace();
                            } catch (NoSuchMethodException e11) {
                                e = e11;
                                e.printStackTrace();
                            } catch (InvocationTargetException e12) {
                                e = e12;
                                e.printStackTrace();
                            }
                        } else {
                            map2 = map3;
                            map4.put(str, new C4538d(c4538d, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e13) {
                        e = e13;
                        map2 = map3;
                    } catch (NoSuchMethodException e14) {
                        e = e14;
                        map2 = map3;
                    } catch (InvocationTargetException e15) {
                        e = e15;
                        map2 = map3;
                    }
                    childCount = i13;
                    map3 = map2;
                }
                i11 = childCount;
                map = map3;
                c4547m.f22322f = map4;
                c4547m.f22317a = id2;
                c4548n.f22364h = c4542h.f22255e;
                c4548n.f22366i = c4542h.f22257f;
                c4548n.f22368j = c4542h.f22259g;
                c4548n.f22370k = c4542h.f22261h;
                c4548n.f22372l = c4542h.f22263i;
                c4548n.f22374m = c4542h.f22265j;
                c4548n.f22376n = c4542h.f22267k;
                c4548n.f22378o = c4542h.f22269l;
                c4548n.f22380p = c4542h.f22271m;
                c4548n.f22381q = c4542h.f22273n;
                c4548n.f22382r = c4542h.f22275o;
                c4548n.f22383s = c4542h.f22281s;
                c4548n.f22384t = c4542h.f22282t;
                c4548n.f22385u = c4542h.f22283u;
                c4548n.f22386v = c4542h.f22284v;
                c4548n.f22387w = c4542h.f22225E;
                c4548n.f22388x = c4542h.f22226F;
                c4548n.f22389y = c4542h.f22227G;
                c4548n.f22390z = c4542h.f22277p;
                c4548n.f22324A = c4542h.f22279q;
                c4548n.f22325B = c4542h.f22280r;
                c4548n.f22326C = c4542h.f22240T;
                c4548n.f22327D = c4542h.f22241U;
                c4548n.f22328E = c4542h.f22242V;
                c4548n.f22360f = c4542h.f22251c;
                c4548n.f22356d = c4542h.f22247a;
                c4548n.f22358e = c4542h.f22249b;
                c4548n.f22352b = ((ViewGroup.MarginLayoutParams) c4542h).width;
                c4548n.f22354c = ((ViewGroup.MarginLayoutParams) c4542h).height;
                c4548n.f22329F = ((ViewGroup.MarginLayoutParams) c4542h).leftMargin;
                c4548n.f22330G = ((ViewGroup.MarginLayoutParams) c4542h).rightMargin;
                c4548n.f22331H = ((ViewGroup.MarginLayoutParams) c4542h).topMargin;
                c4548n.f22332I = ((ViewGroup.MarginLayoutParams) c4542h).bottomMargin;
                c4548n.f22335L = c4542h.f22224D;
                c4548n.f22343T = c4542h.f22229I;
                c4548n.f22344U = c4542h.f22228H;
                c4548n.f22346W = c4542h.f22231K;
                c4548n.f22345V = c4542h.f22230J;
                c4548n.f22373l0 = c4542h.f22243W;
                c4548n.f22375m0 = c4542h.f22244X;
                c4548n.f22347X = c4542h.f22232L;
                c4548n.f22348Y = c4542h.f22233M;
                c4548n.f22349Z = c4542h.f22236P;
                c4548n.f22351a0 = c4542h.f22237Q;
                c4548n.f22353b0 = c4542h.f22234N;
                c4548n.f22355c0 = c4542h.f22235O;
                c4548n.f22357d0 = c4542h.f22238R;
                c4548n.f22359e0 = c4542h.f22239S;
                c4548n.f22371k0 = c4542h.f22245Y;
                c4548n.f22337N = c4542h.f22286x;
                c4548n.f22339P = c4542h.f22288z;
                c4548n.f22336M = c4542h.f22285w;
                c4548n.f22338O = c4542h.f22287y;
                c4548n.f22341R = c4542h.f22221A;
                c4548n.f22340Q = c4542h.f22222B;
                c4548n.f22342S = c4542h.f22223C;
                c4548n.f22379o0 = c4542h.f22246Z;
                c4548n.f22333J = c4542h.getMarginEnd();
                c4548n.f22334K = c4542h.getMarginStart();
                c4550p.f22401a = childAt.getVisibility();
                c4550p.f22403c = childAt.getAlpha();
                c4551q.f22406a = childAt.getRotation();
                c4551q.f22407b = childAt.getRotationX();
                c4551q.f22408c = childAt.getRotationY();
                c4551q.f22409d = childAt.getScaleX();
                c4551q.f22410e = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    c4551q.f22411f = pivotX;
                    c4551q.f22412g = pivotY;
                }
                c4551q.f22414i = childAt.getTranslationX();
                c4551q.f22415j = childAt.getTranslationY();
                c4551q.f22416k = childAt.getTranslationZ();
                if (c4551q.f22417l) {
                    c4551q.f22418m = childAt.getElevation();
                }
                if (childAt instanceof C4535a) {
                    C4535a c4535a = (C4535a) childAt;
                    c4548n.f22377n0 = c4535a.getAllowsGoneWidget();
                    c4548n.f22367i0 = c4535a.getReferencedIds();
                    c4548n.f22361f0 = c4535a.getType();
                    c4548n.f22363g0 = c4535a.getMargin();
                }
            }
            i12++;
            c4552r = this;
            childCount = i11;
            map3 = map;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11993c(int i11, int i12, int i13, int i14) {
        Integer numValueOf = Integer.valueOf(i11);
        HashMap map = this.f22424c;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i11), new C4547m());
        }
        C4547m c4547m = (C4547m) map.get(Integer.valueOf(i11));
        if (c4547m == null) {
            return;
        }
        C4548n c4548n = c4547m.f22320d;
        switch (i12) {
            case 1:
                if (i14 == 1) {
                    c4548n.f22364h = i13;
                    c4548n.f22366i = -1;
                    return;
                } else if (i14 == 2) {
                    c4548n.f22366i = i13;
                    c4548n.f22364h = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("left to " + m11990j(i14) + " undefined");
                }
            case 2:
                if (i14 == 1) {
                    c4548n.f22368j = i13;
                    c4548n.f22370k = -1;
                    return;
                } else if (i14 == 2) {
                    c4548n.f22370k = i13;
                    c4548n.f22368j = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m11990j(i14) + " undefined");
                }
            case 3:
                if (i14 == 3) {
                    c4548n.f22372l = i13;
                    c4548n.f22374m = -1;
                    c4548n.f22380p = -1;
                    c4548n.f22381q = -1;
                    c4548n.f22382r = -1;
                    return;
                }
                if (i14 != 4) {
                    throw new IllegalArgumentException("right to " + m11990j(i14) + " undefined");
                }
                c4548n.f22374m = i13;
                c4548n.f22372l = -1;
                c4548n.f22380p = -1;
                c4548n.f22381q = -1;
                c4548n.f22382r = -1;
                return;
            case 4:
                if (i14 == 4) {
                    c4548n.f22378o = i13;
                    c4548n.f22376n = -1;
                    c4548n.f22380p = -1;
                    c4548n.f22381q = -1;
                    c4548n.f22382r = -1;
                    return;
                }
                if (i14 != 3) {
                    throw new IllegalArgumentException("right to " + m11990j(i14) + " undefined");
                }
                c4548n.f22376n = i13;
                c4548n.f22378o = -1;
                c4548n.f22380p = -1;
                c4548n.f22381q = -1;
                c4548n.f22382r = -1;
                return;
            case 5:
                if (i14 == 5) {
                    c4548n.f22380p = i13;
                    c4548n.f22378o = -1;
                    c4548n.f22376n = -1;
                    c4548n.f22372l = -1;
                    c4548n.f22374m = -1;
                    return;
                }
                if (i14 == 3) {
                    c4548n.f22381q = i13;
                    c4548n.f22378o = -1;
                    c4548n.f22376n = -1;
                    c4548n.f22372l = -1;
                    c4548n.f22374m = -1;
                    return;
                }
                if (i14 != 4) {
                    throw new IllegalArgumentException("right to " + m11990j(i14) + " undefined");
                }
                c4548n.f22382r = i13;
                c4548n.f22378o = -1;
                c4548n.f22376n = -1;
                c4548n.f22372l = -1;
                c4548n.f22374m = -1;
                return;
            case 6:
                if (i14 == 6) {
                    c4548n.f22384t = i13;
                    c4548n.f22383s = -1;
                    return;
                } else if (i14 == 7) {
                    c4548n.f22383s = i13;
                    c4548n.f22384t = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m11990j(i14) + " undefined");
                }
            case 7:
                if (i14 == 7) {
                    c4548n.f22386v = i13;
                    c4548n.f22385u = -1;
                    return;
                } else if (i14 == 6) {
                    c4548n.f22385u = i13;
                    c4548n.f22386v = -1;
                    return;
                } else {
                    throw new IllegalArgumentException("right to " + m11990j(i14) + " undefined");
                }
            default:
                throw new IllegalArgumentException(m11990j(i12) + " to " + m11990j(i14) + " unknown");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m11994f(Context context, int i11) {
        XmlResourceParser xml = context.getResources().getXml(i11);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    C4547m c4547mM11986e = m11986e(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        c4547mM11986e.f22320d.f22350a = true;
                    }
                    this.f22424c.put(Integer.valueOf(c4547mM11986e.f22317a), c4547mM11986e);
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
