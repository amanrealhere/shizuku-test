package com.samsung.android.sdk.ocr;

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Log;
import com.samsung.android.sdk.pen.ocr.SpenOcrBlockData;
import com.samsung.android.sdk.pen.ocr.SpenOcrCharData;
import com.samsung.android.sdk.pen.ocr.SpenOcrLineData;
import com.samsung.android.sdk.pen.ocr.SpenOcrPageData;
import com.samsung.android.sdk.pen.ocr.SpenOcrTableCellData;
import com.samsung.android.sdk.pen.ocr.SpenOcrTableData;
import com.samsung.android.sdk.pen.ocr.SpenOcrTableRowData;
import com.samsung.android.sdk.pen.ocr.SpenOcrWordData;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class SOCRConverter {
    private static final String TAG = "SOCRConverter";

    private static void CreateCharDataForLegacyLibrary(SpenOcrWordData spenOcrWordData) {
        if (!isLegacyWordData(spenOcrWordData)) {
            Log.i(TAG, "Word data is not legacy so it doesn't need to generate characters");
            return;
        }
        String legacyText = spenOcrWordData.getLegacyText();
        int length = legacyText.length();
        ArrayList<Point[]> charRects = spenOcrWordData.getCharRects();
        int i11 = 0;
        if (charRects.size() == length) {
            while (i11 < length) {
                SpenOcrCharData spenOcrCharData = new SpenOcrCharData();
                int i12 = i11 + 1;
                spenOcrCharData.setText(legacyText.substring(i11, i12));
                spenOcrCharData.setRect(charRects.get(i11));
                spenOcrWordData.add(spenOcrCharData);
                i11 = i12;
            }
            return;
        }
        Point[] rect = spenOcrWordData.getRect();
        Point point = rect[0];
        Point point2 = rect[1];
        Point point3 = rect[2];
        Point point4 = rect[3];
        Log.i(TAG, String.format("Converting a word into %d character list", Integer.valueOf(length)));
        while (i11 < length) {
            SpenOcrCharData spenOcrCharData2 = new SpenOcrCharData();
            int i13 = i11 + 1;
            spenOcrCharData2.setText(legacyText.substring(i11, i13));
            spenOcrCharData2.setRect(new Point[]{getSplitPoint(point, point2, i11, length), getSplitPoint(point, point2, i13, length), getSplitPoint(point4, point3, i13, length), getSplitPoint(point4, point3, i11, length)});
            spenOcrWordData.add(spenOcrCharData2);
            i11 = i13;
        }
    }

    public static OCRResult.BlockData convertBlock(SpenOcrBlockData spenOcrBlockData, OCRResult.BlockData blockData) {
        if (blockData == null) {
            blockData = new OCRResult.BlockData();
        } else {
            blockData.clear();
        }
        Iterator<SpenOcrLineData> it = spenOcrBlockData.getLineDataList().iterator();
        while (it.hasNext()) {
            blockData.add(convertLine(it.next(), (OCRResult.LineData) null));
        }
        blockData.setRect(spenOcrBlockData.getRect());
        return blockData;
    }

    public static OCRResult.TableCellData convertCell(SpenOcrTableCellData spenOcrTableCellData, OCRResult.TableCellData tableCellData) {
        if (tableCellData == null) {
            tableCellData = new OCRResult.TableCellData();
        } else {
            tableCellData.clear();
        }
        tableCellData.setCellRect(spenOcrTableCellData.getRect());
        tableCellData.setCellText(spenOcrTableCellData.getText());
        return tableCellData;
    }

    public static OCRResult.CharData convertChar(SpenOcrCharData spenOcrCharData, OCRResult.CharData charData) {
        if (charData == null) {
            charData = new OCRResult.CharData();
        } else {
            charData.clear();
        }
        charData.setText(spenOcrCharData.getText());
        charData.setRect(spenOcrCharData.getRect());
        return charData;
    }

    public static OCRResult.LineData convertLine(SpenOcrLineData spenOcrLineData, OCRResult.LineData lineData) {
        if (lineData == null) {
            lineData = new OCRResult.LineData();
        } else {
            lineData.clear();
        }
        Iterator<SpenOcrWordData> it = spenOcrLineData.getWordDataList().iterator();
        while (it.hasNext()) {
            lineData.add(convertWord(it.next(), (OCRResult.WordData) null));
        }
        lineData.setRect(spenOcrLineData.getRect());
        lineData.setAngle(spenOcrLineData.getAngle());
        return lineData;
    }

    public static void convertPage(SpenOcrPageData spenOcrPageData, OCRResult oCRResult) {
        if (oCRResult == null) {
            oCRResult = new OCRResult();
        } else {
            oCRResult.clearResult();
        }
        Iterator<SpenOcrBlockData> it = spenOcrPageData.getTextBlockList().iterator();
        while (it.hasNext()) {
            oCRResult.add(convertBlock(it.next(), null));
        }
        Iterator<SpenOcrTableData> it2 = spenOcrPageData.getTextTableList().iterator();
        while (it2.hasNext()) {
            oCRResult.add(convertTable(it2.next(), null));
        }
        oCRResult.logInfo();
    }

    public static OCRResult.TableRowData convertRow(SpenOcrTableRowData spenOcrTableRowData, OCRResult.TableRowData tableRowData) {
        if (tableRowData == null) {
            tableRowData = new OCRResult.TableRowData();
        } else {
            tableRowData.clear();
        }
        Iterator<SpenOcrTableCellData> it = spenOcrTableRowData.getCellDataList().iterator();
        while (it.hasNext()) {
            tableRowData.add(convertCell(it.next(), null));
        }
        return tableRowData;
    }

    public static OCRResult.TableData convertTable(SpenOcrTableData spenOcrTableData, OCRResult.TableData tableData) {
        if (tableData == null) {
            tableData = new OCRResult.TableData();
        } else {
            tableData.clear();
        }
        Iterator<SpenOcrTableRowData> it = spenOcrTableData.getRowDataList().iterator();
        while (it.hasNext()) {
            tableData.add(convertRow(it.next(), null));
        }
        tableData.setTableRect(spenOcrTableData.getRect());
        return tableData;
    }

    public static OCRResult.WordData convertWord(SpenOcrWordData spenOcrWordData, OCRResult.WordData wordData) {
        if (wordData == null) {
            wordData = new OCRResult.WordData();
        } else {
            wordData.clear();
        }
        CreateCharDataForLegacyLibrary(spenOcrWordData);
        Iterator<SpenOcrCharData> it = spenOcrWordData.getCharDataList().iterator();
        while (it.hasNext()) {
            wordData.add(convertChar(it.next(), (OCRResult.CharData) null));
        }
        wordData.setRect(spenOcrWordData.getRect());
        wordData.setPoly(spenOcrWordData.getPoly());
        return wordData;
    }

    private static Point getSplitPoint(Point point, Point point2, int i11, int i12) {
        int i13 = i12 - i11;
        float f11 = i12;
        return new Point((int) (((point2.x * i11) + (point.x * i13)) / f11), (int) (((point2.y * i11) + (point.y * i13)) / f11));
    }

    private static boolean isLegacyWordData(SpenOcrWordData spenOcrWordData) {
        if (TextUtils.isEmpty(spenOcrWordData.getLegacyText())) {
            Log.i(TAG, "No legacy conversion: legacy word text has not been assigned");
            return false;
        }
        ArrayList<SpenOcrCharData> charDataList = spenOcrWordData.getCharDataList();
        if (charDataList != null && charDataList.size() > 0) {
            Log.i(TAG, "No legacy conversion: charDataList is not empty");
            return false;
        }
        Point[] rect = spenOcrWordData.getRect();
        if (rect != null && rect.length == 4) {
            return true;
        }
        Log.i(TAG, "No legacy conversion: word Rect is not defined");
        return false;
    }

    public static SpenOcrCharData convertChar(OCRResult.CharData charData, SpenOcrCharData spenOcrCharData) {
        if (spenOcrCharData == null) {
            spenOcrCharData = new SpenOcrCharData();
        } else {
            spenOcrCharData.clear();
        }
        spenOcrCharData.setText(charData.getText());
        spenOcrCharData.setRect(charData.getRect());
        return spenOcrCharData;
    }

    public static SpenOcrLineData convertLine(OCRResult.LineData lineData, SpenOcrLineData spenOcrLineData) {
        if (spenOcrLineData == null) {
            spenOcrLineData = new SpenOcrLineData();
        } else {
            spenOcrLineData.clear();
        }
        Iterator<OCRResult.WordData> it = lineData.getWordDataList().iterator();
        while (it.hasNext()) {
            spenOcrLineData.add(convertWord(it.next(), (SpenOcrWordData) null));
        }
        spenOcrLineData.setRect(lineData.getRect());
        spenOcrLineData.setAngle(lineData.getAngle());
        return spenOcrLineData;
    }

    public static SpenOcrWordData convertWord(OCRResult.WordData wordData, SpenOcrWordData spenOcrWordData) {
        if (spenOcrWordData == null) {
            spenOcrWordData = new SpenOcrWordData();
        } else {
            spenOcrWordData.clear();
        }
        Iterator<OCRResult.CharData> it = wordData.getCharDataList().iterator();
        while (it.hasNext()) {
            spenOcrWordData.add(convertChar(it.next(), (SpenOcrCharData) null));
        }
        spenOcrWordData.setText(wordData.getText());
        spenOcrWordData.setRect(wordData.getRect());
        return spenOcrWordData;
    }
}
