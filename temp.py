import mcschematic
schem = mcschematic.MCSchematic()

BLOCK_SET:str = "minecraft:stone"
BLOCK_CLEAR:str = "minecraft:glass"

with open("MineFunkCode.ini") as f:
  lines = f.readlines()

t = 0
oneJump = 0
side = 0
for jj in range(16):
  h = 0
  jump = 0
  for j, line in enumerate(lines[t:t + 64]):
    line = line.replace(" ", "").strip()
    for i, number in enumerate(line):
      cord = (h + side, -(2 * i + 1), -(j * 2 + jump) - oneJump)
      if number == '1':
        block = BLOCK_SET
      else:
        block = BLOCK_CLEAR
      schem.setBlock(cord, block)
    if j % 32 == 15:
      jump += 3
    elif j % 32 == 31:
      h += 2
      jump -= 67
  t += 64
  if oneJump == 0:
    oneJump = 1
  else:
    oneJump = 0
  side += 9


schem.save("C:\\Users\\melvi\\AppData\\Roaming\\PrismLauncher\\instances\\RedstoneCom\\minecraft\\schematics", "mineFunkSchem", mcschematic.Version.JE_1_20_4)