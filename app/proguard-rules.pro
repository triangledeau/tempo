# Le pont JavaScript doit garder ses méthodes annotées.
-keepclassmembers class fr.triangledeau.tempo.NativeBridge {
    @android.webkit.JavascriptInterface <methods>;
}
