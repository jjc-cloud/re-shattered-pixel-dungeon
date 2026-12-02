package com.shatteredpixel.shatteredpixeldungeon.ui.changelist;

import com.shatteredpixel.shatteredpixeldungeon.sprites.CharSprite;
import com.shatteredpixel.shatteredpixeldungeon.ui.Window;
import java.util.ArrayList;

public class ReShatteredChanges {

	/**
	 * 本作更新日志的页面表。数组下标就是页面序号，顺序即底部切换按钮从左到右的排列。
	 * 想新增一个版本页：在 PAGE_NAMES 末尾追加一个按钮名，再在 addAllChanges 里为对应的新下标补内容。
	 * 数组只有 1 项时不会显示底部切换按钮，也就是现在的默认状态。
	 */
	public static final String[] PAGE_NAMES = {
		"v0.2",
		"v0.1",
	};

	/** 当前正在查看的页，由更新页底部的切换按钮改写。 */
	public static int selectedPage = 0;

	public static int pageCount() {
		return PAGE_NAMES.length;
	}

	public static String pageName(int page) {
		return PAGE_NAMES[page];
	}

	public static void addAllChanges(ArrayList<ChangeInfo> changeInfos) {
		addAllChanges(changeInfos, selectedPage);
	}

	/** 按页填充内容。default 与第 0 页相同，保证 selectedPage 越界时也总能显示一页。 */
	public static void addAllChanges(ArrayList<ChangeInfo> changeInfos, int page) {
		switch (page) {
			case 0:
				add_02_ImportantChanges(changeInfos);
				add_v0_2_2_Changes(changeInfos);
				add_v0_2_1_Changes(changeInfos);
				add_v0_2_0_Changes(changeInfos);
				break;
			case 1:
				add_01_done(changeInfos);
				add_01_ImportantChanges(changeInfos);
				add_v0_1_3_Changes(changeInfos);
				add_v0_1_2_Changes(changeInfos);
				add_v0_1_1_Changes(changeInfos);
				add_v0_1_0_Changes(changeInfos);
				addDevelopmentPreview(changeInfos);
				break;
		}
	}

