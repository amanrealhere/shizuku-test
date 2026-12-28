package com.samsung.android.sdk.scs.p071ai.core;

import android.os.Bundle;
import com.samsung.android.sdk.routines.p070v3.data.parameter.representation.ParameterRepresentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p004a3.AbstractC0073a;

/* JADX INFO: loaded from: classes2.dex */
public final class SteNameEntity {
    public static final String KEY_ANCHOR = "anchor";
    public static final String KEY_BIRTH_ORDER = "birth_order";
    public static final String KEY_RELATIONSHIP = "relationship";
    public static final String KEY_TARGET = "target";
    private final String mAnchor;
    private final String mBirthOrder;
    private final String mRelationship;
    private final String mTarget;

    public SteNameEntity(String str, String str2, String str3, String str4) {
        this.mTarget = str;
        this.mAnchor = str2;
        this.mRelationship = str3;
        this.mBirthOrder = str4;
    }

    public static SteNameEntity fromBundle(Bundle bundle) {
        return bundle == null ? new SteNameEntity(null, null, null, null) : new SteNameEntity(bundle.getString("target"), bundle.getString(KEY_ANCHOR), bundle.getString(KEY_RELATIONSHIP), bundle.getString(KEY_BIRTH_ORDER));
    }

    public static List<SteNameEntity> fromResult(GenericInferenceResult genericInferenceResult) {
        ArrayList parcelableArrayList;
        Bundle bundle = genericInferenceResult != null ? genericInferenceResult.getBundle() : null;
        if (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("result")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(parcelableArrayList.size());
        Iterator it = parcelableArrayList.iterator();
        while (it.hasNext()) {
            arrayList.add(fromBundle((Bundle) it.next()));
        }
        return arrayList;
    }

    public String getAnchor() {
        return this.mAnchor;
    }

    public String getBirthOrder() {
        return this.mBirthOrder;
    }

    public String getRelationship() {
        return this.mRelationship;
    }

    public String getTarget() {
        return this.mTarget;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("SteNameEntity{target=");
        sb2.append(this.mTarget);
        sb2.append(", anchor=");
        sb2.append(this.mAnchor);
        sb2.append(", relationship=");
        sb2.append(this.mRelationship);
        sb2.append(", birthOrder=");
        return AbstractC0073a.m167s(sb2, this.mBirthOrder, ParameterRepresentation.LINKED_PATTERN_SUBSEQUENT);
    }
}
