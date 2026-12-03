# KaizPatchX → NeoForge 26.3 移植計画

元の1.7.10版は `legacy-1.7.10/` にそのまま残し、そこから部品ごとに `src/` へ移す。
ビルドは GitHub Actions（`.github/workflows/build.yml`）で行う。

## 段階
1. **土台**: NeoForge 26.3 のプロジェクトとして起動できる（NGTLib の入口だけ）← 今ここ
2. **NGTLib の計算・ファイル系**: math / io / util（Minecraftにほぼ依存しない部分）
3. **NGTLib の描画系**: renderer（GL11の即時描画 → 26.3 の描画方式へ。いちばん重い）
4. **NGTLib のブロック・アイテム・通信**: block / item / network / gui
5. **RTM の土台**: 登録（ブロック・アイテム・エンティティ）、設定、通信
6. **モデルパック読み込み**: modelpack（.mqo/.obj、JavaScriptはNashorn → GraalJS など）
7. **レール**: rail（敷設・分岐・描画）
8. **車両**: entity / render（走行・連結・運転・描画）
9. **信号・電気・その他**: electric / block の残り / sound / gui
10. **MCTE**（必要なら）

## 大きな変化（1.7.10 → 26.3）
- 描画: GL11即時描画 → Blaze3D（RenderType / VertexConsumer / RenderPass）
- ブロック: メタデータ → BlockState、TileEntity → BlockEntity
- 通信: SimpleNetworkWrapper → CustomPacketPayload / StreamCodec
- アイテム: NBT → データコンポーネント
- スクリプト: Nashorn は JDK から削除 → GraalJS 等を同梱
- 入力: LWJGL2 Keyboard → SDL3（26.3）
- 座標: `Vec3`/`AxisAlignedBB` 等の名前が変更

## ライセンス
- KaizPatchX の差分は LGPL-3.0（`LICENCE` 参照）。
- 元の NGTLib / RTM / MCTE のコードは ngt5479 氏の著作物で、KaizPatch には配布許可が出ている。
  この移植版を**公開配布する前に**、扱いを確認すること。
