package com.samsung.android.app.sdk.deepsky.barcode.parser;

import com.samsung.android.app.sdk.deepsky.barcode.parser.adapter.BarcodeParsedResult;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC6405j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m14255d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m14256d2 = {"Lcom/samsung/android/app/sdk/deepsky/barcode/parser/BarcodeParserImpl;", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/BarcodeParser;", "legacyParserAdapter", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/LegacyParserAdapter;", "<init>", "(Lcom/samsung/android/app/sdk/deepsky/barcode/parser/LegacyParserAdapter;)V", "getParsedBarcodeResult", "Lcom/samsung/android/app/sdk/deepsky/barcode/parser/adapter/BarcodeParsedResult;", "rawData", "", "deepsky-sdk-barcode-9.5.3_release"}, m14257k = 1, m14258mv = {2, 1, 0}, m14260xi = 48)
public final class BarcodeParserImpl implements BarcodeParser {
    private final LegacyParserAdapter legacyParserAdapter;

    public BarcodeParserImpl(LegacyParserAdapter legacyParserAdapter) {
        AbstractC6405j.m14278f(legacyParserAdapter, "legacyParserAdapter");
        this.legacyParserAdapter = legacyParserAdapter;
    }

    @Override // com.samsung.android.app.sdk.deepsky.barcode.parser.BarcodeParser
    public BarcodeParsedResult getParsedBarcodeResult(String rawData) {
        AbstractC6405j.m14278f(rawData, "rawData");
        return this.legacyParserAdapter.getParsedBarcodeResult(rawData);
    }
}
