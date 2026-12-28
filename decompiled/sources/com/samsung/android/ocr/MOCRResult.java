package com.samsung.android.ocr;

import android.graphics.Point;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MOCRResult {

    public static class Block {
        public Point[] bRect;
        public int isTabular;
        private int lang;
        public int lineCount;
        public Line[] lines;

        public String getText() {
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            while (true) {
                Line[] lineArr = this.lines;
                if (i11 >= lineArr.length) {
                    return sb2.toString();
                }
                sb2.append(lineArr[i11].getText());
                if (i11 < this.lines.length) {
                    sb2.append("\n");
                }
                i11++;
            }
        }
    }

    public static class Char {
        public Point[] cRect;
        public int unicode;

        public String getText() {
            return Character.toString((char) this.unicode);
        }
    }

    public static class DocColumn {
        public int[] blockIds;
        public Point[] colRect;
    }

    public static class Document {
        public int columnCount;
        public DocColumn[] columns;
        public Point[] docRect;
    }

    public static class Layout {
        public float conf;
        public Point[] lRect;
        public int layoutType;
    }

    public static class Line {
        public boolean isCurved;
        public Point[] lRect;
        public int lang;
        public int wordCount;
        public Word[] words;

        public String getText() {
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            while (true) {
                Word[] wordArr = this.words;
                if (i11 >= wordArr.length) {
                    return sb2.toString().trim();
                }
                Word word = wordArr[i11];
                if (word.getText() != null) {
                    sb2.append(word.getText());
                    if (i11 < this.words.length) {
                        sb2.append(" ");
                    }
                }
                i11++;
            }
        }
    }

    public static class Page {
        private static final String TAG = "Page";
        public int blockCount;
        public Block[] blocks;
        public boolean debugViTExec;
        public Document document;
        public Layout[] layouts;
        public int ocrLang;
        public Table[] tables;

        public String getText() {
            StringBuilder sb2 = new StringBuilder();
            MOCRLog.m8464d(TAG, this.blockCount + " blocks");
            if (this.blockCount > 0) {
                for (Block block : this.blocks) {
                    sb2.append(block.getText());
                }
            }
            return sb2.toString().trim();
        }
    }

    public static class Table {
        public TableCell[] cells;
        int columnCount;
        public TableColumn[] columns;
        int rowCount;
        public TableRow[] rows;
        public Point[] tableRect;

        public String getText() {
            StringBuilder sb2 = new StringBuilder("<table border=1 style='text-align:center;'>\n");
            TableRow[] tableRowArr = this.rows;
            if (tableRowArr != null) {
                for (TableRow tableRow : tableRowArr) {
                    sb2.append("<tr>\n");
                    TableCell[] tableCellArr = tableRow.cells;
                    if (tableCellArr != null) {
                        for (TableCell tableCell : tableCellArr) {
                            if (tableCell.colSpan > 1 || tableCell.rowSpan > 1) {
                                sb2.append("<td colspan=\"" + tableCell.colSpan + "\" rowspan=\"" + tableCell.rowSpan + "\" >\n");
                            } else {
                                sb2.append("<td>\n");
                            }
                            sb2.append(tableCell.cellText + "\n");
                            sb2.append("</td>\n");
                        }
                    }
                    sb2.append("</tr>\n");
                }
            }
            sb2.append("</table>\n");
            return sb2.toString().trim();
        }
    }

    public static class TableCell {
        public Point[] cellRect;
        public String cellText;
        public int colSpan;
        public int rowSpan;
    }

    public static class TableColumn {
        public TableCell[] cells;
        public Point[] colRect;
        int rowCount;
    }

    public static class TableRow {
        public TableCell[] cells;
        int columnCount;
    }

    public static class Word {
        public int charCount;
        public Char[] chars;
        public float conf;
        public int lang;
        public Point[] tlPoly;
        public Point[] wPoly;
        public Point[] wRect;
        public String wordText;

        public String getText() {
            return this.wordText;
        }
    }

    public static class TreeNode {
        public List<TreeNode> children = new ArrayList();
        public String key;
        public String value;

        public String toString(int i11) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  ".repeat(i11));
            sb2.append(this.key);
            sb2.append(": ");
            sb2.append(this.value);
            sb2.append("\n");
            Iterator<TreeNode> it = this.children.iterator();
            while (it.hasNext()) {
                sb2.append(it.next().toString(i11 + 1));
            }
            return sb2.toString();
        }

        public String toString() {
            return toString(0);
        }
    }
}
