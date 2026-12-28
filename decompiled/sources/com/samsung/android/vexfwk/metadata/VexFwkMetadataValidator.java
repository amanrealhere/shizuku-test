package com.samsung.android.vexfwk.metadata;

import android.util.Log;
import com.samsung.android.lib.episode.EternalContract;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import mu.AbstractC7332o;
import mu.AbstractC7333p;
import mu.InterfaceC7342y;
import p004a3.AbstractC0073a;
import p522w9.AbstractC11324tf;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m14255d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\"\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\nH\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m14256d2 = {"Lcom/samsung/android/vexfwk/metadata/VexFwkMetadataValidator;", "", "<init>", "()V", "TAG", "", EternalContract.METHOD_VALIDATE, "", "validateKeyMatching", "getDuplicates", "", "T", "list", "validateKeyUniqueness", "validateTagMatched", "VexFrameworkSDK_forInternalRelease"}, m14257k = 1, m14258mv = {2, 0, 0}, m14260xi = 48)
public final class VexFwkMetadataValidator {
    public static final VexFwkMetadataValidator INSTANCE = new VexFwkMetadataValidator();
    private static final String TAG = "VexFwkMetadataValidator";

    private VexFwkMetadataValidator() {
    }

    private final <T> List<T> getDuplicates(final List<? extends T> list) {
        Map mapM20571a = AbstractC11324tf.m20571a(new InterfaceC7342y() { // from class: com.samsung.android.vexfwk.metadata.VexFwkMetadataValidator$getDuplicates$$inlined$groupingBy$1
            @Override // mu.InterfaceC7342y
            public T keyOf(T element) {
                return element;
            }

            @Override // mu.InterfaceC7342y
            public Iterator<T> sourceIterator() {
                return list.iterator();
            }
        });
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapM20571a.entrySet()) {
            if (((Number) entry.getValue()).intValue() > 1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return AbstractC7332o.m15762v0(linkedHashMap.keySet());
    }

    private final boolean validateKeyUniqueness() {
        VexFwkMetadataKey.Companion companion = VexFwkMetadataKey.INSTANCE;
        ArrayList arrayList = new ArrayList(AbstractC7333p.m15774d(companion, 10));
        Iterator<VexFwkMetadataKey<?>> it = companion.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        List duplicates = getDuplicates(arrayList);
        Iterator it2 = duplicates.iterator();
        while (it2.hasNext()) {
            Log.e(TAG, "Duplicate name found: " + ((String) it2.next()));
        }
        boolean zIsEmpty = duplicates.isEmpty();
        VexFwkMetadataKey.Companion companion2 = VexFwkMetadataKey.INSTANCE;
        ArrayList arrayList2 = new ArrayList(AbstractC7333p.m15774d(companion2, 10));
        Iterator<VexFwkMetadataKey<?>> it3 = companion2.iterator();
        while (it3.hasNext()) {
            arrayList2.add(Integer.valueOf(it3.next().getTag()));
        }
        List duplicates2 = getDuplicates(arrayList2);
        Iterator it4 = duplicates2.iterator();
        while (it4.hasNext()) {
            Log.e(TAG, "Duplicate name found: " + ((Number) it4.next()).intValue());
        }
        return zIsEmpty && duplicates2.isEmpty();
    }

    private final boolean validateTagMatched() {
        Iterable<VexFwkMetadataKey> iterable = VexFwkMetadataKey.INSTANCE;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            return true;
        }
        for (VexFwkMetadataKey vexFwkMetadataKey : iterable) {
            int tag = VexFwkMetadataNative.INSTANCE.getTag(vexFwkMetadataKey.getName());
            boolean z9 = tag != vexFwkMetadataKey.getTag();
            if (z9) {
                String name = vexFwkMetadataKey.getName();
                int tag2 = vexFwkMetadataKey.getTag();
                StringBuilder sbM171w = AbstractC0073a.m171w("Mismatched tag found: ", tag, name, " (expected: ", ", actual: ");
                sbM171w.append(tag2);
                sbM171w.append(")");
                Log.e(TAG, sbM171w.toString());
            }
            if (z9) {
                return false;
            }
        }
        return true;
    }

    public final boolean validate() {
        return validate(false);
    }

    public final boolean validate(boolean validateKeyMatching) {
        Log.d(TAG, "Validating VexFwkMetadataKey...");
        boolean zValidateKeyUniqueness = validateKeyUniqueness();
        if (!zValidateKeyUniqueness) {
            Log.e(TAG, "VexFwkMetadataKey has duplicate keys.");
        }
        boolean zValidateTagMatched = validateKeyMatching ? validateTagMatched() : true;
        if (!zValidateTagMatched) {
            Log.e(TAG, "VexFwkMetadataKey has mismatched tags.");
        }
        return zValidateTagMatched & zValidateKeyUniqueness;
    }
}
