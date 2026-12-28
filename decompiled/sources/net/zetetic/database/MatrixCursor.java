package net.zetetic.database;

import android.database.CursorIndexOutOfBoundsException;
import java.util.ArrayList;
import p004a3.AbstractC0073a;
import p474u9.AbstractC10177l0;

/* JADX INFO: loaded from: classes2.dex */
public class MatrixCursor extends AbstractCursor {
    private final int columnCount;
    private final String[] columnNames;
    private Object[] data;
    private int rowCount;

    public class RowBuilder {
        private final int endIndex;
        private int index;

        public RowBuilder(int i11, int i12) {
            this.index = i11;
            this.endIndex = i12;
        }

        public RowBuilder add(Object obj) {
            if (this.index == this.endIndex) {
                throw new CursorIndexOutOfBoundsException("No more columns left.");
            }
            Object[] objArr = MatrixCursor.this.data;
            int i11 = this.index;
            this.index = i11 + 1;
            objArr[i11] = obj;
            return this;
        }
    }

    public MatrixCursor(String[] strArr, int i11) {
        this.rowCount = 0;
        this.columnNames = strArr;
        int length = strArr.length;
        this.columnCount = length;
        this.data = new Object[length * (i11 < 1 ? 1 : i11)];
    }

    private void ensureCapacity(int i11) {
        Object[] objArr = this.data;
        if (i11 > objArr.length) {
            int length = objArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            Object[] objArr2 = new Object[i11];
            this.data = objArr2;
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
    }

    private Object get(int i11) {
        int i12;
        if (i11 < 0 || i11 >= (i12 = this.columnCount)) {
            StringBuilder sbM19444j = AbstractC10177l0.m19444j(i11, "Requested column: ", ", # of columns: ");
            sbM19444j.append(this.columnCount);
            throw new CursorIndexOutOfBoundsException(sbM19444j.toString());
        }
        int i13 = this.mPos;
        if (i13 < 0) {
            throw new CursorIndexOutOfBoundsException("Before first row.");
        }
        if (i13 < this.rowCount) {
            return this.data[(i13 * i12) + i11];
        }
        throw new CursorIndexOutOfBoundsException("After last row.");
    }

    public void addRow(Object[] objArr) {
        int length = objArr.length;
        int i11 = this.columnCount;
        if (length != i11) {
            throw new IllegalArgumentException("columnNames.length = " + this.columnCount + ", columnValues.length = " + objArr.length);
        }
        int i12 = this.rowCount;
        this.rowCount = i12 + 1;
        int i13 = i12 * i11;
        ensureCapacity(i11 + i13);
        System.arraycopy(objArr, 0, this.data, i13, this.columnCount);
    }

    @Override // net.zetetic.database.AbstractCursor
    public void fillWindow(int i11, CursorWindow cursorWindow) {
        DatabaseUtils.cursorFillWindow(this, i11, cursorWindow);
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public String[] getColumnNames() {
        return this.columnNames;
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public int getCount() {
        return this.rowCount;
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public double getDouble(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return 0.0d;
        }
        return obj instanceof Number ? ((Number) obj).doubleValue() : Double.parseDouble(obj.toString());
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public float getFloat(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return 0.0f;
        }
        return obj instanceof Number ? ((Number) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public int getInt(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return 0;
        }
        return obj instanceof Number ? ((Number) obj).intValue() : Integer.parseInt(obj.toString());
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public long getLong(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return 0L;
        }
        return obj instanceof Number ? ((Number) obj).longValue() : Long.parseLong(obj.toString());
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public short getShort(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return (short) 0;
        }
        return obj instanceof Number ? ((Number) obj).shortValue() : Short.parseShort(obj.toString());
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public String getString(int i11) {
        Object obj = get(i11);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public int getType(int i11) {
        return DatabaseUtils.getTypeOfObject(get(i11));
    }

    @Override // net.zetetic.database.AbstractCursor, android.database.Cursor
    public boolean isNull(int i11) {
        return get(i11) == null;
    }

    public RowBuilder newRow() {
        int i11 = this.rowCount + 1;
        this.rowCount = i11;
        int i12 = i11 * this.columnCount;
        ensureCapacity(i12);
        return new RowBuilder(i12 - this.columnCount, i12);
    }

    @Override // net.zetetic.database.AbstractCursor
    public boolean onMove(int i11, int i12) {
        return true;
    }

    public MatrixCursor(String[] strArr) {
        this(strArr, 16);
    }

    public void addRow(Iterable<?> iterable) {
        int i11 = this.rowCount;
        int i12 = this.columnCount;
        int i13 = i11 * i12;
        int i14 = i12 + i13;
        ensureCapacity(i14);
        if (iterable instanceof ArrayList) {
            addRow((ArrayList) iterable, i13);
            return;
        }
        Object[] objArr = this.data;
        for (Object obj : iterable) {
            if (i13 != i14) {
                objArr[i13] = obj;
                i13++;
            } else {
                throw new IllegalArgumentException("columnValues.size() > columnNames.length");
            }
        }
        if (i13 == i14) {
            this.rowCount++;
            return;
        }
        throw new IllegalArgumentException("columnValues.size() < columnNames.length");
    }

    private void addRow(ArrayList<?> arrayList, int i11) {
        int size = arrayList.size();
        if (size == this.columnCount) {
            this.rowCount++;
            Object[] objArr = this.data;
            for (int i12 = 0; i12 < size; i12++) {
                objArr[i11 + i12] = arrayList.get(i12);
            }
            return;
        }
        throw new IllegalArgumentException(AbstractC0073a.m156h(this.columnCount, size, ", columnValues.size() = ", new StringBuilder("columnNames.length = ")));
    }
}
