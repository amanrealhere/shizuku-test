package com.samsung.android.app.sdk.deepsky.classifier;

import android.app.RemoteAction;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.textclassifier.TextClassification;
import com.samsung.android.lvmmanager.p065ai.direct.C2824b;
import com.samsung.android.scs.p069ai.sdkcommon.asr.C2843a;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;
import p014aj.C0265c;
import p265kk.C6365a;
import p394qf.C8571a;

/* JADX INFO: loaded from: classes.dex */
public abstract class TextClassifierExtraUtils {
    public static String getActionId(TextClassification textClassification, RemoteAction remoteAction) {
        Objects.requireNonNull(textClassification);
        Objects.requireNonNull(remoteAction);
        return (String) Optional.ofNullable(getEntityExtras(textClassification, remoteAction)).map(new C2824b(20)).orElse("");
    }

    private static Bundle getEntityExtras(TextClassification textClassification, RemoteAction remoteAction) {
        int iIndexOf = textClassification.getActions().indexOf(remoteAction);
        Bundle extras = textClassification.getExtras();
        int entityIndex = getEntityIndex(extras, iIndexOf);
        return (Bundle) Optional.ofNullable(extras).map(new C2824b(21)).filter(new C2843a(entityIndex, 4)).map(new C8571a(entityIndex, 1)).filter(new C0265c(4)).map(new C2824b(22)).orElse(null);
    }

    private static int getEntityIndex(Bundle bundle, int i11) {
        return ((Integer) Optional.ofNullable(bundle).map(new C2824b(18)).filter(new C2843a(i11, 3)).map(new C8571a(i11, 0)).orElse(0)).intValue();
    }

    public static String getEntityText(TextClassification textClassification, RemoteAction remoteAction) {
        Objects.requireNonNull(textClassification);
        Objects.requireNonNull(remoteAction);
        return (String) Optional.ofNullable(getEntityExtras(textClassification, remoteAction)).map(new C2824b(23)).orElseGet(new C6365a(2, textClassification));
    }

    public static String getEntityType(TextClassification textClassification, RemoteAction remoteAction) {
        Objects.requireNonNull(textClassification);
        Objects.requireNonNull(remoteAction);
        return (String) Optional.ofNullable(getEntityExtras(textClassification, remoteAction)).map(new C2824b(19)).orElse("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getActionId$10(Bundle bundle) {
        return bundle.getString("action-id");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ArrayList lambda$getEntityExtras$6(Bundle bundle) {
        return bundle.getParcelableArrayList("entities");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getEntityExtras$7(int i11, ArrayList arrayList) {
        return i11 >= 0 && i11 < arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Parcelable lambda$getEntityExtras$8(int i11, ArrayList arrayList) {
        return (Parcelable) arrayList.get(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getEntityExtras$9(Parcelable parcelable) {
        return parcelable instanceof Bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int[] lambda$getEntityIndex$3(Bundle bundle) {
        return bundle.getIntArray("entity-index");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$getEntityIndex$4(int i11, int[] iArr) {
        return i11 < iArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer lambda$getEntityIndex$5(int i11, int[] iArr) {
        return Integer.valueOf(iArr[i11]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getEntityText$1(Bundle bundle) {
        return bundle.getString("text");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getEntityText$2(TextClassification textClassification) {
        return (String) Optional.ofNullable(textClassification.getText()).orElse("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getEntityType$0(Bundle bundle) {
        return bundle.getString("entity-type");
    }
}
