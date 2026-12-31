#!/bin/bash
# Gera o APK e o AAB do Meta do Dia sem Gradle (Ubuntu/Debian).
# Pacotes: openjdk-17-jdk-headless aapt2 apksigner zipalign dalvik-exchange zip unzip
# Ferramentas (não vêm no repositório): tools/android-34.jar (android.jar da API 34) e tools/bundletool.jar
#
# Uso:
#   KS=minha-chave.jks KP='senha' AL=alias VC=16 VN=2.5 bash build.sh
#   VARIANTE=basico ...  -> usa variantes/basico/AndroidManifest.xml e ../app/meta-do-dia-basico.html
#   VARIANTE=demo   ...  -> usa variantes/demo/AndroidManifest.xml   e ../app/meta-do-dia-demo.html
set -e
cd "$(dirname "$0")"
: "${KS:?Informe a chave: KS=arquivo.jks}"; : "${KP:?Informe a senha: KP=...}"; : "${AL:?Informe o alias: AL=...}"
AJ=${AJ:-tools/android-34.jar}; BT=${BT:-tools/bundletool.jar}
VC=${VC:-22}; VN=${VN:-2.9.2}; OUT=${OUT:-build}; V=${VARIANTE:-completo}
case $V in
  completo) MAN=AndroidManifest.xml; HTML=../app/meta-do-dia.html;;
  basico)   MAN=variantes/basico/AndroidManifest.xml; HTML=../app/meta-do-dia-basico.html;;
  demo)     MAN=variantes/demo/AndroidManifest.xml; HTML=../app/meta-do-dia-demo.html;;
esac
rm -rf $OUT; mkdir -p $OUT/classes $OUT/mod $OUT/assets
cp $HTML $OUT/assets/index.html; cp assets-extra/* $OUT/assets/  # fonte do widget
aapt2 compile --dir res -o $OUT/res.zip
LINK="-I $AJ --manifest $MAN -R $OUT/res.zip -A $OUT/assets --min-sdk-version 24 --target-sdk-version 36 --version-code $VC --version-name $VN --auto-add-overlay"
aapt2 link -o $OUT/base.apk $LINK
aapt2 link --proto-format -o $OUT/base-proto.apk $LINK
javac -encoding UTF-8 --release 8 -Xlint:-options -cp $AJ -d $OUT/classes $(find src -name '*.java')
dalvik-exchange --dex --output=$OUT/classes.dex $OUT/classes
cp $OUT/base.apk $OUT/unsigned.apk
(cd $OUT && zip -q -j unsigned.apk classes.dex)
zipalign -f -p 4 $OUT/unsigned.apk $OUT/aligned.apk
# Troca de chave: com KS0/KP0 (chave antiga) e LIN (lineage), instala por cima de quem tem a chave antiga (Android 9+)
if [ -n "$KS0" ]; then
  apksigner sign --ks "$KS0" --ks-pass pass:"$KP0" --key-pass pass:"$KP0" --next-signer --ks "$KS" --ks-pass pass:"$KP" --key-pass pass:"$KP" --lineage "$LIN" --out $OUT/Meta-do-Dia-$V.apk $OUT/aligned.apk
else
  apksigner sign --ks "$KS" --ks-pass pass:"$KP" --key-pass pass:"$KP" --out $OUT/Meta-do-Dia-$V.apk $OUT/aligned.apk
fi
(cd $OUT/mod && unzip -q ../base-proto.apk && mkdir manifest dex && mv AndroidManifest.xml manifest/ && cp ../classes.dex dex/ && zip -q -r ../base.zip .)
java -jar $BT build-bundle --modules=$OUT/base.zip --output=$OUT/Meta-do-Dia-$V.aab
jarsigner -keystore "$KS" -storepass "$KP" -keypass "$KP" -sigalg SHA256withRSA -digestalg SHA-256 $OUT/Meta-do-Dia-$V.aab "$AL" >/dev/null
echo "Pronto: $OUT/Meta-do-Dia-$V.apk e .aab"
