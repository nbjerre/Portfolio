# Nicolai Jensen · Softwareudvikler med fokus på AI

Jeg er uddannet datamatiker med baggrund i C# og .NET. Jeg bruger Claude Code og Codex i mine fritidsprojekter og bygger selv værktøjer til AI-assisteret udvikling. Lige nu undersøger jeg, hvornår det kan betale sig at lade flere agenter samarbejde om en opgave.

## Indhold

1. [Kartoffelappen](#kartoffelappen)
2. [AI Survival Agent](#ai-survival-agent)
3. [SAP Business One – fra Windows til web](#fra-windows-til-web-i-sap-business-one)
4. [Elpris på uret](#elpris-paa-uret)
5. [Budget Dashboard](#budget-dashboard)
6. [Madplan](#madplan)
7. [Smart hjem som gave](#smart-hjem)
8. [Gift Grab](#gift-grab)
9. [Space Viking Attack](#space-viking-attack)
10. [Magiens Eventyrbog](#magiens-eventyrbog)
11. [Modelfly-spillet](#modelfly-spillet)
12. [Videoprojekter – GTA Clipper og 8 Facts](#videoprojekter)

## Kartoffelappen

*Python · Node.js · JavaScript · Git · MCP*

Jeg har bygget en webapp, hvor jeg kan styre udviklingsopgaver fra både computer og telefon. Den samler projekter, samtaler og en opgavetavle ét sted.

Jeg bruger **skills** til at genbruge arbejdsgange som fejlfinding og **scripts** til faste trin som testkørsler. Ved kodereview kan en separat **agent** vurdere ændringen ud fra kravene uden at kende den første agents begrundelser.

Projektnoterne ligger som Markdown-filer i Git og kan også åbnes i Obsidian. Hvis en fil ændres udefra, bevarer appen mine ugemte rettelser. I mine spilprojekter eksperimenterer jeg med at give agenter adgang til Godot og Blender via **Model Context Protocol (MCP)**.

**Næste forsøg** er at sammenligne en agents egen kodegennemgang med et separat review. Jeg vil måle, hvor mange reelle fejl hver metode fanger, og hvor mange tokens der går til at løse samme opgave.

## AI Survival Agent

*Valgfagsprojekt · Python · PyTorch · Godot · C# · TCP*

I et valgfag trænede jeg et neuralt netværk med Deep Q-Learning til at overleve i et spil, jeg byggede i Godot. Spillet sendte position, helbred og tid til Python over TCP og fik en bevægelse tilbage.

Jeg belønnede overlevelsestid og gav straf for at tage skade. For at få agenten væk fra hjørnerne gav jeg også en mindre straf for at være tæt på en væg. Det rejste et spørgsmål, jeg gerne vil undersøge nærmere. Klarer agenten sig faktisk bedre med den regel?

Agenten nåede målet på **30 minutter under træningen**. Næste skridt er at sammenligne modeller trænet med og uden reglen over 100 nye runder hver.

[Se projekt og træningsgrafer](https://github.com/nbjerre/AI-Survival-Agent) · [TCP i C#](https://github.com/nbjerre/AI-Survival-Agent/blob/4e553e4a9a6e52080924a8e41a6a0af926b567bc/Godot%20-%20Project%20Ares%20AI/Scenes/SocketServer.cs#L192-L212) · [Modellens input](https://github.com/nbjerre/AI-Survival-Agent/blob/4e553e4a9a6e52080924a8e41a6a0af926b567bc/Godot%20-%20Project%20Ares%20AI/usemodel.py#L65-L96) · [Valg af handling og træning](https://github.com/nbjerre/AI-Survival-Agent/blob/4e553e4a9a6e52080924a8e41a6a0af926b567bc/Godot%20-%20Project%20Ares%20AI/usemodel.py#L107-L188) · [Belønningsfunktion](https://github.com/nbjerre/AI-Survival-Agent/blob/4e553e4a9a6e52080924a8e41a6a0af926b567bc/Godot%20-%20Project%20Ares%20AI/usemodel.py#L202-L280)

<img src="https://github.com/user-attachments/assets/69384406-db86-4869-bc29-9a48f215ecd5" width="560" alt="Den trænede agent i Godot-spillet">

## Fra Windows til web i SAP Business One

*Afgangsprojekt · C# · ASP.NET Core Web API · SAPUI5 · SAP Service Layer*

Jeg arbejdede med at flytte oprettelse, planlægning og udskrift af produktionsordrer fra en VB.NET-udvidelse i Windows til SAPs webklient.

Jeg samlede integrationen bag et C#-API, så SAPUI5-brugerfladen kunne bruge samme indgang til ordredata fra Service Layer, planlægning via et separat DI API-program og udskrift af flere rapporter som én PDF.

<a name="elpris-paa-uret"></a>

## Elpris på uret

*Kotlin · Wear OS · WorkManager · Energi Data Service*

På mit OnePlus Watch 2 kan jeg se elprisen inklusive nettarif, afgifter og moms. Appen henter priser hver sjette time og gemmer dem lokalt. En tidslinje lader urskiven skifte pris hver time, selv når uret er offline.

Under test på uret stødte jeg på HTTP 429. Appen begrænser derfor antallet af forsøg og bruger serverens `Retry-After` til at beregne ventetiden.

[Se projektet](https://github.com/nbjerre/elpris-ur) · [Baggrundsjob](https://github.com/nbjerre/elpris-ur/blob/5fc67f8ab2bfb774d4438e76832625d4230ca799/app/src/main/java/dk/kartoffel/elpris/PrisArbejder.kt#L13-L32) · [Netværk og fejlhåndtering](https://github.com/nbjerre/elpris-ur/blob/5fc67f8ab2bfb774d4438e76832625d4230ca799/app/src/main/java/dk/kartoffel/elpris/Priser.kt#L48-L108) · [Urskivens tidslinje](https://github.com/nbjerre/elpris-ur/blob/5fc67f8ab2bfb774d4438e76832625d4230ca799/app/src/main/java/dk/kartoffel/elpris/ElprisKomplikation.kt#L30-L43)

<p>
  <img src="billeder/elpris-urskive.png" width="260" alt="Urskive med den aktuelle elpris">
  <img src="billeder/elpris-liste.png" width="260" alt="Liste med elpriser for de kommende timer">
</p>

## Budget Dashboard

*Node.js · JavaScript*

Et lokalt dashboard, hvor jeg sammenholder budgettet med bankposter, elforbrug og solproduktion. Private data ligger uden for Git.

## Madplan

*Node.js · JavaScript*

En webapp, der laver madplan og indkøbsliste ud fra opskrifter og tilbud fra Lidl, Netto og REMA 1000. Udfordringen er at matche råvarer med tilbud og samtidig tage højde for datoer og købsvilkår.

<a name="smart-hjem"></a>

## Smart hjem som gave

*Home Assistant · Debian · Docker Compose · YAML*

Jeg satte et smart hjem op med en vægtablet, hvor man kan styre lys og varme direkte på en plantegning. En automatisering styrer opladningen for at skåne batteriet.

## Gift Grab

*HTML · CSS · JavaScript*

Et mobilvenligt pakkespil med terninger, en hemmelig timer og en kampagne mod julemanden. Jeg brugte spiltest til at justere sværhedsgraden gennem kampagnens 18 fester.

<img src="billeder/gift-grab.png" width="560" alt="Butik, spillebord, kampagnekort og sejrsskærm i Gift Grab">

## Space Viking Attack

*JavaScript · Android*

Et browserspil med seks planeter, opgraderinger og gemte fremskridt. Jeg har testet spillet i browseren og gjort et Android-projekt klar til test på en fysisk telefon.

## Magiens Eventyrbog

*HTML · CSS · JavaScript*

En interaktiv eventyrbog til tablet, hvor barnet vælger udstyr til en ridder og påvirker historiens forløb. Appen understøtter dansk oplæsning og kan bruges offline efter installation.

## Modelfly-spillet

*Godot 4 · GDScript · Blender · Under udvikling*

Et 3D-spil med små modelfly i et hus. Jeg arbejder på at gøre flyene lette at styre mellem møblerne, samtidig med at spilleren skal undvige fjender og samle dele til opgraderinger.

<a name="videoprojekter"></a>

<details>
<summary>Videobehandling med Python og FFmpeg</summary>

- <a name="gta-clipper"></a>**GTA Clipper og Social-kartoffel** bruger chataktivitet til at udvælge øjeblikke fra Twitch og beskærer klip til lodret video. Klip uden bekræftet tilladelse sendes til manuel gennemgang.
- <a name="8-facts"></a>**8 Facts** samler billeder, speak og undertekster til dokumentarvideoer. Jeg kan kontrollere billedvalg og licensoplysninger og genbruge færdige dele, når jeg retter manuskriptet.

</details>
