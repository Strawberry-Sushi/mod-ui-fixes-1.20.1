# ModUiFixes (Forge)

**Summary (EN):** Makes hardcoded English text in Mine and Slash, Bountiful and several other mods translatable, so tooltips, menus and messages can be shown in your language.

**요약 (KO):** Mine and Slash, Bountiful 등 여러 모드에서 영어로 고정된 문구를 번역할 수 있게 해, 툴팁·화면·메시지를 한글로 보여 줍니다.

---

## English

Mod UI Fixes is a small mod for Forge 1.20.1 modpacks. It was made for **Craft to Exile 2**, but works in any 1.20.1 pack that has the mods it patches.

Several mods draw text from fixed English strings instead of translation keys, so a resource pack cannot translate it. This mod switches those spots to translation keys. It adds no blocks, items or recipes.

### Features

**Mine and Slash, CTE2 Modpack Armors**
* Hardcoded tooltip text and messages (requirements, auto salvage help, crafting stations, mercenaries and more) can be translated.

**Bountiful**
* XP reward names, "Kill" objectives and bounty titles use translation keys, including bounties that already exist.

**Apocalypse Now**
* Hardcoded item tooltips, container names and character messages (e.g. "I got scratched") can be translated.
* The Korean language file shipped in 3.0.5 is corrupted and shows broken characters. This mod ignores it, so names appear in English, or in Korean if you add a Korean resource pack.

**Item tooltips**
* Mine and Meals food effects (e.g. `Max Mana Ⅰ 1:00`)
* Stalwart Dungeons, Monster Plus, Seadwellers gear descriptions
* MIMI, Blue Skies, Gateways to Eternity, More Sniffer Flowers, TinyMultiblockLib

**Other UI**
* MnS Extras: profession shop messages, and item names (only when the shop uses the item's original name; custom names are kept).
* ChatPlus: chat tab names (All, Damage, Loot, Party Chat). Tabs you renamed yourself stay as they are.
* Structure Credits 4.0: structure names on the screen are translated (`structure.<mod>.<name>` keys from a resource pack). Names you set in its config stay as they are.
* KeyFlow: wheel menu action names.
* FancyMenu: button tooltips and labels.
* McJtyLib mods (RFTools, XNet and others): GUI labels, buttons and tooltips.

### Languages
* A **Korean** translation is included.
* For another language, add the `moduifixes.*` keys to a resource pack. Without a translation the original English text is shown.
* This mod only covers hardcoded text. Item names and other text that already use translation keys are translated by resource packs as usual.

### Client and server
* **Client:** required. It translates item tooltips and UI text.
* **Server:** optional. Install it to also translate messages that Mine and Slash sends from the server, such as "Weapon requirements not met" or `/mine_and_slash auto_salvage help`, and Apocalypse Now character messages. Without it, those messages stay in English.
* Players without the mod can still join, and see the original English.

### Requirements
* Minecraft 1.20.1, Forge 47 or newer
* No required dependencies. Each fix applies only when its mod is installed; if a mod is missing or has changed, that fix is skipped.
* Tested with: Mine and Slash 6.4.13, CTE2 Modpack Armors 1.0.3, Bountiful 6.0.4, Mine and Meals 0.50, Stalwart Dungeons 1.2.8, Monster Plus 1.1.6.1, MIMI 4.3.1, More Sniffer Flowers 6.7.2, ChatPlus 2.8.1, KeyFlow 1.10, FancyMenu 3.9.12, MnS Extras 0.2, Blue Skies 1.3.31, Gateways to Eternity 4.2.6, Seadwellers 2.9.9, McJtyLib 8.0.12, Structure Credits 4.0, Apocalypse Now 3.0.5

### License
Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). You may include this mod in any modpack. If you distribute a modified version, you must publish its source under the same license. Versions up to 1.7.1 were released under MIT.

---

## 한국어

Mod UI Fixes는 Forge 1.20.1 모드팩용 작은 모드입니다. **Craft to Exile 2**를 위해 만들었지만, 대상 모드를 쓰는 1.20.1 팩이면 어디서든 적용됩니다.

일부 모드는 문구를 번역 키가 아닌 영어 문자열로 직접 표시해서 리소스팩으로는 바꿀 수 없습니다. 이 모드는 그런 곳이 번역 키를 읽도록 바꿉니다. 블록, 아이템, 레시피는 추가하지 않습니다.

