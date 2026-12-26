# ModUiFixes (Forge)

Mod UI Fixes is a small mod for Forge 1.20.1 modpacks. It was made for **Craft to Exile 2**, but works in any 1.20.1 pack that has the mods it patches.

Several mods draw text from fixed English strings instead of translation keys, so a resource pack cannot translate it. This mod switches those spots to translation keys. It adds no blocks, items or recipes.

### Features

Every line below was fixed English text that a resource pack could not change. It now uses translation keys, shown as `moduifixes.…`. Korean is included for all of them.

#### Combat and RPG

**Mine and Slash**
* **Gear and skill tooltips:** requirement lines ("Tag Requirements", "Not For:"), the stat formula line, and the salvage hammer hint ("Click on items to salvage them.").
* **Combat and skill messages:** "Weapon requirements not met", "You did not learn this spell".
* **Atlas map:** "Pinnacle Unlocked", "+1 Pinnacle Progress", "Must be an Uber Map", "Must be at least …", and the "You may now craft a Pinnacle Upgrade" message.
* **Auto salvage:** the full `/mine_and_slash auto_salvage help` text, ENABLED/DISABLED states and the runed socket message.
* **Crafting stations:** "This Station is currently claimed by another player", and the messages about stopping auto crafting before locking or unlocking a recipe.
* **Other:** the wiki screen's "Search Tooltips", currency tooltips ("Usable Coin"), the mercenary reset message, login warnings about conflicting mods, and command results.

**CTE2 Modpack Armors**
* Descriptions of 8 weapons: Blood Glass Sword, Desolating Light Staff, Lightning Edge Staff, Sinful Lights Staff, Soulcursed Skewer Dagger, Twin Agony Dagger, Unsealing Fate Sword and Venom Tears Dagger.

**MnS Extras**
* Profession shop messages: "Insufficient funds!" and "No items available".
* Shop item names follow the item's own translation. This applies only when the shop uses the item's original name; names set by a modpack are kept.

**Bountiful**
* XP reward names, from "Small Bounty Hunting Experience" to "Large Bounty Hunting Experience++".
* The "Kill" in front of hunting objectives.
* Bounty titles from Common to Legendary.
* Bounties you already have are translated too. Saved data is not changed.

#### Survival and items

**Apocalypse Now**
* **Item tooltips:** medical items ("[Use it to stop bleedings]"), weapon and armor effects ("[+ Bleeding Effect]", "[Immune to Poison Effect]"), how-to-use hints, crafting material notes and cigarette grades.
* **Character messages:** wounds and infection ("I got scratched"), thirst and canteens ("This is Empty..."), recovery ("The pain is going away..."), World Compass directions, survivor orders and air drop messages.
* **Container names:** crates, stashes, shelves, petrol barrels, vending machines and more.
* **Broken Korean text:** the `ko_kr.json` shipped in 3.0.5 is corrupted, so Korean players saw broken characters. This mod ignores that file, whatever the resource pack order. Item names then appear in English, or in Korean with a Korean resource pack.

**Mine and Meals**
* Food effect lines in tooltips, such as `Max Mana Ⅰ 1:00`, `Chaos Boost Ⅱ 15:00` and `Critical Boost Ⅰ 10:00`.

**Stalwart Dungeons**
* Set bonuses of Chorundum, Tungsten and Warted Tungsten armor.
* Effects of the Awful Dagger, Awful Gun, Nether Hammer and Shulker Cannon.

**Monster Plus**
* Crystal armor, sword, arrow and clump descriptions.

**Seadwellers**
* "When in Water:" bonuses of the Depth sword, axe, pickaxe, shovel and hoe.
* The Depth armor's full set bonus ("Infinite Oxygen", "Dolphin's Grace").

**Blue Skies**
* "Charged Hits Remaining" and "Time Remaining" on its swords.

**MIMI**
* MIDI settings on instruments, listeners, receivers and relays (channels, instrument, notes, device input and more).
* Effect Emitter settings (sound, particle, volume, pitch, loop and more).
* Hints on the settings copy and source linking tools, dye color lines, and notes on old blocks and items that need converting.

**Gateways to Eternity, More Sniffer Flowers, TinyMultiblockLib**
* The Gate Pearl error text, the giant crop's "CREATIVE ONLY" line, and the test item descriptions.

#### Menus and screens

