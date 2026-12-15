package app.loveu;
import java.util.Map;
final class TideLabels {
 static void add(String code,Map<String,String> labels){
  int i=java.util.Arrays.asList(Language.CODES).indexOf(code)-1;
  if(i<=0)return;
  for(String row:ROWS){String[] columns=row.split("[|]");labels.put(columns[0],columns[i]);}
 }
 static final String[] ROWS={
 "爱人空间|愛人空間|Partner space|ふたりの空間|커플 공간|En pareja|Espace couple|Paarbereich|Espaço do casal",
 "已核对安全码|已核對安全碼|Code verified|コード確認済み|코드 확인됨|Código verificado|Code vérifié|Code bestätigt|Código verificado",
 "数字为记录次数　 ━ 预计经期|數字為紀錄次數　 ━ 預計經期|Numbers show counts   ━ Estimated period|数字は回数　━ 月経予測|숫자는 횟수　━ 예상 생리|Cifras de registros　━ Periodo estimado|Nombres de saisies　━ Règles estimées|Anzahl　━ Erwartete Periode|Contagem　━ Período estimado",
 "周期变化|週期變化|Cycle changes|周期の変化|주기 변화|Variación de ciclo|Évolution du cycle|Zyklusverlauf|Variação do ciclo",
  "隐藏|隱藏|Hide|非表示|숨기기|Ocultar|Masquer|Ausblenden|Ocultar",
  "显示|顯示|Show|表示|보기|Mostrar|Afficher|Anzeigen|Mostrar",
  "记录已隐藏|紀錄已隱藏|Entries hidden|記録を非表示中|기록 숨김|Registros ocultos|Entrées masquées|Einträge verborgen|Registros ocultos",
  "已知时长|已知時長|Time logged|記録時間|기록 시간|Duración|Durée|Dauer|Duração",
  "图表目录|圖表目錄|Charts|グラフ一覧|차트 목록|Gráficos|Graphiques|Diagramme|Gráficos",
  "潮汐|潮汐|Tide|潮汐|물결|Marea|Marée|Gezeiten|Maré",
  "配色|配色|Colors|配色|색상|Colores|Couleurs|Farben|Cores",
  "海盐|海鹽|Sea salt|海塩|바다|Sal marina|Sel marin|Meersalz|Sal marinho",
  "琥珀|琥珀|Amber|琥珀|호박색|Ámbar|Ambre|Bernstein|Âmbar",
  "显示模式|顯示模式|Display|表示モード|화면 모드|Pantalla|Affichage|Anzeige|Tela",
  "我的状态|我的狀態|My state|自分の状態|내 상태|Mi estado|Mon état|Mein Befinden|Meu estado",
  "为自己记录|為自己紀錄|For me|自分用|내 기록|Para mí|Pour moi|Für mich|Para mim",
  "为 TA 记录|為 TA 紀錄|For partner|相手用|상대 기록|Para mi pareja|Pour mon partenaire|Für Partner|Para o par",
  "我与 TA|我與 TA|Us|ふたり|우리|Ambos|Nous|Wir|Nós",
  "隐私与资料|隱私與資料|Privacy and data|プライバシーとデータ|개인정보 및 데이터|Privacidad y datos|Confidentialité et données|Datenschutz und Daten|Privacidade e dados",
  "最近删除|最近刪除|Recently deleted|最近削除した項目|최근 삭제|Eliminados|Corbeille|Zuletzt gelöscht|Excluídos",
  "使用偏好|使用偏好|Preferences|環境設定|환경 설정|Preferencias|Préférences|Einstellungen|Preferências",
  "外观与风格|外觀與風格|Appearance|外観|화면 설정|Apariencia|Apparence|Darstellung|Aparência",
  "隐私与解锁|隱私與解鎖|Privacy and lock|プライバシーとロック|개인정보 및 잠금|Privacidad y bloqueo|Confidentialité et verrouillage|Schutz und Sperre|Privacidade e bloqueio",
  "已保护|已保護|Protected|保護中|보호됨|Protegido|Protégé|Geschützt|Protegido",
  "备份与恢复|備份與復原|Backup and restore|バックアップと復元|백업 및 복원|Copia y restauración|Sauvegarde et restauration|Sichern und Wiederherstellen|Backup e restauração",
  "资料管理|資料管理|Manage data|データ管理|데이터 관리|Datos|Données|Daten|Dados",
  "自动获取地点|自動取得地點|Auto-detect place|場所を自動取得|장소 자동 감지|Detectar lugar|Détecter le lieu|Ort erkennen|Detectar local",
  "新记录保留精确坐标|新紀錄保留精確座標|Save coordinates for new entries|新規記録に座標を保存|새 기록에 좌표 저장|Guardar coordenadas nuevas|Enregistrer les coordonnées|Neue Koordinaten speichern|Salvar coordenadas novas",
  "本机地点别名|本機地點別名|Local place alias|端末内の場所名|장소 별명|Alias local|Nom local|Lokaler Ortsname|Apelido local",
  "场所名|場所名|Place name|施設名|장소명|Nombre del lugar|Nom du lieu|Ortsname|Nome do local",
  "仅城市|僅城市|City only|市のみ|도시만|Solo ciudad|Ville seule|Nur Stadt|Só cidade",
  "不分享地点|不分享地點|No location|場所を共有しない|위치 공유 안 함|Sin ubicación|Sans lieu|Ohne Ort|Sem local",
  "精确坐标（仅本次）|精確座標（僅本次）|Exact coordinates this time|今回は正確な座標を共有|이번에만 정확한 좌표 공유|Coordenadas exactas esta vez|Coordonnées exactes cette fois|Einmalig genaue Koordinaten|Coordenadas exatas desta vez",
  "包含具体时间|包含具體時間|Include time|時刻を含む|시간 포함|Incluir hora|Inclure l’heure|Uhrzeit teilen|Incluir hora",
  "包含感受与标签|包含感受與標籤|Include feelings and tags|感想とタグを含む|느낌과 태그 포함|Incluir sensaciones y etiquetas|Inclure ressentis et tags|Gefühle und Tags teilen|Incluir sensações e etiquetas",
  "对方将看到|對方將看到|Partner preview|相手への表示|상대방 미리보기|Vista previa|Aperçu du partage|Vorschau|Prévia",
  "包含场所名（不含坐标）|包含場所名（不含座標）|Include place names only, no coordinates|場所名のみ、座標なし|좌표 없이 장소명만|Solo nombres sin coordenadas|Noms seuls sans coordonnées|Nur Orte ohne Koordinaten|Só locais sem coordenadas",
  "查看更早消息|查看更早訊息|Older messages|以前のメッセージ|이전 메시지|Mensajes anteriores|Messages plus anciens|Ältere Nachrichten|Mensagens anteriores",
  "恢复预览|復原預覽|Restore preview|復元プレビュー|복원 미리보기|Vista previa|Aperçu de restauration|Vorschau|Prévia da restauração",
  "合并新增项|合併新增項|Merge new entries|新規分を統合|새 항목 병합|Combinar nuevos|Fusionner les ajouts|Neue hinzufügen|Mesclar novos",
  "移到最近删除|移到最近刪除|Move to trash|ゴミ箱へ移動|휴지통으로|Mover a papelera|Mettre à la corbeille|In Papierkorb|Mover para lixeira",
  "彻底删除|永久刪除|Delete permanently|完全に削除|영구 삭제|Eliminar definitivamente|Supprimer définitivement|Endgültig löschen|Excluir para sempre",
  "暂无已删除记录|暫無已刪除紀錄|Trash is empty|ゴミ箱は空です|휴지통이 비어 있습니다|Papelera vacía|Corbeille vide|Papierkorb leer|Lixeira vazia",
  "本机保留 30 天，恢复后不会自动分享。|本機保留 30 天，復原後不會自動分享。|Kept locally for 30 days. Restoring never shares automatically.|端末に30日間保存。復元時に自動共有しません。|기기에 30일 보관하고 복원 시 공유하지 않습니다.|Se guardan 30 días. Restaurar no comparte.|Conservé 30 jours. Aucun partage à la restauration.|30 Tage lokal gespeichert. Keine Freigabe beim Wiederherstellen.|Guardados por 30 dias. Restaurar não compartilha.",
  "对方是否高潮|對方是否高潮|Partner orgasm|相手のオーガズム|상대방 오르가슴|Orgasmo de pareja|Orgasme du partenaire|Orgasmus des Partners|Orgasmo do par",
  "加载更多|載入更多|Load more|さらに表示|더 보기|Ver más|Voir plus|Mehr laden|Ver mais"
 };
}