### 기능

**Mine and Slash, CTE2 Modpack Armors**
* 코드에 박힌 툴팁 문구와 메시지(요구 조건, 자동 분해 도움말, 작업대, 용병 등)를 번역합니다.

**Bountiful**
* XP 보상 이름, "Kill" 목표, 의뢰 제목을 번역합니다. 이미 받아 둔 의뢰에도 적용됩니다.

**Apocalypse Now**
* 코드에 박힌 아이템 툴팁, 보관함 이름, 캐릭터 메시지("긁혔어" 등)를 번역합니다.
* 3.0.5에 들어 있는 한국어 파일은 깨져 있어 글자가 이상하게 나옵니다. 이 모드는 그 파일을 무시하므로 이름이 영어로 나오고, 한글 리소스팩을 넣으면 한국어로 나옵니다.

**아이템 툴팁**
* Mine and Meals 음식 효과 (예: `최대 마나 Ⅰ 1:00`)
* Stalwart Dungeons, Monster Plus, Seadwellers 장비 설명
* MIMI, Blue Skies, Gateways to Eternity, More Sniffer Flowers, TinyMultiblockLib

**그 밖의 화면**
* MnS Extras: 전문기술 상점 문구와 아이템 이름 (상점이 아이템 원래 이름을 쓸 때만. 따로 붙인 이름은 그대로 둡니다).
* ChatPlus: 채팅 탭 이름(All, Damage, Loot, Party Chat). 직접 바꾼 탭 이름은 그대로입니다.
* Structure Credits 4.0: 화면에 뜨는 구조물 이름 번역 (리소스팩의 `structure.<모드>.<이름>` 키 사용). config에 직접 정한 이름은 그대로입니다.
* KeyFlow: 휠 메뉴 동작 이름.
* FancyMenu: 버튼 툴팁과 라벨.
* McJtyLib 기반 모드(RFTools, XNet 등): GUI 라벨, 버튼, 툴팁.

### 언어
* **한국어** 번역이 들어 있습니다.
* 다른 언어는 리소스팩에 `moduifixes.*` 키를 추가하면 됩니다. 번역이 없으면 원래 영어가 나옵니다.
* 이 모드는 코드에 박힌 문구만 다룹니다. 아이템 이름처럼 원래 번역 키를 쓰는 문구는 리소스팩으로 번역합니다.

### 클라이언트와 서버
* **클라이언트:** 필수입니다. 아이템 툴팁과 화면 문구를 번역합니다.
* **서버:** 선택입니다. 설치하면 Mine and Slash가 서버에서 보내는 메시지("무기 요구사항을 충족하지 않습니다", `/mine_and_slash auto_salvage help` 등)와 Apocalypse Now의 캐릭터 메시지도 번역됩니다. 없으면 이 메시지만 영어로 남습니다.
* 모드가 없는 플레이어도 접속할 수 있고, 영어 원문이 보입니다.

### 요구 사항
* Minecraft 1.20.1, Forge 47 이상
* 꼭 필요한 선행 모드는 없습니다. 설치된 대상 모드에만 적용되며, 모드가 없거나 바뀌었으면 그 수정만 건너뜁니다.
* 테스트한 버전: Mine and Slash 6.4.13, CTE2 Modpack Armors 1.0.3, Bountiful 6.0.4, Mine and Meals 0.50, Stalwart Dungeons 1.2.8, Monster Plus 1.1.6.1, MIMI 4.3.1, More Sniffer Flowers 6.7.2, ChatPlus 2.8.1, KeyFlow 1.10, FancyMenu 3.9.12, MnS Extras 0.2, Blue Skies 1.3.31, Gateways to Eternity 4.2.6, Seadwellers 2.9.9, McJtyLib 8.0.12, Structure Credits 4.0, Apocalypse Now 3.0.5

### 라이선스
Copyright (c) 2026 StrawberrySushi_