**McJtyLib mods (RFTools, XNet and others)**
* GUI labels, buttons, toggle buttons, window tooltips and item tooltip parameters. Each text is looked up as a `moduifixes.mcjty.<original text>` key, and 360 are translated into Korean.
* Labels and toggle buttons are sized for the translated text.
* The "\<Press F1 for help>" line in item tooltips.

**FancyMenu**
* Button labels and button tooltips written in a modpack's layout files. The key is `moduifixes.fancymenu.<original text>`. Korean covers the Craft to Exile 2 menus.

**KeyFlow**
* Wheel menu action names set by a modpack, such as Main Hub, Quests, Profession Shop and Party HUD Toggle.

**ChatPlus**
* Chat tab names: All, Damage, Loot and Party Chat. Tabs you renamed yourself stay as they are, and your config file is not changed.

**Structure Credits**

* Structure Credits 4.0: structure names on the screen are translated (`structure.<mod>.<name>` keys from a resource pack). Names you set in its config stay as they are.

### Languages
* A **Korean** translation is included.
* For another language, add the `moduifixes.*` keys to a resource pack. Without a translation the original English text is shown.
* This mod only covers hardcoded text. Item names and other text that already use translation keys are translated by resource packs as usual.

### Client and server
* **Client:** required. It translates item tooltips and UI text.
* **Server:** optional. Install it to also translate messages that Mine and Slash sends from the server, such as "Weapon requirements not met" or `/mine_and_slash auto_salvage help`. The same goes for Apocalypse Now messages. Without it, those messages stay in English.
* Players without the mod can still join, and see the original English.

### Requirements
* Minecraft 1.20.1, Forge 47 or newer
* No required dependencies. Each fix applies only when its mod is installed; if a mod is missing or has changed, that fix is skipped.
* Tested with: Mine and Slash 6.4.13, CTE2 Modpack Armors 1.0.3, Bountiful 6.0.4, Mine and Meals 0.50, Stalwart Dungeons 1.2.8, Monster Plus 1.1.6.1, MIMI 4.3.1, More Sniffer Flowers 6.7.2, ChatPlus 2.8.1, KeyFlow 1.10, FancyMenu 3.9.12, MnS Extras 0.2, Blue Skies 1.3.31, Gateways to Eternity 4.2.6, Seadwellers 2.9.9, McJtyLib 8.0.12, Structure Credits 4.0, Apocalypse Now 3.0.5

### License
Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). You may include this mod in any modpack. If you distribute a modified version, you must publish its source under the same license. Versions up to 1.7.1 were released under MIT.

## Screenshots

### Weapon effect descriptions can be translated
![Weapon effect descriptions can be translated](art/compare/side/01_weapon_effects.png)

### Set bonuses and item notes
![Set bonuses and item notes](art/compare/side/02_armor_and_more.png)

### Mine and Meals food effects
![Mine and Meals food effects](art/compare/side/03_food_effects.png)

### CTE2 Modpack Armors item descriptions
![CTE2 Modpack Armors item descriptions](art/compare/side/04_cte2_armors.png)

### MIMI item tooltips
![MIMI item tooltips](art/compare/side/05_mimi.png)

### Blue Skies charged hits counter
![Blue Skies charged hits counter](art/compare/side/06_blue_skies.png)

### Bountiful bounty titles and "Kill" objectives
![Bountiful bounty titles and "Kill" objectives](art/compare/side/07_bounties.png)

### Server message (needs the mod on the server)
![Server message (needs the mod on the server)](art/compare/side/08_chat_help.png)

### KeyFlow wheel menu action names
![KeyFlow wheel menu action names](art/compare/side/09_keyflow_wheel.png)

### ChatPlus chat tab names
![ChatPlus chat tab names](art/compare/side/10_chat_tabs.png)

## Building

No Gradle: `build.sh` compiles with `javac` against the libraries of an installed Forge 1.20.1 client (tested with a Modrinth App `meta/libraries` folder and JDK 17).

```bash
MC_LIBS=/path/to/libraries JAVA_HOME=/path/to/jdk17 \
MNS_JAR=/path/to/mns_extras-0.2-1.20.1.jar MCJTY_JAR=/path/to/mcjtylib-1.20-8.0.12.jar \
bash build.sh
```

---

## 한국어

