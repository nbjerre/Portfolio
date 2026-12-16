# Portfolio

Hej! Her viser jeg et udvalg af de projekter, jeg har bygget i min fritid.
Jeg arbejder med **AI-værktøjer (Claude Code)** som udviklingspartner: jeg finder på idéen,
styrer arbejdet, tester på rigtige enheder og retter til, indtil det virker i praksis.

> AI-agenten og elpris-uret har deres egne offentlige repoer. Resten er private projekter, som jeg gerne viser frem ved en samtale.

---

## 🤖 AI Survival Agent (machine learning)
En AI-agent, der selv lærer at overleve i 30 minutter i et spil, jeg har lavet i Godot.
Agenten styres af et neuralt netværk og lærer ved forsøg og fejl (reinforcement learning / Deep Q-Learning).
Spillet og AI'en taler sammen i realtid over en netværksforbindelse.

- **Teknik:** Python, PyTorch, Godot (C#/.NET 8), TCP-sockets, Matplotlib
- **Det jeg designede:** belønningssystemet (overlev længe, undgå skade, hold afstand, undgå hjørner),
  prioriteret genafspilning af erfaringer og en udforskning, der langsomt aftager
- **Resultat:** overlevelsestiden stiger støt under træningen, til agenten når målet på 30 minutter
- 📂 Repo og grafer: [nbjerre/AI-Survival-Agent](https://github.com/nbjerre/AI-Survival-Agent)

<img src="https://github.com/user-attachments/assets/69384406-db86-4869-bc29-9a48f215ecd5" width="560" alt="Den trænede agent overlever i spillet">

## ⚡ Elpris på uret (Wear OS)
En lille boks på urskiven på mit OnePlus Watch 2, der viser hvad strømmen koster **lige nu**,
med alt inkluderet (spotpris, nettarif, afgifter og moms). Buen skifter fra grøn til rød efter prisen.

- **Teknik:** Kotlin, Wear OS-komplikation med tidsplan, WorkManager, åbne data fra Energi Data Service
- **Udfordringer jeg løste:** uret sendte data via telefonen i stedet for WiFi, tjenesten afviste for mange
  kald (venter nu pænt), og baggrundshentningen blev afbrudt
- **Strømvenligt:** henter kun priser 4 gange i døgnet, prisen skifter selv hver time
- 📂 Repo: [nbjerre/elpris-ur](https://github.com/nbjerre/elpris-ur)

<p>
  <img src="billeder/elpris-urskive.png" width="260" alt="Urskive med elprisen nu i midten">
  <img src="billeder/elpris-liste.png" width="260" alt="Liste med elpriser for de næste timer">
</p>

## 🎁 Gift Grab (browserspil)
Et pakkespil til julebordet med terninger, swipe og en hemmelig timer, og en kampagne mod Julemanden.
6 kapitler og 18 baner. Balanceret efter playtest og pakket til udgivelse.

- **Teknik:** HTML, CSS og JavaScript, virker på mobil
- **Proces:** idé → prototype → playtest → balancering → udgivelse (version 1.1)

<img src="billeder/gift-grab.png" width="560" alt="Skærmbilleder fra Gift Grab: butik, spillebord, kampagnekort og sejrsskærm">

## 🎬 Automatisk indholdskæde til sociale medier
Et system, der henter klip fra Twitch, vælger de bedste ud fra hvor mange forskellige seere
der jubler i chatten, laver dem om til lodret format og poster dem på TikTok, YouTube Shorts og Instagram.
En lokal AI (kører på min egen maskine) svarer på kommentarer og laver rapporter.

- **Teknik:** Python, FFmpeg, platformenes API'er, Ollama (lokal AI), planlagte opgaver

## ✈️ Modelfly-dogfighter (3D-spil, i gang)
Et 3D-spil, hvor små modelfly kæmper indendørs i et børneværelse.
Roguelite med extraction: flyv ud, saml dele op og kom hjem i live.

- **Teknik:** Godot 4, GDScript, Blender (low-poly modeller), AI-assisteret udvikling via MCP
- **Proces:** spildesign-dokument → prototype → playtest, styret efter min egen procesbog fra idé til Google Play

<img src="billeder/modelfly.png" width="560" alt="Modelfly fra spillet">

## 🥔 Kartoffelkontrol (eget AI-kontrolcenter, bruges dagligt)
Mit eget AI-kontrolcenter: et hold af navngivne AI-hjælpere (Claude Code-agenter og skills),
der bygger, tester og dokumenterer mine projekter. Én hjælper tester alt i en rigtig browser,
før det godkendes, og en anden giver mig et morgenoverblik over alle projekter.

- **Webapp til telefon og PC:** chat med hjælperne, kanban-tavle, projektoverblik og morgenstatus
- **Fjernstyring:** tænd PC'en hjemmefra (Wake-on-LAN) og sluk den igen via en Raspberry Pi
- **Teknik:** Python-server, HTML/JavaScript (PWA), Raspberry Pi/Linux, Tailscale, Claude Code, Git, cron og Windows-opgaver

## 🏠 Smart hjem som gave
Et komplet smart hjem bygget som gave: Home Assistant i Docker på en lydløs, strømbesparende
mini-PC (Dell Wyse 5070) og en væg-tablet i kiosk-tilstand med eget dashboard.

- **Dashboard:** klikbar plantegning til lys og varme, elpriser med billigste tid til at lade elbilen, kameraer og vejr
- **Smart detalje:** tablettens batteri holdes automatisk mellem 20 og 80 %, så det holder længere
- **Overlevering:** sat op til en anden person, med vejledning
- **Teknik:** Home Assistant, Docker Compose, Portainer, Debian, YAML, Mushroom-kort, ApexCharts, Nord Pool-elpriser

---

## Kompetencer
AI-assisteret udvikling (Claude Code) · Machine learning (PyTorch, reinforcement learning) · Automatisering · Python · C#/.NET · Godot · Kotlin/Android · HTML/JavaScript ·
Raspberry Pi og Linux · Docker · Home Assistant · Test på rigtige enheder · Projektstyring fra idé til udgivelse
