# Portfolio

Hej! Her viser jeg et udvalg af de projekter, jeg har bygget i min fritid.
Jeg bruger AI-værktøjer som Claude Code og Codex som udviklingspartnere. Jeg finder på idéerne,
styrer arbejdet og tester løsningerne på de enheder, de skal bruges på.

AI Survival Agent og Elpris på uret har egne offentlige repoer. Flere af de øvrige projekter
kan jeg vise frem ved en samtale.

## Indhold

1. [Kartoffelappen](#kartoffelappen)
2. [AI Survival Agent](#ai-survival-agent)
3. [Elpris på uret](#elpris-paa-uret)
4. [Budget Dashboard](#budget-dashboard)
5. [Madplan](#madplan)
6. [Smart hjem som gave](#smart-hjem)
7. [Gift Grab](#gift-grab)
8. [Space Viking Attack](#space-viking-attack)
9. [Magiens Eventyrbog](#magiens-eventyrbog)
10. [Modelfly-spillet](#modelfly-spillet)
11. [GTA Clipper og Social-kartoffel](#gta-clipper)
12. [8 Facts](#8-facts)

---

<a name="kartoffelappen"></a>

## 🥔 Kartoffelappen – mit AI-kontrolcenter

Jeg har bygget en webapp til PC og telefon, hvor jeg samler projekter, samtaler og opgaver.
Her styrer jeg AI-assisteret udvikling med Claude Code eller Codex. Jeg vælger projekt og den
hjælper, jeg vil tale med, og følger arbejdet i chatten. Kontoret viser holdet og den fælles viden.

### Agenter og skills

- **Agenter** har hver deres rolle og instruktioner. Lup-Lis gennemgår større ændringer og tester
  dem, Godot-Gunnar hjælper med spil i Godot, og Blender-Bo arbejder med 3D-modeller.
  Selvstændige agenter kan starte med deres egen kontekst til en afgrænset opgave.
- **Skills** er genbrugelige opskrifter i Markdown. De beskriver, hvordan en opgave løses,
  eksempelvis fejlfinding, planlægning eller tekstarbejde. En agent kan bruge flere skills,
  og de samme opskrifter kan bruges på tværs af projekter.

### Fælles viden med Obsidian

Under Kontoret kan jeg søge i og redigere noter, se forbindelser mellem dem og finde tidligere
versioner i Git. Noterne ligger som almindelige Markdown-filer i `knowledge/` og kan også
åbnes i Obsidian. Appen opdager ændringer udefra og bevarer min ugemte tekst ved konflikt.

### Værktøjer via MCP

MCP (Model Context Protocol) forbinder AI-hjælperne med værktøjer. Eksempelvis kan
Godot-Gunnar arbejde i Godot, og Blender-Bo kan bygge og eksportere 3D-modeller via BlenderMCP,
når de relevante forbindelser er sat op.

- **Arbejdsgang:** projektvalg, Kanban, chat og Git-gemning pr. projekt
- **Teknik:** Python, Node.js, HTML, CSS, JavaScript, Git, Markdown og Tailscale

<a name="ai-survival-agent"></a>

## 🤖 AI Survival Agent (machine learning)
En AI-agent, der selv lærer at overleve i 30 minutter i et spil, jeg har lavet i Godot.
Agenten styres af et neuralt netværk og lærer ved forsøg og fejl med Deep Q-Learning.
Spillet og agenten udveksler data i realtid over et netværk.

- **Teknik:** Python, PyTorch, Godot (C#/.NET 8), TCP-sockets, Matplotlib
- **Det jeg designede:** belønninger for at overleve og undgå skade, genbrug af vigtige erfaringer og gradvist mindre udforskning
- **Resultat:** agenten nåede målet på 30 minutter under træningen
- 📂 Repo og grafer: [nbjerre/AI-Survival-Agent](https://github.com/nbjerre/AI-Survival-Agent)

<img src="https://github.com/user-attachments/assets/69384406-db86-4869-bc29-9a48f215ecd5" width="560" alt="Den trænede agent overlever i spillet">

<a name="elpris-paa-uret"></a>

## ⚡ Elpris på uret (Wear OS)
En boks på urskiven på mit OnePlus Watch 2 viser strømprisen lige nu med nettarif, afgifter og moms.
Farven skifter efter prisen, og de kommende timer kan ses på en liste.

- **Teknik:** Kotlin, Wear OS, WorkManager og data fra Energi Data Service
- **Udfordringer:** WiFi-forbindelse, begrænsning af kald til pristjenesten og hentning i baggrunden
- **Strømvenligt:** priser hentes fire gange i døgnet og skifter automatisk hver time
- 📂 Repo: [nbjerre/elpris-ur](https://github.com/nbjerre/elpris-ur)

<p>
  <img src="billeder/elpris-urskive.png" width="260" alt="Urskive med elprisen nu i midten">
  <img src="billeder/elpris-liste.png" width="260" alt="Liste med elpriser for de næste timer">
</p>

<a name="budget-dashboard"></a>

## 📊 Budget Dashboard
Et lokalt budgetoverblik til PC og telefon på hjemmenetværket. Det samler planlagte udgifter,
bankposter samt strøm- og soldata og gør det muligt at sammenligne planen med de faktiske betalinger.

- **Teknik:** Node.js, HTML, CSS og JavaScript
- **Privatliv:** personlige bankfiler og budgetoplysninger holdes uden for Git-repoet

<a name="madplan"></a>

## 🥕 Madplan
En lokal webapp, der laver ugens aftensmad og indkøbsliste ud fra opskrifter og tilbud fra Lidl,
Netto og REMA 1000. Man kan vælge butikker og antal personer, bytte retter og krydse varer af.

- **Teknik:** Node.js, HTML, CSS og JavaScript
- **Udfordring:** at matche tilbud med råvarer og tage højde for tilbuddenes datoer og vilkår

<a name="smart-hjem"></a>

## 🏠 Smart hjem som gave
Et smart hjem sat op som gave med Home Assistant i Docker på en strømbesparende mini-PC og en
vægtablet med eget dashboard.

- **Dashboard:** klikbar plantegning til lys og varme, elpriser, kameraer og vejr
- **Smart detalje:** tablet-opladning styres for at skåne batteriet
- **Teknik:** Home Assistant, Docker Compose, Portainer, Debian, YAML og Mushroom-kort

<a name="gift-grab"></a>

## 🎁 Gift Grab (browserspil)
Et mobilvenligt pakkespil med terninger, swipe, en hemmelig timer og en kampagne mod Julemanden.
Det har 6 kapitler og 18 fester og er pakket til udgivelse.

- **Teknik:** HTML, CSS og JavaScript
- **Proces:** idé, prototype, playtest og justering af spillets sværhedsgrad

<img src="billeder/gift-grab.png" width="560" alt="Skærmbilleder fra Gift Grab: butik, spillebord, kampagnekort og sejrsskærm">

<a name="space-viking-attack"></a>

## ⚔️ Space Viking Attack
Et browserspil med tre vikinger, seks planeter med hver sin boss, opgraderinger, butik og gemte fremskridt.
Spillet har også et Android-projekt med materialer til en mulig udgivelse på Google Play.

- **Teknik:** HTML, CSS, JavaScript og Android
- **Proces:** illustrationer, menuer og spiltest i browseren. Test på en rigtig telefon og udgivelse er næste skridt.

<a name="magiens-eventyrbog"></a>

## 📖 Magiens Eventyrbog
En interaktiv eventyrbog til tablet, hvor barnet vælger udstyr for at hjælpe en ridder gennem en
magisk historie. Historien reagerer på valgene og kan læses højt med en dansk browserstemme.

- **Teknik:** HTML, CSS, JavaScript og en webapp, der kan bruges offline efter installation via HTTPS

<a name="modelfly-spillet"></a>

## ✈️ Modelfly-spillet (3D, under udvikling)
Et 3D-spil med små modelfly i et hus. Første udgave har flyvning, fjendefly, bølger, dele og
opgraderinger. Man kan flyve tilbage til hangaren for at gemme de dele, man har samlet.

- **Teknik:** Godot 4, GDScript og Blender
- **Proces:** jeg bygger og finjusterer flyvningen og husets indretning, mens spillet udvikles fase for fase

<a name="gta-clipper"></a>

## 🎬 GTA Clipper og Social-kartoffel
Et system, der finder GTA-klip fra Twitch, bruger chataktivitet til at vælge interessante øjeblikke
og laver dem om til lodrette videoer. Det understøtter opslag på TikTok, YouTube Shorts og Instagram.
En lokal AI hjælper med kommentarer og rapporter.

- **Teknik:** Python, FFmpeg, platformenes API'er, Ollama og planlagte opgaver
- **Arbejdsgang:** klip uden bekræftet tilladelse sendes til gennemgang

<a name="8-facts"></a>

## 🌍 8 Facts – dokumentarvideoer
Et lokalt program, der laver dokumentarvideoer om lande ud fra et manuskript med otte historier.
Det finder billeder med brugbare licenser, laver speak og undertekster og bygger lange videoer og Shorts.

- **Teknik:** Python, FFmpeg, tale- og undertekstmodeller samt billedkilder med licensoplysninger
- **Arbejdsgang:** en kontrolside lader mig gennemgå billeder og genbruge færdige dele ved rettelser

---

## Kompetencer
AI-assisteret udvikling · Machine learning (PyTorch, reinforcement learning) · Automatisering ·
Python · C#/.NET · Godot · Blender · Kotlin/Android · HTML/CSS/JavaScript · Node.js ·
Raspberry Pi og Linux · Docker · Home Assistant · Test på rigtige enheder · Projektstyring fra idé til udgivelse