Mod UI Fixes는 Forge 1.20.1 모드팩용 작은 모드입니다. **Craft to Exile 2**를 위해 만들었지만, 대상 모드를 쓰는 1.20.1 팩이면 어디서든 적용됩니다.

일부 모드는 문구를 번역 키가 아닌 영어 문자열로 직접 표시해서 리소스팩으로는 바꿀 수 없습니다. 이 모드는 그런 곳이 번역 키를 읽도록 바꿉니다. 블록, 아이템, 레시피는 추가하지 않습니다.

### 기능

아래 문구는 모두 코드나 설정에 영어로 고정되어 리소스팩으로 바꿀 수 없던 것입니다. 이제 `moduifixes.…` 번역 키를 사용하며, 한국어 번역이 모두 들어 있습니다.

#### 전투와 RPG

**Mine and Slash**
* **장비와 스킬 툴팁:** 요구 조건 줄("Tag Requirements", "Not For:"), 능력치 공식 줄, 분해 망치 안내("Click on items to salvage them.").
* **전투와 스킬 메시지:** "Weapon requirements not met", "You did not learn this spell".
* **아틀라스 지도:** "Pinnacle Unlocked", "+1 Pinnacle Progress", "Must be an Uber Map", "Must be at least …", "You may now craft a Pinnacle Upgrade" 메시지.
* **자동 분해:** `/mine_and_slash auto_salvage help` 설명 전체, 켜짐/꺼짐 표시, 룬 홈 메시지.
* **작업대:** "This Station is currently claimed by another player", 제작법을 잠그거나 풀기 전에 자동 제작을 멈추라는 메시지.
* **그 밖:** 위키 화면의 "Search Tooltips", 화폐 툴팁("Usable Coin"), 용병 초기화 메시지, 충돌하는 모드에 대한 접속 경고, 명령어 결과.

**CTE2 Modpack Armors**
* 무기 8종의 설명: Blood Glass Sword, Desolating Light Staff, Lightning Edge Staff, Sinful Lights Staff, Soulcursed Skewer Dagger, Twin Agony Dagger, Unsealing Fate Sword, Venom Tears Dagger.

**MnS Extras**
* 전문기술 상점 메시지: "Insufficient funds!", "No items available".
* 상점의 아이템 이름이 아이템 자체의 번역을 따릅니다. 상점이 아이템의 원래 이름을 쓸 때만 적용되고, 모드팩이 따로 붙인 이름은 그대로 둡니다.

**Bountiful**
* "Small Bounty Hunting Experience"부터 "Large Bounty Hunting Experience++"까지의 XP 보상 이름.
* 사냥 목표 앞의 "Kill".
* Common부터 Legendary까지의 의뢰 제목.
* 이미 받아 둔 의뢰도 번역됩니다. 저장된 데이터는 바꾸지 않습니다.

#### 생존과 아이템

**Apocalypse Now**
* **아이템 툴팁:** 의료품(`[사용하면 출혈을 멈춥니다]`), 무기와 방어구 효과(`[+ 출혈 효과]`, `[독 효과 면역]`), 사용법 안내, 제작 재료 설명, 담배 등급.
* **캐릭터 메시지:** 부상과 감염(`긁혔어`), 갈증과 수통(`비어 있어...`), 회복(`통증이 가라앉고 있어...`), 세계 나침반 방향, 생존자 명령, 공중 보급 메시지.
* **보관함 이름:** 적재함, 판자 보관함, 선반, 석유 통, 자판기 등.
* **깨진 한글:** 3.0.5에 들어 있는 `ko_kr.json`이 손상되어 글자가 깨져 보였습니다. 이 모드는 리소스팩 순서와 상관없이 그 파일을 무시합니다. 아이템 이름은 영어로 나오고, 한글 리소스팩을 넣으면 한국어로 나옵니다.

**Mine and Meals**
* 툴팁의 음식 효과 줄. 예: `Max Mana Ⅰ 1:00`, `Chaos Boost Ⅱ 15:00`, `Critical Boost Ⅰ 10:00`.

**Stalwart Dungeons**
* Chorundum, Tungsten, Warted Tungsten 방어구의 세트 효과.
* Awful Dagger, Awful Gun, Nether Hammer, Shulker Cannon의 효과 설명.

**Monster Plus**
* 수정 방어구, 검, 화살, 덩어리의 설명.

