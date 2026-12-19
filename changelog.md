------------------------------------------------------
Version 26.4-r1
------------------------------------------------------
- update to 26.4

------------------------------------------------------
Version 26.3-r2
------------------------------------------------------
- fix crash with null FoodProperties (fixes https://github.com/MoriyaShiine/hearty-meals/issues/16)

------------------------------------------------------
Version 26.3-r1
------------------------------------------------------
- update to 26.3

------------------------------------------------------
Version 26.2-r5
------------------------------------------------------
- high saturation food no longer has ridiculously fast heal times
- the unique ingredient bonus now applies to nutrition instead of saturation
- farmer's delight nourishment no longer allows you to eat at any time

------------------------------------------------------
Version 26.2-r4
------------------------------------------------------
- regenerationTimeMultiplier can now go down to 0
  - the final ticks per heal value is however capped at 1 tick to avoid crashes

------------------------------------------------------
Version 26.2-r3
------------------------------------------------------
- use new strawberrylib food events

------------------------------------------------------
Version 26.2-r2
------------------------------------------------------
- compile against latest strawberrylib
- merge https://github.com/MoriyaShiine/hearty-meals/pull/15

------------------------------------------------------
Version 26.1-r2
------------------------------------------------------
- compile against latest strawberrylib
- merge https://github.com/MoriyaShiine/hearty-meals/pull/15

------------------------------------------------------
Version 26.2-r1
------------------------------------------------------
- update to 26.2

------------------------------------------------------
Version 26.1-r1
------------------------------------------------------
- update to 26.1

------------------------------------------------------
Version 1.21.11-r2
------------------------------------------------------
- update embedded midnightlib to avoid crashing when another mod doesn't have an updated version

------------------------------------------------------
Version 1.21.11-r1
------------------------------------------------------
- update to 1.21.11

------------------------------------------------------
Version 1.21.10-r2
------------------------------------------------------
- fix https://github.com/MoriyaShiine/hearty-meals/issues/13

------------------------------------------------------
Version 1.21.10-r1
------------------------------------------------------
- update to 1.21.10

------------------------------------------------------
Version 1.21.9-r1
------------------------------------------------------
- update to 1.21.9

------------------------------------------------------
Version 1.21.6-r2
------------------------------------------------------
- slightly delay resetting food level to give other mods a chance to run hunger logic before hearty meals does

------------------------------------------------------
Version 1.21.6-r1
------------------------------------------------------
- update to 1.21.6

------------------------------------------------------
Version 1.21.5-r3
------------------------------------------------------
- add health gain multiplier and regeneration time multiplier configs
  - fixes https://github.com/MoriyaShiine/hearty-meals/issues/10
- merge https://github.com/MoriyaShiine/hearty-meals/pull/11

------------------------------------------------------
Version 1.21.5-r2
------------------------------------------------------
- health gain transparency is no longer dependent on frame rate

------------------------------------------------------
Version 1.21.5-r1
------------------------------------------------------
- update to 1.21.5
- rebalance food healing
- - calculations for saturation have been adjusted
- - food now has decreased healing time based on how many unique ingredients it has
- campfires now give cozy from farther away if they have a hay bale beneath
- bed healing now activates if you wake up as it becomes day
- fix some config options always being true regardless of value

------------------------------------------------------
Version 1.21.4-r3
------------------------------------------------------
- add mirror armor bar config option to address https://github.com/MoriyaShiine/hearty-meals/issues/8 (disabled by default)

------------------------------------------------------
Version 1.21.4-r2
------------------------------------------------------
- fix https://github.com/MoriyaShiine/hearty-meals/issues/8
- add instant consumption and instant regeneration config options. these are disabled by default

------------------------------------------------------
Version 1.21.4-r1
------------------------------------------------------
- update to 1.21.4

------------------------------------------------------
Version 1.21.2-r1
------------------------------------------------------
- update to 1.21.2

------------------------------------------------------
Version 1.21-r5
------------------------------------------------------
- fix natural regen sync applying to all gamerules
- cake and pie blocks now show how much health they heal

------------------------------------------------------
Version 1.21-r4
------------------------------------------------------
- add allow eating when full config option

------------------------------------------------------
Version 1.21-r3
------------------------------------------------------
- update tag in preparation for enchancement
- re-add farmer's delight compat

------------------------------------------------------
Version 1.21-r2
------------------------------------------------------
- fix https://github.com/MoriyaShiine/hearty-meals/issues/7

------------------------------------------------------
Version 1.21-r1
------------------------------------------------------
- update to 1.21
- merge https://github.com/MoriyaShiine/hearty-meals/pull/2
- merge https://github.com/MoriyaShiine/hearty-meals/pull/3
- merge https://github.com/MoriyaShiine/hearty-meals/pull/4

------------------------------------------------------
Version 1.20.6-r3
------------------------------------------------------
- localize increased_saturation item tag

------------------------------------------------------
Version 1.20.6-r2
------------------------------------------------------
- fix packets kicking players on dedicated servers

------------------------------------------------------
Version 1.20.6-r1
------------------------------------------------------
- update to 1.20.6
