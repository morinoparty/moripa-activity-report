/*
 * MoripaActivityReport
 * Copyright © 2026 morinoparty
 *
 * MoripaActivityReport is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * MoripaActivityReport is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with MoripaActivityReport. If not, see <https://www.gnu.org/licenses/>.
 */
package party.morino.moripaactivityreport.paper.gametest

import party.morino.fukurou.FukurouConfig
import party.morino.fukurou.junit.GameServerExtension
import party.morino.fukurou.plugin.PluginSource
import party.morino.fukurou.server.Isolation
import party.morino.fukurou.server.ServerSpec
import party.morino.fukurou.server.ServerType
import party.morino.fukurou.server.paper.Paper
import party.morino.fukurou.server.paper.PaperChannel

/**
 * in-game テストで使う Paper サーバー
 *
 * MoripaActivityReport だけを入れたサーバーに、OP のプレイヤー Alice を参加させる。
 */
class ActivityReportServer : GameServerExtension() {
    // コマンドを実行するプレイヤー。権限で失敗しないよう OP にする
    val alice by player("Alice", op = true)

    /**
     * 起動するサーバーの種類
     *
     * CI は -Pfukurou.minecraftVersion / -Pfukurou.paperChannel でバージョンとチャンネルを渡す。
     * 省略時は [DEFAULT_VERSION] を、alpha ビルドまで含めて使う。
     */
    override fun type(config: FukurouConfig): ServerType =
        Paper.fromProperties(config, defaultVersion = DEFAULT_VERSION, defaultChannel = PaperChannel.Alpha)

    override fun ServerSpec.configure() {
        // result の id は paper-<version>-activityreport になる
        label = "activityreport"
        plugins {
            // gameTest タスクが shadowJar の成果物のパスを fukurou.plugin.activityreport に渡す
            underTest(PluginSource.systemProperty("activityreport"))
        }
        // ブロックは使わないので、リセットはプレイヤーの状態だけにする
        isolation = Isolation.Reset(arena = null)
    }

    companion object {
        /** -Pfukurou.minecraftVersion を省略したときの Minecraft のバージョン (paper-plugin.yml の apiVersion 以降) */
        const val DEFAULT_VERSION = "26.3"
    }
}
