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

## 🥔 Kartoffelkontrol (eget AI-kontrolcenter)
En webapp på en Raspberry Pi, hvor jeg styrer mine AI-assistenter fra telefonen.
Den har en opgavetavle (kanban), en knap der tænder PC'en hjemmefra (Wake-on-LAN),
og et automatisk morgenoverblik over alle projekter.

- **Teknik:** Python-server, HTML/JavaScript, Raspberry Pi/Linux, Tailscale, cron og Windows-opgaver

## 🏠 Smart hjem som gave
Home Assistant på en lille server (Dell Wyse 5070) med et dashboard i kiosk-tilstand på en tablet,
sat op til en anden person, med vejledning til overlevering.

- **Teknik:** Home Assistant, Docker Compose, Portainer, Nord Pool-elpriser

---

## Kompetencer
AI-assisteret udvikling (Claude Code) · Machine learning (PyTorch, reinforcement learning) · Automatisering · Python · C#/.NET · Godot · Kotlin/Android · HTML/JavaScript ·
Raspberry Pi og Linux · Docker · Home Assistant · Test på rigtige enheder · Projektstyring fra idé til udgivelse
