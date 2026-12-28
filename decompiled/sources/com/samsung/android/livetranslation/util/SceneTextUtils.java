package com.samsung.android.livetranslation.util;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.util.Log;
import com.arcsoft.libarccommon.utils.ArcCommonLog;
import com.samsung.android.livetranslation.geometry.SmallestSurroundingRectangle;
import com.samsung.android.livetranslation.text.LiveTranslation;
import com.samsung.android.livetranslation.text.SceneText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SceneTextUtils {
    private static final int MAX_PADDING = 15;
    private static final float PADDING_RATIO = 0.1f;
    private static final String TAG = "SceneTextUtils";
    static int[] adjustmentX = {-1, 1, 1, -1};
    static int[] adjustmentY = {-1, -1, 1, 1};
    private static boolean isCurrencyConverted = false;
    public static boolean use_text_rotation = true;

    private static double calcSlopeWithSimple(SceneText sceneText) {
        if (sceneText.getComponents() != null && sceneText.getComponents().size() != 0) {
            SceneText sceneText2 = sceneText.getComponents().get(0);
            SceneText sceneText3 = sceneText.getComponents().get(sceneText.getComponents().size() - 1);
            if (sceneText2.getComponents() != null && sceneText2.getComponents().size() != 0 && sceneText3.getComponents() != null && sceneText3.getComponents().size() != 0 && sceneText2.getComponents().get(0).getPoly() != null && sceneText3.getComponents().get(sceneText3.getComponents().size() - 1).getPoly() != null) {
                Point ceneterPoint = SceneTextUtil.getCeneterPoint(sceneText2.getComponents().get(0).getPoly());
                Point ceneterPoint2 = SceneTextUtil.getCeneterPoint(sceneText3.getComponents().get(sceneText3.getComponents().size() - 1).getPoly());
                if (ceneterPoint.equals(ceneterPoint2.x, ceneterPoint2.y)) {
                    return 0.0d;
                }
                int i11 = ceneterPoint.x;
                int i12 = ceneterPoint2.x;
                if (i11 == i12) {
                    return Double.MAX_VALUE;
                }
                return (((double) (ceneterPoint2.y - ceneterPoint.y)) * 1.0d) / ((double) (i12 - i11));
            }
        }
        return 0.0d;
    }

    public static void convertCoordiate(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList, Matrix matrix, int i11) {
        for (SceneText sceneText : copyOnWriteArrayList) {
            if (sceneText.getComponents() != null) {
                convertCoordiate(sceneText.getComponents(), matrix, i11);
            }
            sceneText.setPoly(SceneTextUtil.rotatePoly(sceneText.getPoly(), sceneText.getValue(), matrix, i11));
        }
    }

    public static void detectVerticalLine(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return;
        }
        for (SceneText sceneText : copyOnWriteArrayList) {
            if (sceneText.getComponents() != null) {
                for (SceneText sceneText2 : sceneText.getComponents()) {
                    if (sceneText2 != null) {
                        sceneText2.setVerticalType(isVerticalTypeLine(sceneText2));
                    }
                }
            }
        }
    }

    public static boolean getCurrencyState() {
        return isCurrencyConverted;
    }

    private static int getDynamicPadding(Point[] pointArr) {
        return Math.min((int) (Math.min((int) Math.sqrt(Math.pow(pointArr[3].y - pointArr[0].y, 2.0d) + Math.pow(pointArr[3].x - pointArr[0].x, 2.0d)), (int) Math.sqrt(Math.pow(pointArr[1].y - pointArr[0].y, 2.0d) + Math.pow(pointArr[1].x - pointArr[0].x, 2.0d))) * 0.1f), 15);
    }

    private static double getOrientationWithPoly(Point[] pointArr) {
        if (pointArr.length != 4) {
            return 0.0d;
        }
        Point point = pointArr[0];
        Point point2 = pointArr[1];
        Point point3 = new Point();
        int i11 = point2.x - point.x;
        point3.x = i11;
        point3.y = point2.y - point.y;
        double degrees = Math.toDegrees(Math.acos(((double) point3.x) / Math.sqrt(Math.pow(point3.y, 2.0d) + Math.pow(i11, 2.0d))));
        if (point3.y < 0) {
            degrees = 360.0d - degrees;
        }
        return 360.0d - degrees;
    }

    private static boolean isPolyOutOfBound(Point[] pointArr, int i11, int i12) {
        int i13;
        for (Point point : pointArr) {
            int i14 = point.x;
            if (i14 < 0 || (i13 = point.y) < 0 || i14 > i12 || i13 > i11) {
                return true;
            }
        }
        return false;
    }

    private static boolean isRectIntersecting(Point[] pointArr, Point[] pointArr2) {
        return Util.isPolyValueIntersecting(pointArr, pointArr2);
    }

    public static boolean isVerticalTypeLine(SceneText sceneText) {
        int size;
        if (sceneText.getType() != SceneText.SceneTextType.LINE) {
            LTTLogger.m8426d(TAG, "NOT LINE");
            return false;
        }
        if (sceneText.getComponents() != null) {
            size = 0;
            for (SceneText sceneText2 : sceneText.getComponents()) {
                if (sceneText2.getComponents() != null) {
                    size += sceneText2.getComponents().size();
                }
            }
        } else {
            size = 0;
        }
        if (size < 2 || Math.abs(calcSlopeWithSimple(sceneText)) <= 3.0d) {
            return false;
        }
        sceneText.getValue();
        return true;
    }

    public static CopyOnWriteArrayList<SceneText> makeOneParagraph(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        CopyOnWriteArrayList<SceneText> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
        if (copyOnWriteArrayList == null) {
            return null;
        }
        int i11 = 0;
        if (copyOnWriteArrayList.size() == 1) {
            copyOnWriteArrayList2.add(copyOnWriteArrayList.get(0).m22722clone());
            return copyOnWriteArrayList2;
        }
        SceneText sceneText = new SceneText();
        sceneText.setType(SceneText.SceneTextType.PARAGRAPH);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.setLength(0);
        ArrayList<String> arrayList = new ArrayList<>();
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (SceneText sceneText2 : copyOnWriteArrayList) {
            for (SceneText sceneText3 : sceneText2.getComponents()) {
                sceneText.setComponent(sceneText3.m22722clone());
                stringBuffer.append('\n');
                stringBuffer.append(sceneText3.getValue());
            }
            Point[] poly = sceneText2.getPoly();
            int length = poly.length;
            for (int i12 = i11; i12 < length; i12++) {
                Point point = poly[i12];
                iMin = Math.min(iMin, point.x);
                iMax = Math.max(iMax, point.x);
                iMin2 = Math.min(iMin2, point.y);
                iMax2 = Math.max(iMax2, point.y);
            }
            Iterator<String> it = sceneText2.getLanguages().iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
            i11 = 0;
        }
        sceneText.setPoly(new Point[]{new Point(iMin, iMin2), new Point(iMax, iMin2), new Point(iMax, iMax2), new Point(iMin, iMax2)});
        sceneText.setDeviceOrientation(copyOnWriteArrayList.get(0).getDeviceOrientation());
        sceneText.setLanguages(arrayList);
        if (stringBuffer.length() > 1) {
            sceneText.setValue(stringBuffer.toString().substring(1));
        } else {
            LTTLogger.m8427e(TAG, "Unexpected value length : " + stringBuffer.toString());
            sceneText.setValue("");
        }
        copyOnWriteArrayList2.add(sceneText);
        return copyOnWriteArrayList2;
    }

    public static boolean repairSceneTexts(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        Iterator<SceneText> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            if (!it.next().repair()) {
                return false;
            }
        }
        return true;
    }

    public static void updatePadding(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList, int i11, int i12) {
        for (SceneText sceneText : copyOnWriteArrayList) {
            updatePoly(sceneText, getDynamicPadding(sceneText.getPoly()), sceneText.getPoly());
        }
        validatePadding(copyOnWriteArrayList, i11, i12);
    }

    private static void updatePoly(SceneText sceneText, int i11, Point[] pointArr) {
        ArrayList arrayList = new ArrayList();
        for (Point point : pointArr) {
            arrayList.add(new PointF(point.x, point.y));
        }
        Point[] pointArrSortPoint = SmallestSurroundingRectangle.sortPoint(arrayList);
        Point[] pointArr2 = new Point[4];
        for (int i12 = 0; i12 < pointArr.length; i12++) {
            Point point2 = pointArr[i12];
            int i13 = point2.x;
            int i14 = point2.y;
            for (int i15 = 0; i15 < pointArrSortPoint.length; i15++) {
                Point point3 = pointArrSortPoint[i15];
                if (i13 == point3.x && i14 == point3.y) {
                    pointArr2[i12] = new Point((adjustmentX[i15] * i11) + i13, (adjustmentY[i15] * i11) + i14);
                }
            }
        }
        if (LiveTranslation.NATIVE_API_VERSION >= 2) {
            sceneText.setPaddedBoxPoly(pointArr2);
        } else {
            sceneText.setBoxPoly(pointArr2);
        }
    }

    public static void updateSceneTextRect(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList) {
        LTTLogger.m8426d(TAG, "updateSceneTextRect: E");
        for (int i11 = 0; i11 < copyOnWriteArrayList.size(); i11++) {
            SceneText sceneText = copyOnWriteArrayList.get(i11);
            if (sceneText.getComponents() != null) {
                for (int i12 = 0; i12 < sceneText.getComponents().size(); i12++) {
                    SceneText sceneText2 = sceneText.getComponents().get(i12);
                    if (sceneText2.getComponents() != null) {
                        for (int i13 = 0; i13 < sceneText2.getComponents().size(); i13++) {
                            SceneText sceneText3 = sceneText2.getComponents().get(i13);
                            if (sceneText3.getComponents() != null && sceneText3.getComponents().size() > 0) {
                                sceneText3.setPoly(sceneText3.getComponents().get(0).getPoly());
                                for (int i14 = 0; i14 < sceneText3.getComponents().size(); i14++) {
                                    sceneText3.setPoly(SmallestSurroundingRectangle.computeCorners(sceneText3.getPoly(), sceneText3.getComponents().get(i14).getPoly()));
                                }
                            }
                            if (i13 == 0) {
                                sceneText2.setPoly(sceneText3.getPoly());
                            } else {
                                sceneText2.setPoly(SmallestSurroundingRectangle.computeCorners(sceneText2.getPoly(), sceneText3.getPoly()));
                            }
                        }
                    }
                    if (i12 == 0) {
                        sceneText.setPoly(sceneText2.getPoly());
                    } else {
                        sceneText.setPoly(SmallestSurroundingRectangle.computeCorners(sceneText.getPoly(), sceneText2.getPoly()));
                    }
                }
            }
        }
    }

    public static void updateSceneTextRotation(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList, int i11) {
        SceneText.TextOrientation textOrientation;
        if (copyOnWriteArrayList == null || !use_text_rotation) {
            return;
        }
        for (SceneText sceneText : copyOnWriteArrayList) {
            Point[] pointArr = (Point[]) sceneText.getPoly().clone();
            StringBuffer stringBuffer = new StringBuffer();
            for (Point point : pointArr) {
                stringBuffer.append(point.x + ArcCommonLog.TAG_COMMA + point.y + ArcCommonLog.TAG_COMMA);
            }
            double orientationWithPoly = getOrientationWithPoly(pointArr);
            ArrayList arrayList = new ArrayList(Arrays.asList("ar", "ur", "iw", "fa", "ps", "ckb"));
            SceneText.SceneTextType type = sceneText.getType();
            SceneText.SceneTextType sceneTextType = SceneText.SceneTextType.PARAGRAPH;
            if ((type.equals(sceneTextType) || sceneText.getType().equals(SceneText.SceneTextType.WORD)) && !sceneText.getLanguages().isEmpty() && arrayList.contains(sceneText.getLanguages().get(0))) {
                orientationWithPoly += 180.0d;
            }
            SceneText.SceneTextType type2 = sceneText.getType();
            SceneText.SceneTextType sceneTextType2 = SceneText.SceneTextType.LINE;
            if (type2.equals(sceneTextType2) && sceneText.getComponents() != null && !sceneText.getComponents().isEmpty() && !sceneText.getComponents().get(0).getLanguages().isEmpty() && arrayList.contains(sceneText.getComponents().get(0).getLanguages().get(0)) && sceneText.getComponents().size() > 1) {
                orientationWithPoly += 180.0d;
            }
            double d11 = ((orientationWithPoly + 360.0d) + ((double) (i11 - 90))) % 360.0d;
            double d12 = (i11 == 90 || i11 == 270) ? d11 - 26.190476190476186d : d11 + 26.190476190476186d;
            if (d12 < 45.0d || d12 >= 315.0d) {
                textOrientation = SceneText.TextOrientation.CCW_0;
            } else if (d12 < 45.0d || d12 >= 135.0d) {
                textOrientation = (d12 < 135.0d || d12 >= 225.0d) ? SceneText.TextOrientation.CCW_270 : SceneText.TextOrientation.CCW_180;
            } else {
                textOrientation = SceneText.TextOrientation.CCW_90;
            }
            sceneText.setOrient(textOrientation);
            if (sceneText.getType().equals(sceneTextType) || sceneText.getType().equals(sceneTextType2)) {
                LTTLogger.m8426d(TAG, "Type = [" + sceneText.getType() + "], Rot = " + SceneText.TextOrientation.values()[sceneText.getOrient()] + ", angle = " + d12 + ", Text = " + sceneText.getValue() + ", Poly = " + ((Object) stringBuffer));
            }
            updateSceneTextRotation(sceneText.getComponents(), i11);
        }
    }

    private static void validatePadding(CopyOnWriteArrayList<SceneText> copyOnWriteArrayList, int i11, int i12) {
        Point[] boxPoly;
        Point[] boxPoly2;
        int size = copyOnWriteArrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            int dynamicPadding = getDynamicPadding(copyOnWriteArrayList.get(i13).getPoly());
            LTTLogger.m8426d(TAG, "Initial Padding : " + dynamicPadding);
            for (int i14 = 0; i14 < size; i14++) {
                if (i13 != i14 || size == 1) {
                    if (LiveTranslation.NATIVE_API_VERSION >= 2) {
                        boxPoly = copyOnWriteArrayList.get(i13).getPaddedBoxPoly();
                        boxPoly2 = copyOnWriteArrayList.get(i14).getPaddedBoxPoly();
                    } else {
                        boxPoly = copyOnWriteArrayList.get(i13).getBoxPoly();
                        boxPoly2 = copyOnWriteArrayList.get(i14).getBoxPoly();
                    }
                    while (dynamicPadding > 0 && ((size != 1 && isRectIntersecting(boxPoly, boxPoly2)) || isPolyOutOfBound(boxPoly, i11, i12))) {
                        dynamicPadding--;
                        updatePoly(copyOnWriteArrayList.get(i13), dynamicPadding, copyOnWriteArrayList.get(i13).getPoly());
                        boxPoly = LiveTranslation.NATIVE_API_VERSION >= 2 ? copyOnWriteArrayList.get(i13).getPaddedBoxPoly() : copyOnWriteArrayList.get(i13).getBoxPoly();
                    }
                }
            }
            String str = TAG;
            Log.d(str, "Current block : " + copyOnWriteArrayList.get(i13).getValue());
            Log.d(str, "validatePadding: Current Padding - " + dynamicPadding);
        }
    }
}
