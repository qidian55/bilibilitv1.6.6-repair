package bl;

import android.net.Uri;
import android.support.annotation.NonNull;
import java.util.Map;

/* JADX INFO: compiled from: BL */
/* JADX INFO: loaded from: classes.dex */
public class qd2 implements qf {
    @Override // bl.qf
    public String a(@NonNull Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        for (String str : map.keySet()) {
            sb.append(str);
            sb.append("=");
            sb.append(Uri.encode(map.get(str)));
            sb.append("&");
        }
        return sb.toString();
    }
}