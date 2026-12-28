package com.samsung.android.sdk.scs.p071ai.language;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class SpacRequestEnvelope implements Closeable {
    private final Bundle bundle;
    private boolean closed;
    private final List<ParcelFileDescriptor> duplicates;

    private SpacRequestEnvelope(Bundle bundle, List<ParcelFileDescriptor> list) {
        this.bundle = bundle;
        this.duplicates = list;
    }

    private static void closeAll(List<ParcelFileDescriptor> list) {
        Iterator<ParcelFileDescriptor> it = list.iterator();
        while (it.hasNext()) {
            try {
                it.next().close();
            } catch (IOException unused) {
            }
        }
    }

    public static SpacRequestEnvelope create(String str, String str2, Map<String, ParcelFileDescriptor> map) {
        SpacContract.validateTaskName(str);
        SpacContract.validateRequestJson(str2);
        Map linkedHashMap = map == null ? Collections.EMPTY_MAP : new LinkedHashMap(map);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        try {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (!SpacContract.isValidAttachmentId((String) entry.getKey()) || entry.getValue() == null) {
                    throw new IllegalArgumentException("Attachment entry is invalid");
                }
                long statSize = ((ParcelFileDescriptor) entry.getValue()).getStatSize();
                ParcelFileDescriptor parcelFileDescriptorDup = ParcelFileDescriptor.dup(((ParcelFileDescriptor) entry.getValue()).getFileDescriptor());
                arrayList2.add(parcelFileDescriptorDup);
                Bundle bundle = new Bundle();
                bundle.putString("spac.attachment_id", (String) entry.getKey());
                bundle.putParcelable("spac.attachment_pfd", parcelFileDescriptorDup);
                bundle.putLong("spac.attachment_length", statSize);
                arrayList.add(bundle);
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("spac.schema_version", 1);
            bundle2.putString("spac.task_name", str);
            bundle2.putString("spac.request_json", str2);
            if (!arrayList.isEmpty()) {
                bundle2.putParcelableArrayList("spac.attachments", arrayList);
            }
            return new SpacRequestEnvelope(bundle2, arrayList2);
        } catch (IOException | RuntimeException e2) {
            closeAll(arrayList2);
            if (e2 instanceof IllegalArgumentException) {
                throw ((IllegalArgumentException) e2);
            }
            throw new IllegalArgumentException("Unable to duplicate attachment", e2);
        }
    }

    public Bundle bundle() {
        return this.bundle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        closeAll(this.duplicates);
        this.duplicates.clear();
    }
}
