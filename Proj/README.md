# Muzeu – Administrarea colecțiilor și a expozițiilor

**Ierarhie:** Museum → Exhibition → Room → Artwork  
Aplicație web pentru administrarea colecțiilor și a expozițiilor dintr-un muzeu.

## Blocuri de detalii per operă de artă (Artwork)
- **Descriere:** scurt istoric sau detalii despre tehnică (text)
- **Fotografie:** imaginea operei de artă (URL)
- **Valoare asigurată:** suma estimată în EUR/RON (int)
- **Anul creației:** anul realizării operei (int)

## Funcționalități principale
- **Add:** adăugarea de expoziții, săli, opere de artă și detalii în structura arborescentă.
- **View:** vizualizarea ierarhică a întregii expoziții (pe săli și opere) în interfața web.
- **Summary:** afișarea unui rezumat cu totalurile expoziției (câte opere sunt în total, câți bani valorează toate adunate și câte opere se află în fiecare sală).
