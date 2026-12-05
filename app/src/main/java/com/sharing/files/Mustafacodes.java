package com.sharing.files;

import android.util.Base64;
import java.nio.charset.StandardCharsets;

/** Local QR payload codec. Both sender and receiver use the same reversible encoding. */
public final class Mustafacodes {
    public String StringToCodes(String value) {
        return Base64.encodeToString(value.getBytes(StandardCharsets.UTF_8), Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING);
    }
    public String CodeToString(String value) {
        return new String(Base64.decode(value, Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING), StandardCharsets.UTF_8);
    }
}
