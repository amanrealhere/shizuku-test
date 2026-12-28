package p386q4;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import p545x9.AbstractC11792l6;

/* JADX INFO: renamed from: q4.f */
/* JADX INFO: loaded from: classes.dex */
public final class C8511f extends AbstractC11792l6 {

    /* JADX INFO: renamed from: a */
    public final TextView f36081a;

    /* JADX INFO: renamed from: b */
    public final C8509d f36082b;

    /* JADX INFO: renamed from: c */
    public boolean f36083c = true;

    public C8511f(TextView textView) {
        this.f36081a = textView;
        this.f36082b = new C8509d(textView);
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: a */
    public final InputFilter[] mo17611a(InputFilter[] inputFilterArr) {
        if (!this.f36083c) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i11 = 0; i11 < inputFilterArr.length; i11++) {
                InputFilter inputFilter = inputFilterArr[i11];
                if (inputFilter instanceof C8509d) {
                    sparseArray.put(i11, inputFilter);
                }
            }
            if (sparseArray.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArray.size()];
            int i12 = 0;
            for (int i13 = 0; i13 < length; i13++) {
                if (sparseArray.indexOfKey(i13) < 0) {
                    inputFilterArr2[i12] = inputFilterArr[i13];
                    i12++;
                }
            }
            return inputFilterArr2;
        }
        int length2 = inputFilterArr.length;
        int i14 = 0;
        while (true) {
            C8509d c8509d = this.f36082b;
            if (i14 >= length2) {
                InputFilter[] inputFilterArr3 = new InputFilter[inputFilterArr.length + 1];
                System.arraycopy(inputFilterArr, 0, inputFilterArr3, 0, length2);
                inputFilterArr3[length2] = c8509d;
                return inputFilterArr3;
            }
            if (inputFilterArr[i14] == c8509d) {
                return inputFilterArr;
            }
            i14++;
        }
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: b */
    public final boolean mo17612b() {
        return this.f36083c;
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: c */
    public final void mo17613c(boolean z9) {
        if (z9) {
            TextView textView = this.f36081a;
            textView.setTransformationMethod(mo17615e(textView.getTransformationMethod()));
        }
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: d */
    public final void mo17614d(boolean z9) {
        this.f36083c = z9;
        TextView textView = this.f36081a;
        textView.setTransformationMethod(mo17615e(textView.getTransformationMethod()));
        textView.setFilters(mo17611a(textView.getFilters()));
    }

    @Override // p545x9.AbstractC11792l6
    /* JADX INFO: renamed from: e */
    public final TransformationMethod mo17615e(TransformationMethod transformationMethod) {
        if (this.f36083c) {
            return ((transformationMethod instanceof C8515j) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new C8515j(transformationMethod);
        }
        return transformationMethod instanceof C8515j ? ((C8515j) transformationMethod).f36090a : transformationMethod;
    }
}
