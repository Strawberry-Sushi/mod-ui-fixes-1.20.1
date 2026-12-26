# Changelog

## 1.9.0
- Structure Credits 4.0: 화면에 뜨는 구조물 이름을 `structure.<namespace>.<path>` 번역 키로 표시. 번역이 없으면 원래 영어, config에 직접 정한 이름이 우선입니다.

## 1.8.0
- Apocalypse Now 3.0.5: 하드코딩된 툴팁, 상자 이름, 메시지 142개 번역. 서버가 보내는 메시지는 서버에도 이 모드가 있어야 번역됩니다.
- Apocalypse Now 3.0.5에 들어 있는 깨진 `ko_kr.json`을 무시. 리소스팩 순서와 상관없이 깨진 글자가 나오지 않습니다. 아이템 이름 번역은 들어 있지 않으므로 리소스팩이 필요하고, 없으면 영어로 나옵니다.

## 1.7.2
- 라이선스를 LGPL-3.0-only로 변경. 1.7.1까지는 MIT로 배포했습니다.

## 1.7.1
- MnS Extras 상점: 설정의 아이템 이름이 영어 원래 이름과 같을 때만 번역. 모드팩이 따로 붙인 이름은 그대로 둡니다.

## 1.7.0
- ChatPlus 2.8.1: 채팅 탭 이름(All, Damage, Loot, Party Chat)을 번역. 직접 바꾼 탭 이름은 그대로 둡니다.

## 1.6.1
- MIMI 이펙트 방출기의 No/Yes 번역.

## 1.6.0
- MIMI 4.3.1, Seadwellers, Blue Skies, Gateways, More Sniffer Flowers, TinyMultiblockLib: 하드코딩 툴팁 번역.

## 1.5.0
- Mine and Meals 0.50(음식 효과 줄), Stalwart Dungeons 1.2.8, Monster Plus 1.1.6.1: 하드코딩 툴팁 번역.

## 1.4.0
- Mine and Slash 6.4.13, CTE2 Modpack Armors 1.0.3: 하드코딩 문구 번역. 서버가 보내는 메시지는 서버에도 이 모드가 있어야 번역됩니다.

## 1.3.1
- Bountiful 의뢰 제목 번역 수정 (번역 키 끝에 공백이 있음).

## 1.3.0
- Bountiful 6.0.4: 보상 이름(기존 의뢰 포함), "Kill" 목표, 의뢰 제목 번역.

## [1.2.0] - 2026-12-23
### Added
* McJtyLib(RFTools, XNet 등)의 GUI 문구를 번역 키로 표시: 라벨, 토글 버튼 폭, 창 툴팁, 아이템 툴팁 매개변수 줄, "<Press F1 for help>" 안내.
  키는 `moduifixes.mcjty.<원문>` (한국어 360개 포함). 키가 없으면 원문 그대로.
* 대상: McJtyLib 1.20-8.0.12 (RFTools Base 1.20-5.0.9, RFTools Utility 1.20-6.0.11, XNet 1.20-6.1.10에서 확인).
### Not ported (1.21.1판에만 있음)
* Custom Machinery, Refined Types: 1.20.1용 버전이 없음.
* Mekanism JEI 게이지 클릭: 1.20.1 Mekanism에는 해당 클래스(MekJeiWidget)가 없음.
* McJtyLib 툴팁 아이콘 겹침/빈 목록 수정: 1.20.1판은 코드 구조가 달라 재현 근거가 없어 제외.

## [1.1.0] - 2026-12-10
### Added
* KeyFlow 휠 메뉴 이름, FancyMenu 툴팁·라벨, MnS Extras 상점 아이템 이름을 번역 키로 표시.

## [1.0.1] - 2026-12-10
### Changed
* jar 파일 이름을 `moduifixes-<버전>-forge-1.20.1.jar` 형식으로 변경 (NeoForge판과 같은 규칙).
* 모드 목록 표시 이름에서 모드팩 이름을 빼고 "Mod UI Fixes"로 변경.

## [1.0.0] - 2026-12-10
### Added
* MnS Extras 직업 상점의 "Insufficient funds!", "No items available"을 번역 키로 표시.
