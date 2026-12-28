package com.samsung.android.app.sdk.deepsky.textextraction.selectionui.barcode;

import android.content.Context;
import android.graphics.Point;
import androidx.fragment.app.AbstractActivityC0464l0;
import androidx.fragment.app.C0459k;
import com.samsung.android.app.sdk.deepsky.barcode.result.Barcode;
import com.samsung.android.app.sdk.deepsky.textextraction.logger.LibLogger;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.data.SelectableBarcode;
import com.samsung.android.app.sdk.deepsky.textextraction.selectionui.helper.LockScreenHelper;
import com.samsung.android.app.sdk.deepsky.textextraction.util.PointUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC6405j;
import kotlin.jvm.internal.Ref$BooleanRef;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.C7339v;
import p008a7.C0153r;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\t\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u000b\u0010\u0015J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\r¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001f0\r¢\u0006\u0004\b \u0010\u0018J\r\u0010!\u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u001c\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010%¨\u0006("}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeHelper;", "", "Landroid/content/Context;", "context", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeDialogListener;", "listener", "<init>", "(Landroid/content/Context;Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeDialogListener;)V", "Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;", "barcode", "", "showBarcodeDialog", "(Lcom/samsung/android/app/sdk/deepsky/barcode/result/Barcode;)Z", "", "barcodeList", "", "setBarcodeList", "(Ljava/util/List;)V", "", "x", "y", "(II)Z", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/data/SelectableBarcode;", "getSelectedBarcodes", "()Ljava/util/List;", "", "imageRatio", "Landroid/graphics/Point;", "centerOffset", "updateSelectableBarcodes", "(FLandroid/graphics/Point;)V", "", "makeHighlightPolyPerBarcode", "clearAllSelection", "()V", "Landroid/content/Context;", "Lcom/samsung/android/app/sdk/deepsky/textextraction/selectionui/barcode/BarcodeDialogListener;", "Ljava/util/List;", "selectableBarcodeList", "Companion", "deepsky-sdk-textextraction-9.5.40_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BarcodeHelper {
    private List<Barcode> barcodeList;
    private final Context context;
    private final BarcodeDialogListener listener;
    private List<SelectableBarcode> selectableBarcodeList;

    public BarcodeHelper(Context context, BarcodeDialogListener listener) {
        AbstractC6405j.m14278f(context, "context");
        AbstractC6405j.m14278f(listener, "listener");
        this.context = context;
        this.listener = listener;
        C7339v c7339v = C7339v.f30921a;
        this.barcodeList = c7339v;
        this.selectableBarcodeList = c7339v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showBarcodeDialog$lambda$0(SelectableBarcode selectableBarcode, Ref$BooleanRef ref$BooleanRef, BarcodeHelper barcodeHelper, Barcode barcode) {
        selectableBarcode.setSelected(true);
        ref$BooleanRef.f28135a = barcodeHelper.showBarcodeDialog(barcode);
        return Unit.f28134a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showBarcodeDialog$lambda$1(Ref$BooleanRef ref$BooleanRef) {
        ref$BooleanRef.f28135a = false;
        return Unit.f28134a;
    }

    public final void clearAllSelection() {
        Iterator<T> it = this.selectableBarcodeList.iterator();
        while (it.hasNext()) {
            ((SelectableBarcode) it.next()).setSelected(false);
        }
    }

    public final List<SelectableBarcode> getSelectedBarcodes() {
        List<SelectableBarcode> list = this.selectableBarcodeList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SelectableBarcode) obj).getIsSelected()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List<Point[]> makeHighlightPolyPerBarcode() {
        List<SelectableBarcode> list = this.selectableBarcodeList;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((SelectableBarcode) it.next()).getPoly());
        }
        return arrayList;
    }

    public final void setBarcodeList(List<Barcode> barcodeList) {
        AbstractC6405j.m14278f(barcodeList, "barcodeList");
        this.barcodeList = barcodeList;
    }

    public final boolean showBarcodeDialog(int x2, int y6) {
        for (Pair pair : AbstractC7332o.m15715C0(this.barcodeList, this.selectableBarcodeList)) {
            Barcode barcode = (Barcode) pair.f28131a;
            SelectableBarcode selectableBarcode = (SelectableBarcode) pair.f28132b;
            if (PointUtil.INSTANCE.isPointInsidePoly(new Point(x2, y6), selectableBarcode.getPoly())) {
                Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                LockScreenHelper.INSTANCE.requestDismissKeyguard(this.context, new C0459k(selectableBarcode, ref$BooleanRef, this, barcode, 3), new C0153r(23, ref$BooleanRef));
                return ref$BooleanRef.f28135a;
            }
        }
        return false;
    }

    public final void updateSelectableBarcodes(float imageRatio, Point centerOffset) {
        AbstractC6405j.m14278f(centerOffset, "centerOffset");
        List<Barcode> list = this.barcodeList;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new SelectableBarcode(PointUtil.INSTANCE.getTransformedPoly(((Barcode) it.next()).getPoly(), imageRatio, centerOffset)));
        }
        this.selectableBarcodeList = arrayList;
    }

    private final boolean showBarcodeDialog(Barcode barcode) {
        if (this.context instanceof AbstractActivityC0464l0) {
            new BarcodeDialogFragment(this.context, this.listener, barcode).show(((AbstractActivityC0464l0) this.context).m1360w(), "BarcodeHelper");
            return true;
        }
        LibLogger.m5342e("BarcodeHelper", "Context is not fragmentActivity, so the view cannot show dialogs.");
        return false;
    }
}
