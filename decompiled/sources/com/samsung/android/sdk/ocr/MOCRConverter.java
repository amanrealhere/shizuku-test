package com.samsung.android.sdk.ocr;

import android.util.Log;
import com.samsung.android.ocr.MOCRResult;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class MOCRConverter {
    private static final String TAG = "MOCRConverter";

    public static OCRResult.BlockData convertBlock(MOCRResult.Block block, OCRResult.BlockData blockData) {
        if (blockData == null) {
            blockData = new OCRResult.BlockData();
        } else {
            blockData.clear();
        }
        MOCRResult.Line[] lineArr = block.lines;
        if (lineArr == null) {
            Log.e(TAG, "[convertBlock] MOCRResult.Block.lines is null!");
        } else {
            for (MOCRResult.Line line : lineArr) {
                blockData.add(convertLine(line, null));
            }
        }
        blockData.setRect(block.bRect);
        blockData.setTabular(block.isTabular);
        return blockData;
    }

    public static OCRResult.TableCellData convertCell(MOCRResult.TableCell tableCell, OCRResult.TableCellData tableCellData) {
        if (tableCellData == null) {
            tableCellData = new OCRResult.TableCellData();
        } else {
            tableCellData.clear();
        }
        tableCellData.setCellRect(tableCell.cellRect);
        tableCellData.setCellText(tableCell.cellText);
        return tableCellData;
    }

    public static OCRResult.CharData convertChar(MOCRResult.Char r1, OCRResult.CharData charData) {
        if (charData == null) {
            charData = new OCRResult.CharData();
        } else {
            charData.clear();
        }
        charData.setText(r1.getText());
        charData.setRect(r1.cRect);
        return charData;
    }

    public static OCRResult.LineData convertLine(MOCRResult.Line line, OCRResult.LineData lineData) {
        if (lineData == null) {
            lineData = new OCRResult.LineData();
        } else {
            lineData.clear();
        }
        MOCRResult.Word[] wordArr = line.words;
        if (wordArr == null) {
            Log.e(TAG, "[convertLine] MOCRResult.Line.words is null!");
        } else {
            for (MOCRResult.Word word : wordArr) {
                lineData.add(convertWord(word, null));
            }
        }
        lineData.setRect(line.lRect);
        lineData.setCurved(line.isCurved);
        return lineData;
    }

    public static MOCRResult.Page convertOCRResult(OCRResult oCRResult) {
        MOCRResult.Page page = new MOCRResult.Page();
        if (oCRResult.getBlockDataList() == null) {
            Log.e(TAG, "[convertOCRResult] OCRResult.getBlockDataList() is null!");
        } else {
            ArrayList<OCRResult.BlockData> blockDataList = oCRResult.getBlockDataList();
            ArrayList arrayList = new ArrayList();
            Iterator<OCRResult.BlockData> it = blockDataList.iterator();
            while (it.hasNext()) {
                arrayList.add(convertBlock(it.next()));
            }
            page.blocks = (MOCRResult.Block[]) arrayList.toArray(new MOCRResult.Block[0]);
        }
        if (oCRResult.getTableDataList() == null) {
            Log.e(TAG, "[convertOCRResult] OCRResult.getTableDataList() is null!");
            return page;
        }
        ArrayList<OCRResult.TableData> tableDataList = oCRResult.getTableDataList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<OCRResult.TableData> it2 = tableDataList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(convertTable(it2.next()));
        }
        page.tables = (MOCRResult.Table[]) arrayList2.toArray(new MOCRResult.Table[0]);
        return page;
    }

    public static void convertPage(MOCRResult.Page page, OCRResult oCRResult) {
        if (oCRResult == null) {
            oCRResult = new OCRResult();
        } else {
            oCRResult.clearResult();
        }
        MOCRResult.Block[] blockArr = page.blocks;
        if (blockArr == null) {
            Log.e(TAG, "[convertPage] MOCRResult.Page.blocks is null!");
        } else {
            for (MOCRResult.Block block : blockArr) {
                oCRResult.add(convertBlock(block, null));
            }
        }
        MOCRResult.Table[] tableArr = page.tables;
        if (tableArr == null) {
            Log.e(TAG, "[convertPage] MOCRResult.Page.tables is null!");
        } else {
            for (MOCRResult.Table table : tableArr) {
                oCRResult.add(convertTable(table, null));
            }
        }
        oCRResult.logInfo();
    }

    public static OCRResult.TableRowData convertRow(MOCRResult.TableRow tableRow, OCRResult.TableRowData tableRowData) {
        if (tableRowData == null) {
            tableRowData = new OCRResult.TableRowData();
        } else {
            tableRowData.clear();
        }
        MOCRResult.TableCell[] tableCellArr = tableRow.cells;
        if (tableCellArr == null) {
            Log.e(TAG, "[convertRow] MOCRResult.TableRow.cells is null!");
            return tableRowData;
        }
        for (MOCRResult.TableCell tableCell : tableCellArr) {
            tableRowData.add(convertCell(tableCell, null));
        }
        return tableRowData;
    }

    public static OCRResult.TableData convertTable(MOCRResult.Table table, OCRResult.TableData tableData) {
        if (tableData == null) {
            tableData = new OCRResult.TableData();
        } else {
            tableData.clear();
        }
        MOCRResult.TableRow[] tableRowArr = table.rows;
        if (tableRowArr == null) {
            Log.e(TAG, "[convertTable] MOCRResult.Table.rows is null!");
        } else {
            for (MOCRResult.TableRow tableRow : tableRowArr) {
                tableData.add(convertRow(tableRow, null));
            }
        }
        tableData.setTableRect(table.tableRect);
        return tableData;
    }

    public static OCRResult.WordData convertWord(MOCRResult.Word word, OCRResult.WordData wordData) {
        if (wordData == null) {
            wordData = new OCRResult.WordData();
        } else {
            wordData.clear();
        }
        MOCRResult.Char[] charArr = word.chars;
        if (charArr == null) {
            Log.e(TAG, "[convertWord] MOCRResult.Word.chars is null!");
        } else {
            for (MOCRResult.Char r1 : charArr) {
                wordData.add(convertChar(r1, null));
            }
        }
        wordData.setRect(word.wRect);
        wordData.setPoly(word.wPoly);
        return wordData;
    }

    public static MOCRResult.TableCell convertCell(OCRResult.TableCellData tableCellData) {
        MOCRResult.TableCell tableCell = new MOCRResult.TableCell();
        tableCell.cellRect = tableCellData.getCellRect();
        tableCell.cellText = tableCellData.getCellText();
        return tableCell;
    }

    public static MOCRResult.Char convertChar(OCRResult.CharData charData) {
        MOCRResult.Char r1 = new MOCRResult.Char();
        r1.unicode = charData.getText().charAt(0);
        r1.cRect = charData.getRect();
        return r1;
    }

    public static MOCRResult.TableRow convertRow(OCRResult.TableRowData tableRowData) {
        MOCRResult.TableRow tableRow = new MOCRResult.TableRow();
        if (tableRowData.getCellDataList() == null) {
            Log.e(TAG, "[convertRow] OCRResult.TableRowData.getCellDataList() is null!");
            return tableRow;
        }
        ArrayList<OCRResult.TableCellData> cellDataList = tableRowData.getCellDataList();
        ArrayList arrayList = new ArrayList();
        Iterator<OCRResult.TableCellData> it = cellDataList.iterator();
        while (it.hasNext()) {
            arrayList.add(convertCell(it.next()));
        }
        tableRow.cells = (MOCRResult.TableCell[]) arrayList.toArray(new MOCRResult.TableCell[0]);
        return tableRow;
    }

    public static MOCRResult.Table convertTable(OCRResult.TableData tableData) {
        MOCRResult.Table table = new MOCRResult.Table();
        if (tableData.getRowDataList() == null) {
            Log.e(TAG, "[convertTable] OCRResult.TableData.getRowDataList() is null!");
        } else {
            ArrayList<OCRResult.TableRowData> rowDataList = tableData.getRowDataList();
            ArrayList arrayList = new ArrayList();
            Iterator<OCRResult.TableRowData> it = rowDataList.iterator();
            while (it.hasNext()) {
                arrayList.add(convertRow(it.next()));
            }
            table.rows = (MOCRResult.TableRow[]) arrayList.toArray(new MOCRResult.TableRow[0]);
        }
        table.tableRect = tableData.getRect();
        return table;
    }

    public static MOCRResult.Block convertBlock(OCRResult.BlockData blockData) {
        MOCRResult.Block block = new MOCRResult.Block();
        if (blockData.getLineDataList() == null) {
            Log.e(TAG, "[convertBlock] OCRResult.BlockData.getLineDataList() is null!");
        } else {
            ArrayList<OCRResult.LineData> lineDataList = blockData.getLineDataList();
            ArrayList arrayList = new ArrayList();
            Iterator<OCRResult.LineData> it = lineDataList.iterator();
            while (it.hasNext()) {
                arrayList.add(convertLine(it.next()));
            }
            block.lines = (MOCRResult.Line[]) arrayList.toArray(new MOCRResult.Line[0]);
        }
        block.bRect = blockData.getRect();
        block.isTabular = blockData.isTabular();
        return block;
    }

    public static MOCRResult.Line convertLine(OCRResult.LineData lineData) {
        MOCRResult.Line line = new MOCRResult.Line();
        if (lineData.getWordDataList() == null) {
            Log.e(TAG, "[convertLine] MOCRResult.Line.getWordDataList() is null!");
        } else {
            ArrayList<OCRResult.WordData> wordDataList = lineData.getWordDataList();
            ArrayList arrayList = new ArrayList();
            Iterator<OCRResult.WordData> it = wordDataList.iterator();
            while (it.hasNext()) {
                arrayList.add(convertWord(it.next()));
            }
            line.words = (MOCRResult.Word[]) arrayList.toArray(new MOCRResult.Word[0]);
        }
        line.lRect = lineData.getRect();
        line.isCurved = lineData.isCurved();
        return line;
    }

    public static MOCRResult.Word convertWord(OCRResult.WordData wordData) {
        MOCRResult.Word word = new MOCRResult.Word();
        if (wordData.getCharDataList() == null) {
            Log.e(TAG, "[convertWord] OCRResult.WordData.getCharDataList() is null!");
        } else {
            ArrayList<OCRResult.CharData> charDataList = wordData.getCharDataList();
            ArrayList arrayList = new ArrayList();
            Iterator<OCRResult.CharData> it = charDataList.iterator();
            while (it.hasNext()) {
                arrayList.add(convertChar(it.next()));
            }
            word.chars = (MOCRResult.Char[]) arrayList.toArray(new MOCRResult.Char[0]);
        }
        word.wRect = wordData.getRect();
        word.wordText = wordData.getText();
        word.wPoly = wordData.getPoly();
        return word;
    }
}
