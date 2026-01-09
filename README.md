# MultiBossRelicMod

```
cd F:\Code\Java\MultiBossRelicMod
Get-ChildItem -Recurse -Filter *.java |
ForEach-Object { $_.FullName } |
Out-File -Encoding ASCII sources.txt
Remove-Item out -Recurse -Force
mkdir out
& javac -encoding UTF-8 -cp "lib/*" -d out "@sources.txt"
cd out
jar cf MultiBossRelicMod.jar *
jar uf MultiBossRelicMod.jar -C ..\resources ModTheSpire.json
jar tf MultiBossRelicMod.jar
Remove-Item "F:\SteamLibrary\steamapps\common\SlayTheSpire\mods\MultiBossRelicMod.jar"
Move-Item .\MultiBossRelicMod.jar "F:\SteamLibrary\steamapps\common\SlayTheSpire\mods"
```
