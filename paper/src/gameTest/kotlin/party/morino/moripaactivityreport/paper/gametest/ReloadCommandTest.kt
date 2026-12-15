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

import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(ActivityReportServer::class)
class ReloadCommandTest {
    /**
     * `/mar reload` を実行すると、config.json を読み直したことがチャットに表示されることを確かめる
     *
     * fukurou v2 のシナリオ (game-test/scenarios/reload.json) を移したもの。
     */
    @Test
    @DisplayName("/mar reload reloads config.json")
    suspend fun reload(env: ActivityReportServer) {
        val mark = env.alice.mark()

        // チャットに入力して送り、サーバーがコマンドを受け取るまで待つ
        env.alice.sendCommand("mar reload")

        // クライアントのログに再読み込みのメッセージが出るまで待つ
        env.alice.awaitChat(Regex("config\\.json を再読み込みしました。"), after = mark)
        // チャットが消える前に画面を残す
        env.alice.screenshot("reload")
    }
}