	public static void add_v0_2_2_Changes(ArrayList<ChangeInfo> changeInfos) {
		ChangeInfo changes = new ChangeInfo("v0.2.2", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("v0.2.2-beta2", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V071_HUNTRESS_HEROARM, "[增强]抵近射击",
			"\n近距离使用投掷武器或灵能弓命中时，会将目标击退2格，击退效果有20回合的冷却时间。"));
		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "[增强]战技强化",
			"\n冲击的击退现在会在目标撞到障碍时造成碰撞伤害，并短暂麻痹目标。"));

		changes = new ChangeInfo("v0.2.2-beta1", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V022_CAVE_STATUE, "[新内容]矿洞地形改造",
			"\n-移除了绝大部分的门。\n-现在房间之间通过钢铁架构连接。"
		));
		changes.addButton(new ChangeButton(ChangeIcons.V022_RING_ZIRCON, "[新内容]奥法戒指",
			"\n-新增奥法戒指，奥法戒指会提升法杖的伤害与效果。\n-现在诅咒戒指的诅咒效果由戒指本身的强度决定，越高品质的戒指诅咒效果越强力。"
		));
		changes.addButton(new ChangeButton(ChangeIcons.V061_BADGE, "[新内容]新徽章",
			"\n-淡泊名利：不携带Yendor护符离开地牢。\n-一个隐藏成就。"
		));
		changes.addButton(new ChangeButton(ChangeIcons.V061_RING_GARNET, "[增强]狂怒戒指",
				"\n狂怒戒指的强化效果由9.05%提升至12%。"));
		changes.addButton(new ChangeButton(ChangeIcons.V23_ARROWS, "[改动]抗性与伤害分类",
			"\n伤害与抗性分类更加清晰，不同单位的抗性有些许差异，赋予英雄不同的初始抗性。"));
		changes.addButton(new ChangeButton(ChangeIcons.V030_MAGE_CLOTH, "[改动]法杖回收",
			"\n现在需要至少施法一次才可进行回收。"));
		changes.addButton(new ChangeButton(ChangeIcons.V081_MISC, "[改动]杂项改动",
			"\n-金属架构概率穿过投射物。\n-珠宝替换概率调整为20%。\n-添加了扭曲现实的视觉效果。\n-水晶门采用渐隐的方式显示。"
			+ "\n-调整了部分矿洞区域的地形布局。"
		));
		changes.addButton(new ChangeButton(ChangeIcons.V061_BUGFIX, "[改动]bug修复",
			"\n-修复水面无法淹没陷阱的问题。"));
	}

	public static void add_v0_2_1_Changes(ArrayList<ChangeInfo> changeInfos) {
		ChangeInfo changes = new ChangeInfo("v0.2.1", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("新内容", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V061_STAIRS, "地形重构",
				"\n-现在地形由基础地格与其内容物构成，所有地形交互直接按来源处理，不再单独一对一映射结果。"
				+ "\n-下水道区域与墙壁出水口相连的水域在被清除后会逐渐恢复。"
				+ "\n-矿洞区域金属架构现在可以自由进入，且会挡住外部的投射物。"
			));
		changes.addButton(new ChangeButton(ChangeIcons.V021_IRON_DOOR, "铁门",
				"\n替换监狱的门为铁门，铁门不会被投射物打开、遮挡视野、阻断气体。"));
		changes.addButton(new ChangeButton(ChangeIcons.V021_SKELETON_REMAINS, "骷髅遗骸",
				"\n新增骷髅遗骸怪，偶尔会替换普通的遗骸。"));
		changes.addButton(new ChangeButton(ChangeIcons.V021_PRISON_STATUE, "监狱地图改造",
				"\n重构监狱区域的地图生成逻辑。"));
		changes.addButton(new ChangeButton(ChangeIcons.V021_MAGICSPEAR, "新武器",
				"\n-新增二阶投掷武器爆破，爆破造成魔法伤害，会将周围单位击飞。\n-新增三阶投掷武器魔法长枪，魔法长枪造成魔法伤害，无限耐久，但只要未命中就会消失。"
				+ "\n-新增四阶投掷武器落霄，落霄造成雷属性伤害，攻击沿途的所有单位。\n-新增五阶投掷武器阳炎标枪，阳炎标枪造成火焰伤害，点燃沿途所有物品，只要该武器仍然卡在单位身上就会陷入永久燃烧。"
				+ "\n-三阶魔法投掷武器最早出现在第二区域，四阶及五阶魔法投掷武器最早出现在第三区域。"
				+ "\n-新增五阶武器斩龙，根据使用者的受伤程度提高伤害下限，替换巨剑。"));
		changes.addButton(new ChangeButton(ChangeIcons.V22_KATANA, "剑气",
				"\n-移除武技弓步刺，新增武技剑气，剑气可对非相邻的单位使出，能够触发武器附魔，对相邻单位使出则只造成一次普通伤害。"
				+ "\n-符合条件的刀剑类武器指定范围外目标时也能够使用剑气，但只会造成普通攻击伤害。"));
		changes.addButton(new ChangeButton(ChangeIcons.V021_KEEN_HEARING, "新天赋与成就",
				"\n-天赋敏锐听觉：感知周围非睡眠怪物的声音。\n-天赋恃强凌弱：对孤立的敌人造成额外伤害，反之降低伤害。\n-成就财货两空：没能追上偷走物品的水晶宝箱怪。"));
		changes.addButton(new ChangeButton(ChangeIcons.V021_INFINITY_DART, "新附魔",
				"\n-忠诚：你的投掷武器会在命中后的下一回合返回你的手中。\n-无限：你的投掷武器永远不会减少。\n-神勇：生命值越低，持有该附魔的武器造成的伤害越高。"));


		changes = new ChangeInfo("增强", false, null);
		changes.hardlight(CharSprite.POSITIVE);
		changeInfos.add(changes);
		
		changes.addButton(new ChangeButton(ChangeIcons.V062_ROGUE_HEROARM, "疾行者",
				"\n-灵猴之护改为被动收益。\n-飞速投掷现在绑定移动速度，根据移动速度造成额外伤害。"));
		changes.addButton(new ChangeButton(ChangeIcons.V073_TOMAHAWK, "飞斧",
				"\n流血伤害调整为6-9，成长为1-3。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_WAND_OF_PETRIFICATION, "石化法杖",
				"\nBOSS属性敌人不再免疫石化效果，但受到任何伤害都会清空石化状态。"));
		changes.addButton(new ChangeButton(ChangeIcons.PD_EYE, "邪眼",
				"\n邪眼的蓄力攻击会无视可破坏地形。"));
		changes.addButton(new ChangeButton(ChangeIcons.V011_ANKH, "重生十字架",
				"\n遗物状态下不再限制物品的获取与使用。"));
		changes.addButton(new ChangeButton(ChangeIcons.V074_MAIL_ANTIMAGIC, "刻印与附魔",
				"\n-磐岩：护甲的防御成长提高一阶，且额外获得一级护甲强化的防御收益，但会使穿戴者的闪避降低50%。"
				+ "\n-敌法：护甲和抵御物理伤害一样抵御法术伤害。\n-招架附魔获得的护盾不再消失且可叠加。"));

		changes = new ChangeInfo("改动", false, null);
		changes.hardlight(CharSprite.WARNING);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V20_DUELIST_HEROARM, "勇士",
				"\n上调复合损伤基础数值，削减数值上限。现在会根据攻速差进行补偿，攻速差越大补偿越高，而非无条件使用副武器进行完整追击。"));
		changes.addButton(new ChangeButton(ChangeIcons.V023_HOURGLASS, "时停",
				"\n伤害性动作不再打断时间停止类效果。"));
		changes.addButton(new ChangeButton(ChangeIcons.V064_CHALLENGES, "集群智能",
				"\n集群智能调整，现在集群智能只会在首次发现敌方单位时触发，且非怪物发出的声音会让怪物前往声源检查。"));
		changes.addButton(new ChangeButton(ChangeIcons.V021_INFINITY_DART, "近战武器与投掷武器附魔池独立",
				"\n-近战武器仍拥有所有附魔。\n-投掷武器现在不在会获得招架、血饮附魔，同时新增忠诚，无限附魔。"));
		changes.addButton(new ChangeButton(ChangeIcons.V060_TORCH, "火把",
				"\n火把不再一次性消耗，可以随时点燃熄灭，但熄灭后再次点燃会额外消耗5回合发光时间。"));
		changes.addButton(new ChangeButton(ChangeIcons.V021_MAGICAL_CATALYST, "炼金饰品",
				"\n-现在所有的炼金饰品在升级时消耗的能量均一致。\n-以往消耗更多的饰品被划分为了罕见饰品，出现的概率更低。\n-苔藓丛簇生成的流水或草木氛围等概率出现，草木层露珠掉落概率不再减半。"));
		changes.addButton(new ChangeButton(ChangeIcons.V081_MISC, "杂项改动",
				"\n-取消强制新手流程，首次开局即可自由选择英雄与挑战，无需先进入地牢取得手册。"
				+ "\n-随机模式不再要求通关，首次开局即可设置随机天赋与随机挑战。"
				+ "\n-踩到隐藏楼层入口时始终显示回响提示，不再要求关闭音效或将音效音量设为零。"
				+ "\n-投矛类武器现在会对食人鱼造成额外伤害。"
				+ "\n-移除了中文与英文以外的不支持语言。\n-首次看见超级隐藏房入口时放下的炸弹为点燃状态。\n-打破任何木桶都有概率生成一只寄居蟹。"
				+ "\n-重新加入英雄殿堂。\n-移除法杖隐藏房内石化法杖的50%生成权重，现在为随机法杖。\n-现在可以在英雄详情界面直接查看当前获得的分数。"
			));
		changes.addButton(new ChangeButton(ChangeIcons.V061_BUGFIX, "bug修复",
				"\n-修复带有余烬的特殊地砖可以长草的问题。"
				+ "\n-修复宝库Boss房内无圆点地砖被草覆盖后变成普通地板的问题。"
				+ "\n-修复击败Boss后解锁的宝库门在开启时显示普通地砖、门顶部仍有残留的问题。"
			));

		changes = new ChangeInfo("削弱", false, null);
		changes.hardlight(CharSprite.NEGATIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V080_NECROMANCER, "死灵法师",
				"\n-为补偿不遮挡视野的铁门，死灵法师的骷髅在不可达位置上时不再被重复召唤。\n-为补偿额外视野，死灵法师传送骷髅依旧受到召唤距离的限制。"));
		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "角斗士",
				"\n每损失40%生命免费触发一次护盾下调为60%。"));
	}

	public static void add_v0_2_0_Changes(ArrayList<ChangeInfo> changeInfos) {
		ChangeInfo changes = new ChangeInfo("v0.2.0", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("新内容", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V020_VAULT_TOKENS_DOOR, "环境交互",
				"\n-新增一种透明渐隐类型的魔法门。\n-木桶，岩石瓦砾现在能被直接摧毁。\n-雕像现在能被爆炸摧毁。\n-地毯现在能被解离射线，爆炸摧毁。\n-监狱铁笼与钢铁架构现在会导电。"));
		changes.addButton(new ChangeButton(ChangeIcons.V020_STAIR, "新隐藏类型",
				"\n-新增隐藏楼层。隐藏楼层不会被探地效果所揭示，只有经过隐藏楼层的入口时，会发出特殊的声音暗示，摧毁入口的表面即可打开隐藏的入口。"
				+ "\n-新增超级隐藏房。超级隐藏房不会生成常规的门，它的墙面与普通的墙壁别无二致，但可被爆炸、冲击所摧毁。首次看见超级隐藏房的入口时，会生成一枚炸弹告知其存在。超级隐藏房可以生成在任何位置，即便是走廊，处于第一层。"
				+ "\n-这两种特殊隐藏不计入探索分数。"
			));
		changes.addButton(new ChangeButton(ChangeIcons.V020_COLLAPSE_WALL, "塌方",
				"\n-矿洞新增不稳定塌方区域，区域内无任何支撑物时会导致整片区域塌方，活埋区域内的所有单位。\n-矿洞区域不同房间之间的墙壁若小于2格宽度，则会生成为可摧毁的松动墙壁。\n-玩家处于塌方格时状态栏会显示特殊的标志符"));
		changes.addButton(new ChangeButton(ChangeIcons.V061_BADGE, "新徽章",
				"\n-混沌终局！：在开启所有挑战，且所有选择全随机的的情况下通关随机模式。\n-不堪一击：摧毁一个石化雕像。\n-夺命一击：在不触发光耀之拳或暗影之拳闪现的情况下击杀其中之一。"
				+ "\n-倒戈：死于友方单位。\n-速通玩家：在8000回合内通关。\n-绝食：不食用任何食物的情况下通关。\n-孱弱之躯：通关时基础力量为10。\n-炼金麻瓜：通关时没有炼制任何物品。"
				+ "\n-一无所长：通关时没有投入任何天赋点数。\n-天启之人：投入至少37点天赋点数。\n-这次一定！：持有死于最终boss的英雄遗物击败最终boss。\n-宝库突袭特殊结局徽章"
			));
		changes.addButton(new ChangeButton(ChangeIcons.V020_RUBY, "宝石",
				"\n新增宝石类财宝，偶尔替换金币奖励出现，卖出获得金币。"));
		changes.addButton(new ChangeButton(ChangeIcons.V020_BLINDING_CRYSTAL, "新炼金产物",
				"\n-致盲结晶：给予强制失明。\n-聆犀秘药：给予长时间的敏锐听觉，感知周围怪物的位置与移动。"));
		changes.addButton(new ChangeButton(ChangeIcons.V33_IMP, "宝库突袭",
				"\n重构四区小恶魔任务。新任务中玩家需直接迎战三元素BOSS，巨型元素的AI调整，现在更加智能。首次引入多BOSS战。"));
		
		changes = new ChangeInfo("改动", false, null);
		changes.hardlight(CharSprite.WARNING);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V010_ESCAPE_PLAN, "天赋相关",
				"\n-现在逃脱计划触发后会直接选中交换的单位。\n-现在启用多重存在会每100回合尝试在英雄周围生成一个镜像。"
				+ "\n-振奋一餐进食不消耗回合。\n-新天赋敏锐听觉，能够听到周围3/4格范围内所有单位移动的声音。\n-增强了一些被其他职业获取效果不同的天赋。"
			));
		changes.addButton(new ChangeButton(ChangeIcons.V33_RANDOMIZE,"随机模式",
				"\n随机一切！"));
		changes.addButton(new ChangeButton(ChangeIcons.V064_CHALLENGES, "集群智能",
				"\n集群智能重做，现在集群智能只会由第一位发现敌对单位的怪物触发，只有脱离所有怪物的视野后才会再次触发集群。"));
		changes.addButton(new ChangeButton(ChangeIcons.V062_ROGUE_CLOTH,"搜索范围",
				"\n现在盗贼初始搜索范围与其他英雄相同，补偿此前提升的更高概率发现地牢的秘密，广域搜索天赋增加的搜索范围调整为+1时为5*5，+2时为7*7。"));	
		changes.addButton(new ChangeButton(ChangeIcons.V020_WAVE, "水面感知",
				"\n感知优化，现在使用宝库内的感知怪物方式。"));
		changes.addButton(new ChangeButton(ChangeIcons.V071_SHURIKEN, "投掷武器",
				"\n-手里剑在移动后即可免费掷出。\n-投掷武器只要投出即消耗攻击回合。"));
		changes.addButton(new ChangeButton(ChangeIcons.V074_WARDING, "哨位法杖",
				"\n哨位现在会优先攻击玩家攻击的目标。"));
		changes.addButton(new ChangeButton(ChangeIcons.V061_BUGFIX,"bug修复",
				"\n-修复了20层可破坏地形被破坏后仍使用原有的连续绘制导致的贴图错误问题。\n-修复了20层贴图缓存未释放导致背景出现贴图的问题。\n-修复了魔能超载无法超额使用暗影斗篷的问题。"
				+ "\n-修复了宝库入口的光源更新顺序导致的特效错误问题。\n-修复了其他端塌方闪退的问题。\n-修复了解离射线无法穿透蜘蛛网、长度提前截断与伤害丢失的问题。"
			));
		

		changes = new ChangeInfo("增强", false, null);
		changes.hardlight(CharSprite.POSITIVE);
		changeInfos.add(changes);
		
		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "狂战士",
				"\n现在怒气值按实际造成的伤害结算。"));
		changes.addButton(new ChangeButton(ChangeIcons.V071_HUNTRESS_HEROARM, "守望者",
				"\n-守望者在开启荒芜之地挑战下仍可消耗种子手动种植催生出高草。\n-守望者只需要进入草地即可刷新树肤韧甲，且数值上调33%。"));
		changes.addButton(new ChangeButton(ChangeIcons.V20_DUELIST_HEROARM, "武僧",
				"\n阴阳调和返还的内力上升至10%/20%/30%。"));
		changes.addButton(new ChangeButton(ChangeIcons.V061_SPELLBOOK, "无序魔典",
				"\n阅读无序魔典可以触发天赋效果。"));

		changes = new ChangeInfo("削弱", false, null);
		changes.hardlight(CharSprite.NEGATIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V21_SHOPKEEPER, "订购",
				"\n现在商店提供随机六种物资的订购服务，而非所有已鉴定物资，且不可重复订购。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_WAND_OF_PETRIFICATION, "石化法杖",
				"\n现在石化法杖仅可对生物使用。"));
		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "角斗士",
				"\n角斗士的撞击与横扫互换位置。"));
		}


	public static void add_02_ImportantChanges(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("重要改动", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V23_ARROWS, "基础属性调整",
				"\n只有女猎手使用投掷武器享有额外的精准加成，其他角色使用投掷武器不再享有额外的精准加成。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_FLUORESCENT_MOSS, "双向环境感知",
				"\n环境光真正提供照明，不论是英雄还是敌人都享有光源的视野。开启挑战下，怪物同样享有听觉能力。"));
		changes.addButton(new ChangeButton(ChangeIcons.V020_BUCKET, "环境交互",
				"\n-现在地图中的元素接入了响应系统，会响应特定的动作，新增了一种特殊的木桶，其中装有随机的宝物。\n-矿洞地形改造，在矿洞中薄弱的墙壁可以被直接摧毁，失去支撑会引其塌方。"));
		changes.addButton(new ChangeButton(ChangeIcons.V021_PRISON_STATUE, "监狱地图改造",
				"\n重构监狱区域的地图生成逻辑。"));
		changes.addButton(new ChangeButton(ChangeIcons.V33_IMP, "宝库突袭",
				"\n重构四区小恶魔任务。新任务中玩家需直接迎战三元素BOSS，巨型元素的AI调整，现在更加智能。首次引入多BOSS战。"));
	}

	public static void add_v0_1_3_Changes(ArrayList<ChangeInfo> changeInfos) {
		ChangeInfo changes = new ChangeInfo("v0.1.3", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("改动", false, null);
		changes.hardlight(CharSprite.WARNING);
		changeInfos.add(changes);
		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "肉弹冲击",
				"\n肉弹冲击调整为造成护盾伤害，而非护甲。"));
		changes.addButton(new ChangeButton(ChangeIcons.V061_BUGFIX,"bug修复",
				"\n-修复了老魔杖反复灌注复制充能的问题。"));

		changes = new ChangeInfo("削弱", false, null);
		changes.hardlight(CharSprite.NEGATIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "角斗士",
				"\n-现在角斗士的护盾存储存在上限。\n-连战热忱改为养精蓄锐，用以提升护盾存储的上限。"));
		changes.addButton(new ChangeButton(ChangeIcons.V21_SHOPKEEPER, "订购",
				"\n现在商店不再提供所有武器的订购，而是随机选择三种武器。"));
		changes.addButton(new ChangeButton(ChangeIcons.V073_DART, "投掷武器削弱",
				"\n现在投掷武器不再提供额外的精准。"));
		}

	public static void add_v0_1_2_Changes(ArrayList<ChangeInfo> changeInfos) {
		ChangeInfo changes = new ChangeInfo("v0.1.2", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("新内容", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V062_GOLD_CHEST, "打开你的宝箱！",
				"\n-现在开启宝箱后不会立刻将物品生成在地上，宝箱将作为一个独立的容器盛放物品，可以迅速放入与取出。\n-隐身状态下可以直接打开宝箱怪而不惊醒它，但如果打开过程中惊动了宝箱怪，依旧会被偷袭。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_TORTURE, "拷问官",
				"\n新增监狱守卫稀有变种拷问官，他会强制拉扯视野内的敌人，一旦被它缠上就难以逃脱。"));

		changes = new ChangeInfo("改动", false, null);
		changes.hardlight(CharSprite.WARNING);
		changeInfos.add(changes);
		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "角斗士",
				"\n角斗士的战士护盾消失时可以无损存储。"));
		changes.addButton(new ChangeButton(ChangeIcons.V20_DUELIST_CLOTH,"决斗家调整",
				"\n-现在强健一餐会回复武技充能，而非提供武器伤害。\n-专注一餐改为概率提供凝神。\n-武器充能改为武技击杀敌人时回复一定量的武技充能。"
				+ "\n-复合损伤改为增加追击的伤害，而非处决。\n-调整武僧空振，以适配无武器栏。\n-阴阳调和改为直接返还消耗。"
			));
		changes.addButton(new ChangeButton(ChangeIcons.V080_DM300,"落石逻辑修改",
				"\n现在DM300与矿洞豺狼任务中的落石不会选中不可达格，除非玩家的位置非常糟糕。"));
		changes.addButton(new ChangeButton(ChangeIcons.V061_BUGFIX,"bug修复",
				"\n-液火药剂不能点着在水边的障碍的问题。\n-战士在未启用刻印转移时使用奥数刻笔会丢失附魔的问题。\n-狂战士进入宝库时丢失怒气与转职，需重进加载的问题。"
				+ "\n-天赋扭曲现实在结算页仍调用选择界面导致卡住的问题。\n-ios端使用重生十字架复活时闪退回到死亡前的问题。\n-商店可以订购升级卷轴与力量药剂的问题。"
			));

		changes = new ChangeInfo("增强", false, null);
		changes.hardlight(CharSprite.POSITIVE);
		changeInfos.add(changes);
		
		changes.addButton(new ChangeButton(ChangeIcons.V030_MAGE_CLOTH, "法杖回收",
				"\n现在在满级下可以无限次数回收。"));
		changes.addButton(new ChangeButton(ChangeIcons.V064_CHALLENGES, "隐蔽设计",
				"\n挑战老旧设计更改为隐蔽设计，英雄不再被动发现隐藏陷阱，总可见陷阱数不再增加"));

		changes = new ChangeInfo("削弱", false, null);
		changes.hardlight(CharSprite.NEGATIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "狂战士",
				"\n-削弱了狂战士在狂暴状态下的移速加成，降低了愤怒状态下的伤害倍率。\n-下调了怒气导魔的强度倍率。"));
		changes.addButton(new ChangeButton(ChangeIcons.V064_CHALLENGES, "荒芜之地",
				"\n现在荒芜之地不会移除自然生成的无种子植物，且开启荒芜之地后再生法杖不会再生成黄金莲以外的植物。"));
	}

	public static void add_v0_1_1_Changes(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("v0.1.1", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("新内容", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V21_SHOPKEEPER, "订购",
				"\n新增商店订购功能，现在可以在商店处订购额外的物资。订购的物资没有全部购买，或是使用其他方法取得订购物品，在清空订购物品后会触发特殊对话并取消下一次的订购。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_VOID_WALKER, "公共天赋",
				"\n新增公共天赋池，使用蜕变密卷时额外抽取两个属于公共天赋池的天赋。\n-振奋一餐：进食冻结周围时间。\n-多重存在：操纵镜像的行为，并获得它们的视野。"
				+ "\n-逃脱计划：可以与一名敌人互换位置。\n-虚空行者：暂时不掉下悬崖。\n-魔能超载：无视充能限制使用法杖神器。\n-野蛮寄生：种子可以在生物上发芽生效。"
				+ "\n-扭曲现实：唯心的改写现实，交换两种药剂或卷轴的效果。\n-交叉火力：大幅增加其余单位对敌方的伤害。\n-隐藏技：处决敌人。\n-火力倾泻：法杖与投掷武器不消耗时间。"
			));
		changes.addButton(new ChangeButton(ChangeIcons.V064_CHALLENGES, "新挑战",
				"\n新增一个陷阱相关挑战，自然生成的陷阱数量翻倍，半数隐藏陷阱只会在第二次触发时触发，探明后则会正常触发。"));
		changes.addButton(new ChangeButton(ChangeIcons.V050_STAIRS, "隐藏房间",
				"\n新增一个隐藏房间类型，里面会固定刷新一把高品质法杖，目前为体验石化法杖，只有一半权重为其他法杖，后续逐步取消优先。"));


		changes = new ChangeInfo("改动", false, null);
		changes.hardlight(CharSprite.WARNING);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V080_GUARD,"怪物掉落调整",
				"\n现在虚空锁链由监狱守卫掉落，神偷袖章由疯狂小偷及其变种掉落，这两种神器现在不会出现在普通神器池。"));
		changes.addButton(new ChangeButton(ChangeIcons.V070_TOOLKIT,"实验性炼金调整",
				"\n现在在实验性炼金下成功炼制配方后可在炼金中按配方炼制。"));
		changes.addButton(new ChangeButton(ChangeIcons.V033_PLAYGAMES,"镜像行为",
				"\n现在镜像会跟随英雄，而不是随机闲逛。"));

		changes = new ChangeInfo("增强", false, null);
		changes.hardlight(CharSprite.POSITIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "狂战士",
				"\n降低了狂战士的怒气惩罚，提高了理智状态下的收益。现在狂战士的怒气在愤怒状态下不再自然削减，并且采用固定的五回合衰减1%。"));	
		changes.addButton(new ChangeButton(ChangeIcons.PD_GHOST, "幽妹调整",
				"\n现在幽妹可以和英雄一样无视限制穿戴任何非特殊装备，并且可以转移玩家已穿戴的诅咒装备。驱邪会一次性驱除幽妹的所有诅咒。"));	

		changes = new ChangeInfo("削弱", false, null);
		changes.hardlight(CharSprite.NEGATIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "战士转职",
				"\n削弱了角斗士纹章的特殊能力，现在和狂战士一样需要损失百分比最大生命值触发；下调了狂战士的攻击倍率。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_MEDUSA_EYE, "蛇发邪眼",
				"\n石化进度从33%下调为25%，现在在玩家视角不会被两回合击杀。"));
	}


	public static void add_v0_1_0_Changes(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("v0.1.0", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("新内容", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "战士转职重做",
				"\n现在战士转职后会破损纹章会修复为完整纹章，根据转职获得不同的效果。现在角斗士更专注于战斗技巧与抵御伤害，狂战士则更专注于进攻及怒气控制，预期强度会过高。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_WAND_OF_PETRIFICATION, "石化法杖",
				"\n新增石化法杖，发射石化光线使敌人石化为雕像，雕像可以阻挡敌人，但可被摧毁。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_MEDUSA_EYE, "蛇发邪眼",
				"\n新增邪眼稀有变种，蛇发邪眼会给予玩家不可逆的负面效果，_极度危险_。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_DUNGEON_BLUEPRINT, "地牢蓝图",
				"\n新增探地卷轴变种，探地卷轴有极低的概率生成为魔法地图或地牢蓝图，这两者都拥有强大的效果。"));

		changes = new ChangeInfo("改动", false, null);
		changes.hardlight(CharSprite.WARNING);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V20_DUELIST_CLOTH,"决斗家调整",
				"\n现在决斗家初始双持独特的刺剑与破损的短剑，转职成勇士后会获得二连击，转职成武僧则会失去所有武器栏，并获得一个额外的饰品栏。"));
		changes.addButton(new ChangeButton(ChangeIcons.V010_HOLD_FAST,"天赋调整",
				"\n不动如山与液蕴意志天赋互换位置。现在不动如山会在战士进行攻击后触发，不仅仅是原地等待一回合触发；液蕴意志改为液蕴复苏，使战士回血而非获得护盾。"));
		changes.addButton(new ChangeButton(ChangeIcons.V081_DISPLAY_VERT,"界面回调",
				"\n使用早期的像素风标题与boss击杀。"));		
		changes.addButton(new ChangeButton(ChangeIcons.V075_TENGU,"BOSS调整",
				"\n现在天狗与矮人国王会额外掉落一张蜕变密卷。"));

		changes = new ChangeInfo("增强", false, null);
		changes.hardlight(CharSprite.POSITIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V010_GLADIATOR,"角斗士",
				"\n角斗士的二连击现在会造成伤害，且战技强化移除了连击数需求。"));
		changes.addButton(new ChangeButton(ChangeIcons.V30_SHARED_UPGRADES,"联动升级",
				"\n联动升级无上限等级限制，且现在按投掷武器的阶数提供增幅，每阶提供2.5%/5%/7.5%伤害，每级提供倍数伤害。"));

		changes = new ChangeInfo("削弱", false, null);
		changes.hardlight(CharSprite.NEGATIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_CLOTH, "战士",
				"\n只有战士削弱了你才知道你玩的是破碎地牢。"));


	}

	public static void add_01_done(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("2026-9-28完结", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);
	}


	public static void add_01_ImportantChanges(ArrayList<ChangeInfo> changeInfos) {

		ChangeInfo changes = new ChangeInfo("重要改动", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V23_ARROWS, "基础属性调整",
				"\n现在所有角色的基础属性做出了区分。\n\n-战士拥有更快的生命回复速度。\n\n-法师拥有更快的法杖充能速度，不仅限于魔杖，但神器充能速度下降。"
				+ "\n\n-盗贼更加耐饿，且更容易发现地牢的秘密，但法杖充能速度下降。\n\n-女猎手更难以被怪物发现。\n\n-决斗家可以双持武器。\n\n-牧师拥有更快的神器充能速度，但受到的伤害更多。"
			));
		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_HEROARM, "战士转职重做",
				"\n战士转职后会破损纹章会修复为完整纹章，根据转职获得不同的效果。角斗士更专注于战斗技巧与抵御伤害，狂战士则更专注于进攻及怒气控制。"));	
		changes.addButton(new ChangeButton(ChangeIcons.V010_FLUORESCENT_MOSS, "环境",
				"\n现在灯火、地面的发光苔藓与火焰会照亮周围的环境，怪物在水面上移动时更容易被玩家发现，火焰会使水蒸发。"));
		changes.addButton(new ChangeButton(ChangeIcons.V070_ALCHEMY_POT, "实验性炼金",
				"\n新增实验性炼金，可以在未鉴定的情况下定向炼金，增加了一部分只能在实验性炼金中获得的物品。"));

	}

	public static void addDevelopmentPreview(ArrayList<ChangeInfo> changeInfos) {
		ChangeInfo changes = new ChangeInfo("独立页面", true, "");
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes = new ChangeInfo("新内容", false, null);
		changes.hardlight(Window.TITLE_COLOR);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V40_CHANGES, "独立更新日志",
				"\n新增更新日志，独立于原版更新记录。"));

		changes = new ChangeInfo("削弱", false, null);
		changes.hardlight(CharSprite.NEGATIVE);
		changeInfos.add(changes);

		changes.addButton(new ChangeButton(ChangeIcons.V035_WARRIOR_CLOTH, "战士的立绘太强大了",
				"\n将战士的立绘，武器和纹章回退到了早期版本。"));

	}
}
