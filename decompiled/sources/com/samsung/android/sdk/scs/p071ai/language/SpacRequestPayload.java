package com.samsung.android.sdk.scs.p071ai.language;

import android.os.ParcelFileDescriptor;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class SpacRequestPayload implements Closeable {
    private final Map<String, ParcelFileDescriptor> attachments;
    private final List<ParcelFileDescriptor> ownedDescriptors;
    private final String requestJson;

    public SpacRequestPayload(String str, Map<String, ParcelFileDescriptor> map) {
        this(str, map, Collections.EMPTY_LIST);
    }

    public Map<String, ParcelFileDescriptor> attachments() {
        return this.attachments;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Iterator<ParcelFileDescriptor> it = this.ownedDescriptors.iterator();
        while (it.hasNext()) {
            try {
                it.next().close();
            } catch (IOException unused) {
            }
        }
        this.ownedDescriptors.clear();
    }

    public String requestJson() {
        return this.requestJson;
    }

    public SpacRequestPayload(String str, Map<String, ParcelFileDescriptor> map, List<ParcelFileDescriptor> list) {
        this.requestJson = str;
        this.attachments = Collections.unmodifiableMap(new LinkedHashMap(map));
        this.ownedDescriptors = new ArrayList(list);
    }
}
