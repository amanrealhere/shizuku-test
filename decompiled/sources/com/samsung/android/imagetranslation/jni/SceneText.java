package com.samsung.android.imagetranslation.jni;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.Size;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.imagetranslation.common.LTTLogger;
import com.samsung.android.imagetranslation.geometry.SmallestSurroundingRectangle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class SceneText {
    private static final double FIRST_CHAR_LENGTH_LIMIT = 1.5d;
    private static final int MINIMUM_LINE_SIZE = 5;
    static final String TAG = "SceneText";
    private int blockType;
    private boolean hasOnlyNumber;
    private boolean isParagraphRendering;
    private int mBlockHeight;
    private int mBlockWidth;
    private int mDeviceOrientation;
    private double mMarginY;
    private Point[] mPaddedBoxPoly;
    private int mTextAlignment;
    private Point[] mTrackedPoly;
    private int mTrsTextHeight;
    private int mTrsTextWidth;
    private String trlUnit;
    private SceneTextType mType = null;
    private boolean mVerticalType = false;
    private double mArea = -1.0d;
    private ArrayList<String> mLangs = null;
    private Point[] mPoly = null;
    private String mValue = null;
    private int mComponentNum = 0;
    private CopyOnWriteArrayList<SceneText> mComponents = null;
    private int mGoogleBlockIdx = -1;
    private TextOrientation mOrient = TextOrientation.CCW_0;
    private String mTrsLang = null;
    private Point[] mTrsPoly = null;
    private String mTrsValue = null;
    private Bitmap mTrsTextMask = null;
    private Point[] mTrsTextMaskPoly = null;
    private Point[] mUpdatedTrsPoly = null;
    private float mFontSize = 0.0f;
    private ArrayList<String> mSplitTRSLines = new ArrayList<>();

    /* JADX INFO: renamed from: com.samsung.android.imagetranslation.jni.SceneText$1 */
    public static /* synthetic */ class C27561 {

        /* JADX INFO: renamed from: $SwitchMap$com$samsung$android$imagetranslation$jni$SceneText$SceneTextType */
        static final /* synthetic */ int[] f17842xa5ac0d5d;

        static {
            int[] iArr = new int[SceneTextType.values().length];
            f17842xa5ac0d5d = iArr;
            try {
                iArr[SceneTextType.PARAGRAPH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17842xa5ac0d5d[SceneTextType.LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17842xa5ac0d5d[SceneTextType.WORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum SceneTextType {
        PARAGRAPH,
        LINE,
        WORD,
        CHARACTER
    }

    public enum TextOrientation {
        CCW_0,
        CCW_90,
        CCW_180,
        CCW_270
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008e  */
    private boolean adjustFirstCharLength(SceneText sceneText) {
        char c11;
        char c12;
        char c13;
        char c14;
        if (sceneText.getComponents() == null) {
            return false;
        }
        CopyOnWriteArrayList<SceneText> components = sceneText.getComponents();
        Iterator<SceneText> it = components.iterator();
        double dCalcDistance = 0.0d;
        int i11 = 0;
        while (true) {
            c11 = 2;
            c12 = 3;
            if (!it.hasNext()) {
                break;
            }
            CopyOnWriteArrayList<SceneText> components2 = it.next().getComponents();
            if (components2 != null) {
                Iterator<SceneText> it2 = components2.iterator();
                while (it2.hasNext()) {
                    Point[] poly = it2.next().getPoly();
                    if (poly != null) {
                        dCalcDistance += (calcDistance(poly[0], poly[1]) + calcDistance(poly[3], poly[2])) / 2.0d;
                        i11++;
                    }
                }
            }
        }
        double d11 = dCalcDistance / ((double) i11);
        boolean z9 = false;
        for (SceneText sceneText2 : components) {
            if (sceneText2.getComponentNum() <= 1 || sceneText2.getComponents() == null || sceneText2.getComponents().get(0).getPoly() == null) {
                c13 = c11;
                c14 = c12;
            } else {
                Point[] poly2 = sceneText2.getComponents().get(0).getPoly();
                double dCalcDistance2 = (calcDistance(poly2[0], poly2[1]) + calcDistance(poly2[c12], poly2[c11])) / 2.0d;
                if (dCalcDistance2 > FIRST_CHAR_LENGTH_LIMIT * d11) {
                    double d12 = d11 / dCalcDistance2;
                    Point point = poly2[0];
                    Point point2 = poly2[1];
                    int i12 = point2.x;
                    c13 = c11;
                    c14 = c12;
                    point.x = i12 - ((int) (((double) (i12 - point.x)) * d12));
                    int i13 = point2.y;
                    point.y = i13 - ((int) (((double) (i13 - point.y)) * d12));
                    Point point3 = poly2[c14];
                    Point point4 = poly2[c13];
                    int i14 = point4.x;
                    point3.x = i14 - ((int) (((double) (i14 - point3.x)) * d12));
                    int i15 = point4.y;
                    point3.y = i15 - ((int) (d12 * ((double) (i15 - point3.y))));
                    sceneText2.getComponents().get(0).setPoly(poly2);
                    sceneText2.setPoly(reCalcPoly(sceneText2.getComponents()));
                    z9 = true;
                } else {
                    c13 = c11;
                    c14 = c12;
                }
            }
            c11 = c13;
            c12 = c14;
        }
        return z9;
    }

    private double calcDistance(Point point, Point point2) {
        return Math.sqrt(Math.pow(point.x - point2.x, 2.0d) + Math.pow(point.y - point2.y, 2.0d));
    }

    private boolean isOutside_ROI(SceneText sceneText) {
        return false;
    }

    private boolean isRegular_expression(SceneText sceneText) {
        String[] strArr = {"^[0-9|\\p{Punct}|\\p{InArrows}|\\p{Blank}|\\p{Space}|\\=|\\_|\\-|\\.|\\/|\\s|\\,|\\*|\\'|\"|[?]|[*]|[+]|[|]|\\(|\\)|\\{|\\}|\\^|\\!|\\#|\\%|\\;|\\:|\\~|\\<|\\>|\\\\|\\+|\\!|\\@|\\^|\\&]+$", "^[0-9a-zA-Z|\\_|\\-|\\.]+[@][0-9a-zA-Z|\\_|\\-]+[\\.][0-9a-zA-Z]+$", "^[0-9a-zA-Z|\\_|\\-|\\/|\\:]+\\.[0-9a-zA-Z|\\_|\\-]+\\.[0-9a-zA-Z|\\.]+[\\s]*$"};
        for (int i11 = 0; i11 < 3; i11++) {
            if (Pattern.matches(strArr[i11], sceneText.getValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean isSmallLine(SceneText sceneText) {
        Point[] pointArr = sceneText.mPoly;
        double dPow = Math.pow(pointArr[0].y - pointArr[3].y, 2.0d);
        Point[] pointArr2 = sceneText.mPoly;
        double dSqrt = Math.sqrt(Math.pow(pointArr2[0].x - pointArr2[3].x, 2.0d) + dPow);
        Point[] pointArr3 = sceneText.mPoly;
        double dPow2 = Math.pow(pointArr3[0].y - pointArr3[1].y, 2.0d);
        Point[] pointArr4 = sceneText.mPoly;
        return dSqrt < 5.0d || Math.sqrt(Math.pow((double) (pointArr4[0].x - pointArr4[1].x), 2.0d) + dPow2) < 5.0d;
    }

    private Point[] reCalcPoly(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        ArrayList arrayList = new ArrayList();
        Iterator<SceneText> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            Iterator it2 = Arrays.asList(it.next().getPoly()).iterator();
            while (it2.hasNext()) {
                arrayList.add(new PointF((Point) it2.next()));
            }
        }
        return SmallestSurroundingRectangle.computePolys(arrayList);
    }

    private boolean removeFirstSpecialChar(SceneText sceneText) {
        String value = sceneText.getValue();
        if (sceneText.getComponents() != null && sceneText.getComponents().size() > 0 && sceneText.getComponents().get(0).getComponents() != null) {
            SceneText sceneText2 = sceneText.getComponents().get(0);
            if (sceneText2.mComponents.size() > 1 && Pattern.matches("\\p{Punct}", value.substring(0, 1))) {
                sceneText2.mComponents.remove(0);
                String value2 = sceneText2.getValue();
                sceneText2.mValue = "";
                sceneText2.mValue = value2.substring(1);
                sceneText2.setPoly(reCalcPoly(sceneText2.getComponents()));
                String value3 = sceneText.getValue();
                sceneText.mValue = "";
                sceneText.mValue = value3.substring(1);
                sceneText.setPoly(reCalcPoly(sceneText.getComponents()));
                return true;
            }
        }
        return false;
    }

    private void removeLines() {
        int i11;
        int componentNum = getComponentNum();
        boolean z9 = false;
        if (componentNum > 0) {
            int i12 = 0;
            boolean z11 = false;
            boolean z12 = false;
            while (true) {
                if (i12 >= componentNum) {
                    break;
                }
                SceneText sceneText = getComponents().get(i12);
                z11 = isSmallLine(sceneText) || isRegular_expression(sceneText) || isOutside_ROI(sceneText);
                if (z11) {
                    this.mComponents.remove(i12);
                    this.mComponentNum--;
                    componentNum--;
                    i12--;
                    z12 = true;
                }
                i12++;
            }
            if (z11) {
                StringBuilder sb2 = new StringBuilder();
                if (getComponentNum() > 0) {
                    sb2.append(this.mComponents.get(0).mValue);
                }
                if (getComponentNum() > 1) {
                    for (i11 = 1; i11 < getComponentNum(); i11++) {
                        sb2.append('\n');
                        sb2.append(this.mComponents.get(i11).mValue);
                    }
                }
                this.mValue = sb2.length() == 0 ? null : sb2.toString();
            }
            z9 = z12;
        }
        if (!z9 || getComponentNum() <= 0) {
            return;
        }
        setPoly(reCalcPoly(getComponents()));
    }

    private void repairText() {
        int size;
        CopyOnWriteArrayList<SceneText> components;
        if (C27561.f17842xa5ac0d5d[this.mType.ordinal()] == 1 && getComponents() != null && (size = getComponents().size()) > 0 && (components = getComponents()) != null) {
            boolean z9 = false;
            for (SceneText sceneText : components) {
                if (!sceneText.getVerticalType()) {
                    if (removeFirstSpecialChar(sceneText)) {
                        z9 = true;
                    }
                    if (adjustFirstCharLength(sceneText)) {
                        z9 = true;
                    }
                }
            }
            for (int i11 = 0; i11 < size; i11++) {
                SceneText sceneText2 = getComponents().get(i11);
                SceneText sceneText3 = new SceneText();
                SceneText sceneText4 = new SceneText();
                CopyOnWriteArrayList<SceneText> copyOnWriteArrayList = sceneText3.mComponents;
                if (copyOnWriteArrayList == null) {
                    sceneText3.mComponents = new CopyOnWriteArrayList<>();
                } else {
                    copyOnWriteArrayList.clear();
                }
                sceneText3.mPoly = new Point[4];
                sceneText3.mType = sceneText2.mType;
                sceneText3.setLanguages(sceneText2.mLangs);
                sceneText3.setGoogleBlockIdx(sceneText2.mGoogleBlockIdx);
                sceneText3.setVerticalType(sceneText2.getVerticalType());
                CopyOnWriteArrayList<SceneText> copyOnWriteArrayList2 = sceneText4.mComponents;
                if (copyOnWriteArrayList2 == null) {
                    sceneText4.mComponents = new CopyOnWriteArrayList<>();
                } else {
                    copyOnWriteArrayList2.clear();
                }
                sceneText4.mPoly = new Point[4];
                sceneText4.mType = sceneText2.mType;
                sceneText4.setLanguages(sceneText2.mLangs);
                sceneText4.setGoogleBlockIdx(sceneText2.mGoogleBlockIdx);
                sceneText4.setVerticalType(sceneText2.getVerticalType());
            }
            if (z9) {
                setPoly(reCalcPoly(getComponents()));
                StringBuilder sb2 = new StringBuilder(this.mComponents.get(0).mValue);
                for (int i12 = 1; i12 < getComponentNum(); i12++) {
                    sb2.append('\n');
                    sb2.append(this.mComponents.get(i12).mValue);
                }
                this.mValue = sb2.toString();
            }
        }
    }

    public Size calculateBlockDimensions() {
        Point[] paddedBoxPoly = getPaddedBoxPoly();
        for (int i11 = 0; i11 < paddedBoxPoly.length; i11++) {
            Point point = paddedBoxPoly[i11];
            point.x = Math.max(point.x, 0);
            Point point2 = paddedBoxPoly[i11];
            point2.y = Math.max(point2.y, 0);
        }
        this.mBlockWidth = (int) Math.sqrt(Math.pow(paddedBoxPoly[1].y - paddedBoxPoly[0].y, 2.0d) + Math.pow(paddedBoxPoly[1].x - paddedBoxPoly[0].x, 2.0d));
        this.mBlockHeight = (int) Math.sqrt(Math.pow(paddedBoxPoly[3].y - paddedBoxPoly[0].y, 2.0d) + Math.pow(paddedBoxPoly[3].x - paddedBoxPoly[0].x, 2.0d));
        LTTLogger.m8357i(TAG, "Block W: " + this.mBlockWidth + " H: " + this.mBlockHeight);
        return new Size(this.mBlockWidth, this.mBlockHeight);
    }

    public double getArea() {
        return this.mArea;
    }

    public int getBlockType() {
        return this.blockType;
    }

    public int getComponentNum() {
        CopyOnWriteArrayList<SceneText> copyOnWriteArrayList = this.mComponents;
        if (copyOnWriteArrayList != null) {
            return copyOnWriteArrayList.size();
        }
        return 0;
    }

    public CopyOnWriteArrayList<SceneText> getComponents() {
        return this.mComponents;
    }

    public int getDeviceOrientation() {
        return this.mDeviceOrientation;
    }

    public float getFontSize() {
        return this.mFontSize;
    }

    public int getGoogleBlockIdx() {
        return this.mGoogleBlockIdx;
    }

    public int getHeight() {
        return this.mBlockHeight;
    }

    public ArrayList<String> getLanguages() {
        return this.mLangs;
    }

    public double getMarginY() {
        return this.mMarginY;
    }

    public int getOrient() {
        return this.mOrient.ordinal();
    }

    public Point[] getPaddedBoxPoly() {
        return this.mPaddedBoxPoly;
    }

    public Point[] getPoly() {
        return this.mPoly;
    }

    public ArrayList<String> getSplitTRSLines() {
        return this.mSplitTRSLines;
    }

    public int getTextAlignment() {
        return this.mTextAlignment;
    }

    public Point[] getTrackedPoly() {
        return this.mTrackedPoly;
    }

    public String getTrlUnit() {
        return this.trlUnit;
    }

    public String getTrsLanguage() {
        return this.mTrsLang;
    }

    public Point[] getTrsPoly() {
        return this.mTrsPoly;
    }

    public int getTrsTextHeight() {
        return this.mTrsTextHeight;
    }

    public Bitmap getTrsTextMask() {
        return this.mTrsTextMask;
    }

    public Point[] getTrsTextMaskPoly() {
        return this.mTrsTextMaskPoly;
    }

    public int getTrsTextwidth() {
        return this.mTrsTextWidth;
    }

    public String getTrsValue() {
        String str = this.mTrsValue;
        return str == null ? "" : str;
    }

    public SceneTextType getType() {
        return this.mType;
    }

    public Point[] getUpdatedTrsPoly() {
        return this.mUpdatedTrsPoly;
    }

    public String getValue() {
        return this.mValue;
    }

    public boolean getVerticalType() {
        return this.mVerticalType;
    }

    public int getWidth() {
        return this.mBlockWidth;
    }

    public boolean hasOnlyNumber() {
        return this.hasOnlyNumber;
    }

    public boolean isParagraphRendering() {
        return this.isParagraphRendering;
    }

    public boolean repair() {
        if (getComponents().size() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = TAG;
            LTTLogger.m8354d(str, "size of SceneText's lines before repairText: " + this.mComponents.size());
            LTTLogger.m8354d(str, "paragraph poly before repairText : " + getPoly()[0] + ArcCommonLog.TAG_COMMA + getPoly()[1] + ArcCommonLog.TAG_COMMA + getPoly()[2] + ArcCommonLog.TAG_COMMA + getPoly()[3]);
            repairText();
            LTTLogger.m8354d(str, "paragraph poly after repairText : " + getPoly()[0] + ArcCommonLog.TAG_COMMA + getPoly()[1] + ArcCommonLog.TAG_COMMA + getPoly()[2] + ArcCommonLog.TAG_COMMA + getPoly()[3]);
            StringBuilder sb2 = new StringBuilder("size of SceneText's lines after repairText: ");
            sb2.append(this.mComponents.size());
            LTTLogger.m8354d(str, sb2.toString());
            StringBuilder sb3 = new StringBuilder("repairText time of the current paragraph = ");
            sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb3.append("ms");
            LTTLogger.m8358p(str, sb3.toString());
        }
        if (getComponents().size() > 0) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            String str2 = TAG;
            LTTLogger.m8354d(str2, "size of SceneText's lines before removeLines: " + this.mComponents.size());
            LTTLogger.m8354d(str2, "paragraph poly before removeLines : " + getPoly()[0] + ArcCommonLog.TAG_COMMA + getPoly()[1] + ArcCommonLog.TAG_COMMA + getPoly()[2] + ArcCommonLog.TAG_COMMA + getPoly()[3]);
            removeLines();
            LTTLogger.m8354d(str2, "paragraph poly after removeLines : " + getPoly()[0] + ArcCommonLog.TAG_COMMA + getPoly()[1] + ArcCommonLog.TAG_COMMA + getPoly()[2] + ArcCommonLog.TAG_COMMA + getPoly()[3]);
            StringBuilder sb4 = new StringBuilder("size of SceneText's lines after removeLines: ");
            sb4.append(this.mComponents.size());
            LTTLogger.m8354d(str2, sb4.toString());
            StringBuilder sb5 = new StringBuilder("removing overlapped lines time of the current paragraph = ");
            sb5.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            sb5.append("ms");
            LTTLogger.m8358p(str2, sb5.toString());
        }
        return getComponents().size() > 0;
    }

    public void setArea(double d11) {
        this.mArea = d11;
    }

    public void setBlockType(int i11) {
        this.blockType = i11;
    }

    public void setComponent(SceneText sceneText) {
        if (this.mComponents == null) {
            this.mComponents = new CopyOnWriteArrayList<>();
            this.mComponentNum = 0;
        }
        this.mComponents.add(sceneText);
        this.mComponentNum++;
    }

    public void setComponents(List<SceneText> list) {
        if (this.mComponents == null) {
            this.mComponents = new CopyOnWriteArrayList<>();
            this.mComponentNum = 0;
        }
        this.mComponents.addAll(list);
        this.mComponentNum = this.mComponents.size();
    }

    public void setDeviceOrientation(int i11) {
        this.mDeviceOrientation = i11;
    }

    public void setFontSize(float f11) {
        this.mFontSize = f11;
    }

    public void setGoogleBlockIdx(int i11) {
        if (this.mType == SceneTextType.LINE) {
            this.mGoogleBlockIdx = i11;
        } else {
            this.mGoogleBlockIdx = -1;
        }
    }

    public void setHeight(int i11) {
        this.mBlockHeight = i11;
    }

    public void setLanguages(ArrayList<String> arrayList) {
        if (arrayList != null) {
            this.mLangs = new ArrayList<>(arrayList);
        }
    }

    public void setMarginY(double d11) {
        this.mMarginY = d11;
    }

    public void setOnlyNumber(boolean z9) {
        this.hasOnlyNumber = z9;
    }

    public void setOrient(TextOrientation textOrientation) {
        this.mOrient = textOrientation;
    }

    public void setPaddedBoxPoly(Point[] pointArr) {
        this.mPaddedBoxPoly = pointArr;
    }

    public void setParagraphRendering(boolean z9) {
        this.isParagraphRendering = z9;
    }

    public void setPoly(Point[] pointArr) {
        if (this.mPoly == null) {
            this.mPoly = new Point[4];
        }
        this.mPoly = pointArr;
    }

    public void setSplitTRSLines(ArrayList<String> arrayList) {
        this.mSplitTRSLines = arrayList;
    }

    public void setTextAlignment(int i11) {
        this.mTextAlignment = i11;
    }

    public void setTrackedPoly(Point[] pointArr) {
        if (this.mTrackedPoly == null) {
            this.mTrackedPoly = new Point[4];
        }
        this.mTrackedPoly = pointArr;
    }

    public void setTrlUnit(String str) {
        this.trlUnit = str;
    }

    public void setTrsLanguage(String str) {
        this.mTrsLang = str;
    }

    public void setTrsPoly(Point[] pointArr) {
        if (this.mTrsPoly == null) {
            this.mTrsPoly = new Point[4];
        }
        this.mTrsPoly = pointArr;
    }

    public void setTrsTextHeight(int i11) {
        this.mTrsTextHeight = i11;
    }

    public void setTrsTextMask(Bitmap bitmap) {
        Bitmap bitmap2 = this.mTrsTextMask;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.mTrsTextMask = bitmap;
    }

    public void setTrsTextMaskPoly(Point[] pointArr) {
        if (this.mTrsTextMaskPoly == null) {
            this.mTrsTextMaskPoly = new Point[4];
        }
        this.mTrsTextMaskPoly = pointArr;
    }

    public void setTrsTextwidth(int i11) {
        this.mTrsTextWidth = i11;
    }

    public void setTrsValue(String str) {
        this.mTrsValue = str;
    }

    public void setType(SceneTextType sceneTextType) {
        this.mType = sceneTextType;
    }

    public void setUpdatedTrsPoly(Point[] pointArr) {
        if (this.mUpdatedTrsPoly == null) {
            this.mUpdatedTrsPoly = new Point[4];
        }
        this.mUpdatedTrsPoly = pointArr;
    }

    public void setValue(String str) {
        this.mValue = str;
    }

    public void setVerticalType(boolean z9) {
        this.mVerticalType = z9;
    }

    public void setWidth(int i11) {
        this.mBlockWidth = i11;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public SceneText m22720clone() {
        SceneText sceneText = new SceneText();
        sceneText.setType(this.mType);
        sceneText.setDeviceOrientation(this.mDeviceOrientation);
        sceneText.setLanguages(this.mLangs);
        sceneText.setVerticalType(this.mVerticalType);
        sceneText.setGoogleBlockIdx(this.mGoogleBlockIdx);
        sceneText.setOrient(this.mOrient);
        Point[] pointArr = this.mPoly;
        if (pointArr != null) {
            Point[] pointArr2 = new Point[pointArr.length];
            for (int i11 = 0; i11 < this.mPoly.length; i11++) {
                pointArr2[i11] = new Point(this.mPoly[i11]);
            }
            sceneText.setPoly(pointArr2);
        }
        Point[] pointArr3 = this.mTrackedPoly;
        if (pointArr3 != null) {
            Point[] pointArr4 = new Point[pointArr3.length];
            for (int i12 = 0; i12 < this.mTrackedPoly.length; i12++) {
                pointArr4[i12] = new Point(this.mTrackedPoly[i12]);
            }
            sceneText.setTrackedPoly(pointArr4);
        }
        sceneText.setValue(this.mValue);
        sceneText.setTrsLanguage(this.mTrsLang);
        Point[] pointArr5 = this.mTrsPoly;
        if (pointArr5 != null) {
            Point[] pointArr6 = new Point[pointArr5.length];
            for (int i13 = 0; i13 < this.mTrsPoly.length; i13++) {
                pointArr6[i13] = new Point(this.mTrsPoly[i13]);
            }
            sceneText.setTrsPoly(pointArr6);
        }
        sceneText.setTrsValue(this.mTrsValue);
        sceneText.setTrsTextMask(this.mTrsTextMask);
        if (this.mComponents != null) {
            sceneText.mComponents = new CopyOnWriteArrayList<>();
            for (int i14 = 0; i14 < this.mComponents.size(); i14++) {
                sceneText.mComponents.add(this.mComponents.get(i14).m22720clone());
            }
        }
        return sceneText;
    }
}