[LGPL-3.0-only](https://www.gnu.org/licenses/lgpl-3.0.html). 모드팩에 자유롭게 넣을 수 있습니다. 수정한 버전을 배포할 때는 같은 라이선스로 소스를 공개해야 합니다. 1.7.1까지는 MIT로 배포했습니다.

---

## Changelog (CurseForge file upload)

### 1.9.0
* **New:** structure names shown by Structure Credits 4.0 can be translated. A translation from a resource pack is needed; without one the English name stays.

### 1.9.0 (한국어)
* **추가:** Structure Credits 4.0이 화면에 띄우는 구조물 이름 번역. 리소스팩에 번역이 있어야 하며, 없으면 영어로 나옵니다.

### 1.8.0
* **New:** Apocalypse Now 3.0.5 hardcoded tooltips, container names and character messages can be translated (Korean included). In multiplayer, the messages need the mod on the server too.
* **Fixed:** broken Korean characters in Apocalypse Now 3.0.5. Its corrupted Korean file is ignored; add a Korean resource pack to see item names in Korean.

### 1.8.0 (한국어)
* **추가:** Apocalypse Now 3.0.5의 하드코딩 툴팁, 보관함 이름, 캐릭터 메시지 번역. 멀티플레이에서 메시지는 서버에도 설치해야 번역됩니다.
* **수정:** Apocalypse Now 3.0.5에서 한글이 깨져 보이던 문제. 깨진 한국어 파일을 무시합니다. 아이템 이름을 한국어로 보려면 한글 리소스팩이 필요합니다.

### 1.7.2
* **Changed:** the license is now LGPL-3.0-only (was MIT). No functional changes.

### 1.7.2 (한국어)
* **변경:** 라이선스를 MIT에서 LGPL-3.0-only로 바꿨습니다. 기능 변경은 없습니다.

### 1.7.1
* **New:** ChatPlus chat tab names (All, Damage, Loot, Party Chat) can be translated. Your config file is not changed.
* **New:** hardcoded tooltips of Mine and Meals, Stalwart Dungeons, Monster Plus, Seadwellers, MIMI, Blue Skies, Gateways to Eternity, More Sniffer Flowers and TinyMultiblockLib.
* **New:** Mine and Slash and CTE2 Modpack Armors hardcoded text. Server messages need the mod on the server too.
* **New:** Bountiful XP reward names, "Kill" objectives and bounty titles.
* **Fixed:** MnS Extras profession shop no longer replaces custom item names set by a modpack.

### 1.7.1 (한국어)
* **추가:** ChatPlus 채팅 탭 이름(All, Damage, Loot, Party Chat) 번역. 설정 파일은 바꾸지 않습니다.
* **추가:** Mine and Meals, Stalwart Dungeons, Monster Plus, Seadwellers, MIMI, Blue Skies, Gateways to Eternity, More Sniffer Flowers, TinyMultiblockLib의 하드코딩 툴팁 번역.
* **추가:** Mine and Slash, CTE2 Modpack Armors의 하드코딩 문구 번역. 서버 메시지는 서버에도 설치해야 번역됩니다.
* **추가:** Bountiful XP 보상 이름, "Kill" 목표, 의뢰 제목 번역.
* **수정:** MnS Extras 직업 상점에서 모드팩이 따로 붙인 아이템 이름을 덮어쓰지 않습니다.

### Earlier versions
* **1.2.0:** McJtyLib (RFTools, XNet) GUI text.
* **1.1.0:** KeyFlow wheel menu, FancyMenu tooltips and labels, MnS Extras shop item names.

---

## Screenshots (`art/compare/side/`, 갤러리 업로드용)

| File | Caption (EN) | 설명 (KO) |
|---|---|---|
| 01_weapon_effects.png | Weapon effect descriptions can be translated | 무기 효과 설명 |
| 02_armor_and_more.png | Set bonuses and item notes | 세트 효과와 아이템 안내 문구 |
| 03_food_effects.png | Mine and Meals food effects | 음식 효과 |
| 04_cte2_armors.png | CTE2 Modpack Armors item descriptions | CTE2 방어구 모드의 아이템 설명 |
| 05_mimi.png | MIMI item tooltips | MIMI 아이템 툴팁 |
| 06_blue_skies.png | Blue Skies charged hits counter | 남은 충전 타격 |
| 07_bounties.png | Bountiful bounty titles and "Kill" objectives | 의뢰 제목과 처치 목표 |
| 08_chat_help.png | Server message (needs the mod on the server) | 서버가 보내는 메시지 (서버에도 설치해야 번역) |
| 09_keyflow_wheel.png | KeyFlow wheel menu action names | 휠 메뉴 동작 이름 |
| 10_chat_tabs.png | ChatPlus chat tab names | 채팅 탭 이름 |
