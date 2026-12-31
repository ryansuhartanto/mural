# Keep kotlinx.serialization generated serializers for polymorphic Navigation 3 keys
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class * {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class nexus.kekkon.app.**$$serializer { *; }
-keepclassmembers class nexus.kekkon.app.** {
    *** Companion;
}
