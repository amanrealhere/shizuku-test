package com.samsung.android.ocr;

import android.graphics.Point;
import android.util.Base64;
import com.samsung.android.sdk.globalpostprocmgr.parameter.IParameterKey;
import com.samsung.android.spen.pen.SpenSettingSelectionInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q00.AbstractC8471a;

/* JADX INFO: loaded from: classes2.dex */
final class MOCRCodecUtils {
    private static final String ENCODED_PREFIX = "MOCR1:gzip-base64:";
    private static final boolean RETURN_COMPRESSED_ENCODE_OUTPUT = false;
    private static final String TAG = "MOCRCodecUtils";

    private MOCRCodecUtils() {
    }

    private static void appendWordPosition(JSONObject jSONObject, String str, Point[] pointArr) {
        if (isValidQuad(pointArr)) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                try {
                    jSONObject.put(str, jSONArrayOptJSONArray);
                } catch (JSONException e2) {
                    MOCRLog.m8465e(TAG, "Failed to append OCR word: " + e2.getMessage());
                    return;
                }
            }
            JSONArray jSONArray = new JSONArray();
            for (int i11 = 0; i11 < 4; i11++) {
                jSONArray.put(pointArr[i11].x);
                jSONArray.put(pointArr[i11].y);
            }
            jSONArrayOptJSONArray.put(jSONArray);
        }
    }

    private static JSONObject buildEmptyJson(int i11, int i12) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(IParameterKey.SRC_WIDTH, Math.max(i11, 0));
            jSONObject.put(IParameterKey.SRC_HEIGHT, Math.max(i12, 0));
            jSONObject.put("words", new JSONObject());
            return jSONObject;
        } catch (JSONException e2) {
            MOCRLog.m8465e(TAG, "Failed to create OCR JSON: " + e2.getMessage());
            return jSONObject;
        }
    }

    private static JSONObject buildJson(String[] strArr, MOCRResult.Page page, int i11, int i12) {
        MOCRResult.Line[] lineArr;
        MOCRResult.Word[] wordArr;
        String str;
        JSONObject jSONObjectBuildEmptyJson = buildEmptyJson(i11, i12);
        JSONObject jSONObjectOptJSONObject = jSONObjectBuildEmptyJson.optJSONObject("words");
        if (strArr != null && page != null && page.blocks != null && jSONObjectOptJSONObject != null) {
            Set<String> setNormalizeTags = normalizeTags(strArr);
            if (!setNormalizeTags.isEmpty()) {
                for (MOCRResult.Block block : page.blocks) {
                    if (block != null && (lineArr = block.lines) != null) {
                        for (MOCRResult.Line line : lineArr) {
                            if (line != null && (wordArr = line.words) != null) {
                                for (MOCRResult.Word word : wordArr) {
                                    if (word != null && (str = word.wordText) != null && matchesAnyTag(str, setNormalizeTags)) {
                                        appendWordPosition(jSONObjectOptJSONObject, word.wordText, getWordQuad(word));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return jSONObjectBuildEmptyJson;
    }

    private static Point[] calculateBounds(MOCRResult.Line[] lineArr) {
        Point[] pointArr;
        int i11 = 0;
        if (lineArr == null || lineArr.length == 0) {
            return new Point[]{new Point(0, 0), new Point(0, 0), new Point(0, 0), new Point(0, 0)};
        }
        int iMax = Integer.MIN_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        for (MOCRResult.Line line : lineArr) {
            if (line != null && (pointArr = line.lRect) != null) {
                for (Point point : pointArr) {
                    if (point != null) {
                        iMin = Math.min(iMin, point.x);
                        iMin2 = Math.min(iMin2, point.y);
                        iMax = Math.max(iMax, point.x);
                        iMax2 = Math.max(iMax2, point.y);
                    }
                }
            }
        }
        if (iMin == Integer.MAX_VALUE) {
            iMax = 0;
            iMax2 = 0;
            iMin2 = 0;
        } else {
            i11 = iMin;
        }
        return new Point[]{new Point(i11, iMin2), new Point(iMax, iMin2), new Point(iMax, iMax2), new Point(i11, iMax2)};
    }

    private static String compressJson(JSONObject jSONObject) {
        try {
            return ENCODED_PREFIX + Base64.encodeToString(gzip(jSONObject.toString().getBytes(StandardCharsets.UTF_8)), 2);
        } catch (IOException e2) {
            MOCRLog.m8465e(TAG, "Failed to encode OCR JSON: " + e2.getMessage());
            return ENCODED_PREFIX;
        }
    }

    private static Point[] copyPoints(Point[] pointArr) {
        if (pointArr == null) {
            return null;
        }
        Point[] pointArr2 = new Point[pointArr.length];
        for (int i11 = 0; i11 < pointArr.length; i11++) {
            Point point = pointArr[i11];
            pointArr2[i11] = point == null ? null : new Point(point.x, point.y);
        }
        return pointArr2;
    }

    private static int countWordPositions(JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        int i11 = 0;
        while (itKeys.hasNext()) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(itKeys.next());
            if (jSONArrayOptJSONArray != null) {
                for (int i12 = 0; i12 < jSONArrayOptJSONArray.length(); i12++) {
                    if (isValidQuad(jsonToPoints(jSONArrayOptJSONArray.optJSONArray(i12), 1.0f, 1.0f))) {
                        i11++;
                    }
                }
            }
        }
        return i11;
    }

    private static MOCRResult.Page createEmptyPage() {
        MOCRResult.Page page = new MOCRResult.Page();
        page.blockCount = 0;
        page.blocks = new MOCRResult.Block[0];
        return page;
    }

    private static MOCRResult.Word createWord(String str, Point[] pointArr) {
        MOCRResult.Word word = new MOCRResult.Word();
        word.wordText = str;
        word.wRect = copyPoints(pointArr);
        word.tlPoly = copyPoints(pointArr);
        word.wPoly = copyPoints(pointArr);
        int[] array = str == null ? new int[0] : str.codePoints().toArray();
        int length = array.length;
        word.charCount = length;
        word.chars = new MOCRResult.Char[length];
        int i11 = 0;
        while (true) {
            int i12 = word.charCount;
            if (i11 >= i12) {
                return word;
            }
            float f11 = i11 / i12;
            int i13 = i11 + 1;
            float f12 = i13 / i12;
            Point pointInterpolate = interpolate(pointArr[0], pointArr[1], f11);
            Point pointInterpolate2 = interpolate(pointArr[0], pointArr[1], f12);
            Point pointInterpolate3 = interpolate(pointArr[3], pointArr[2], f12);
            Point pointInterpolate4 = interpolate(pointArr[3], pointArr[2], f11);
            MOCRResult.Char r11 = new MOCRResult.Char();
            r11.unicode = array[i11];
            r11.cRect = new Point[]{pointInterpolate, pointInterpolate2, pointInterpolate3, pointInterpolate4};
            word.chars[i11] = r11;
            i11 = i13;
        }
    }

    public static MOCRResult.Page decode(String str, int i11, int i12) throws JSONException {
        return jsonToPage(decodeJson(str), i11, i12);
    }

    public static JSONObject decodeJson(String str) throws JSONException {
        if (str == null || str.trim().isEmpty()) {
            return buildEmptyJson(0, 0);
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("{")) {
            JSONObject jSONObject = new JSONObject(strTrim);
            String strOptString = jSONObject.optString("encoded", null);
            return (strOptString == null || strOptString.isEmpty()) ? jSONObject : decodeJson(strOptString);
        }
        if (strTrim.startsWith(ENCODED_PREFIX)) {
            strTrim = strTrim.substring(18);
        }
        try {
            return new JSONObject(new String(gunzip(Base64.decode(strTrim, 2)), StandardCharsets.UTF_8));
        } catch (IOException | IllegalArgumentException e2) {
            JSONException jSONException = new JSONException(AbstractC8471a.m17565z(e2, new StringBuilder("Encoded OCR decode failed: ")));
            jSONException.initCause(e2);
            throw jSONException;
        }
    }

    public static String encode(String[] strArr, MOCRResult.Page page, int i11, int i12) {
        return buildJson(strArr, page, i11, i12).toString();
    }

    private static int getJsonDimension(JSONObject jSONObject, String str, String str2) {
        int iOptInt = jSONObject.optInt(str, 0);
        return iOptInt <= 0 ? jSONObject.optInt(str2, 0) : iOptInt;
    }

    private static float getScale(int i11, int i12) {
        if (i11 <= 0 || i12 <= 0 || i11 == i12) {
            return 1.0f;
        }
        return i12 / i11;
    }

    private static Point[] getWordQuad(MOCRResult.Word word) {
        if (isValidQuad(word.wRect)) {
            return word.wRect;
        }
        if (isValidQuad(word.tlPoly)) {
            return word.tlPoly;
        }
        if (isValidQuad(word.wPoly)) {
            return word.wPoly;
        }
        return null;
    }

    private static byte[] gunzip(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        byte[] bArr2 = new byte[SpenSettingSelectionInfo.FIND_TYPE_WEB];
        while (true) {
            int i11 = gZIPInputStream.read(bArr2);
            if (i11 == -1) {
                gZIPInputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr2, 0, i11);
        }
    }

    private static byte[] gzip(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    private static Point interpolate(Point point, Point point2, float f11) {
        int i11 = point.x;
        int iRound = Math.round(((point2.x - i11) * f11) + i11);
        int i12 = point.y;
        return new Point(iRound, Math.round(((point2.y - i12) * f11) + i12));
    }

    private static boolean isValidQuad(Point[] pointArr) {
        if (pointArr == null || pointArr.length < 4) {
            return false;
        }
        for (int i11 = 0; i11 < 4; i11++) {
            if (pointArr[i11] == null) {
                return false;
            }
        }
        return true;
    }

    private static MOCRResult.Page jsonToPage(JSONObject jSONObject, int i11, int i12) {
        JSONObject jSONObjectOptJSONObject;
        MOCRResult.Page pageCreateEmptyPage = createEmptyPage();
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("words")) != null) {
            int jsonDimension = getJsonDimension(jSONObject, IParameterKey.SRC_WIDTH, "imageWidth");
            int jsonDimension2 = getJsonDimension(jSONObject, IParameterKey.SRC_HEIGHT, "imageHeight");
            float scale = getScale(jsonDimension, i11);
            float scale2 = getScale(jsonDimension2, i12);
            int iCountWordPositions = countWordPositions(jSONObjectOptJSONObject);
            if (iCountWordPositions != 0) {
                MOCRResult.Block block = new MOCRResult.Block();
                pageCreateEmptyPage.blocks = new MOCRResult.Block[]{block};
                pageCreateEmptyPage.blockCount = 1;
                block.lineCount = iCountWordPositions;
                block.lines = new MOCRResult.Line[iCountWordPositions];
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                int i13 = 0;
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                            Point[] pointArrJsonToPoints = jsonToPoints(jSONArrayOptJSONArray.optJSONArray(i14), scale, scale2);
                            if (isValidQuad(pointArrJsonToPoints)) {
                                MOCRResult.Word wordCreateWord = createWord(next, pointArrJsonToPoints);
                                MOCRResult.Line line = new MOCRResult.Line();
                                line.wordCount = 1;
                                line.words = new MOCRResult.Word[]{wordCreateWord};
                                line.lRect = copyPoints(pointArrJsonToPoints);
                                line.isCurved = false;
                                block.lines[i13] = line;
                                i13++;
                            }
                        }
                    }
                }
                if (i13 != iCountWordPositions) {
                    MOCRResult.Line[] lineArr = new MOCRResult.Line[i13];
                    System.arraycopy(block.lines, 0, lineArr, 0, i13);
                    block.lines = lineArr;
                    block.lineCount = i13;
                }
                block.bRect = calculateBounds(block.lines);
                return pageCreateEmptyPage;
            }
        }
        return pageCreateEmptyPage;
    }

    private static Point[] jsonToPoints(JSONArray jSONArray, float f11, float f12) {
        if (jSONArray == null || jSONArray.length() < 8) {
            return null;
        }
        Point[] pointArr = new Point[4];
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i11 * 2;
            pointArr[i11] = new Point(Math.round(((float) jSONArray.optDouble(i12)) * f11), Math.round(((float) jSONArray.optDouble(i12 + 1)) * f12));
        }
        return pointArr;
    }

    private static boolean matchesAnyTag(String str, Set<String> set) {
        if (str == null) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (lowerCase.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    private static Set<String> normalizeTags(String[] strArr) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (String str : strArr) {
            if (str != null) {
                String lowerCase = str.trim().toLowerCase(Locale.ROOT);
                if (!lowerCase.isEmpty()) {
                    linkedHashSet.add(lowerCase);
                }
            }
        }
        return linkedHashSet;
    }
}