**Seadwellers**
* Depth 검, 도끼, 곡괭이, 삽, 괭이의 "When in Water:" 효과.
* Depth 방어구의 전체 세트 효과("Infinite Oxygen", "Dolphin's Grace").

**Blue Skies**
* 검에 표시되는 "Charged Hits Remaining"과 "Time Remaining".

**MIMI**
* 악기, 리스너, 리시버, 릴레이의 MIDI 설정(채널, 악기, 음, 장치 입력 등).
* 이펙트 방출기 설정(소리, 입자, 음량, 음높이, 반복 등).
* 설정 복사 도구와 소스 연결 도구의 사용법, 염색 색상 줄, 변환이 필요한 옛 블록과 아이템의 안내.

**Gateways to Eternity, More Sniffer Flowers, TinyMultiblockLib**
* Gate Pearl의 오류 문구, 거대 작물의 "CREATIVE ONLY" 줄, 테스트용 아이템 설명.

#### 메뉴와 화면

**McJtyLib 기반 모드 (RFTools, XNet 등)**
* GUI 라벨, 버튼, 토글 버튼, 창 툴팁, 아이템 툴팁의 매개변수 줄. 각 문구는 `moduifixes.mcjty.<원문>` 키로 찾으며, 한국어 번역 360개가 들어 있습니다.
* 라벨과 토글 버튼의 폭을 번역된 문구에 맞춥니다.
* 아이템 툴팁의 "\<Press F1 for help>" 줄.

**FancyMenu**
* 모드팩의 레이아웃 파일에 적힌 버튼 이름과 버튼 툴팁. 키는 `moduifixes.fancymenu.<원문>`입니다. 한국어 번역은 Craft to Exile 2의 메뉴를 다룹니다.

**KeyFlow**
* 모드팩이 정한 휠 메뉴 동작 이름. 예: Main Hub, Quests, Profession Shop, Party HUD Toggle.

**ChatPlus**
* 채팅 탭 이름: All, Damage, Loot, Party Chat. 직접 바꾼 탭 이름은 그대로이고, 설정 파일은 바꾸지 않습니다.

**Structure Credits**

* Structure Credits 4.0: 화면에 뜨는 구조물 이름 번역 (리소스팩의 `structure.<모드>.<이름>` 키 사용). config에 직접 정한 이름은 그대로입니다.

### 언어
* **한국어** 번역이 들어 있습니다.
* 다른 언어는 리소스팩에 `moduifixes.*` 키를 추가하면 됩니다. 번역이 없으면 원래 영어가 나옵니다.
* 이 모드는 코드에 박힌 문구만 다룹니다. 아이템 이름처럼 원래 번역 키를 쓰는 문구는 리소스팩으로 번역합니다.

### 클라이언트와 서버
* **클라이언트:** 필수입니다. 아이템 툴팁과 화면 문구를 번역합니다.
* **서버:** 선택입니다. 설치하면 Mine and Slash가 서버에서 보내는 메시지("무기 요구사항을 충족하지 않습니다", `/mine_and_slash auto_salvage help` 등)와 Apocalypse Now의 메시지도 번역됩니다. 없으면 이 메시지만 영어로 남습니다.
* 모드가 없는 플레이어도 접속할 수 있고, 영어 원문이 보입니다.

### 요구 사항
* Minecraft 1.20.1, Forge 47 이상
* 꼭 필요한 선행 모드는 없습니다. 설치된 대상 모드에만 적용되며, 모드가 없거나 바뀌었으면 그 수정만 건너뜁니다.
* 테스트한 버전: Mine and Slash 6.4.13, CTE2 Modpack Armors 1.0.3, Bountiful 6.0.4, Mine and Meals 0.50, Stalwart Dungeons 1.2.8, Monster Plus 1.1.6.1, MIMI 4.3.1, More Sniffer Flowers 6.7.2, ChatPlus 2.8.1, KeyFlow 1.10, FancyMenu 3.9.12, MnS Extras 0.2, Blue Skies 1.3.31, Gateways to Eternity 4.2.6, Seadwellers 2.9.9, McJtyLib 8.0.12, Structure Credits 4.0, Apocalypse Now 3.0.5

### 라이선스
Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). 모드팩에 자유롭게 넣을 수 있습니다. 수정한 버전을 배포할 때는 같은 라이선스로 소스를 공개해야 합니다. 1.7.1까지는 MIT로 배포했습니다.
