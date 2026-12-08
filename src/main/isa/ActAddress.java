package main.isa;

public enum ActAddress {
  GET_PIXEL_VALUE   (Direction.READ),
  RANDOM_NUMBER_1   (Direction.READ),
  RANDOM_NUMBER_2   (Direction.READ),
  RANDOM_NUMBER_3   (Direction.READ),
  RANDOM_NUMBER_4   (Direction.READ),
  GET_CONTROLLER_1  (Direction.READ),
  GET_CONTROLLER_2  (Direction.READ),
  GET_CONTROLLER_3  (Direction.READ),
  SAVE_PIXEL_VALUE  (Direction.WRITE),
  CLEAR_T_SCREEN    (Direction.WRITE),
  CLEAR_T_BUFFER    (Direction.WRITE),
  PUSH_T_BUFFER     (Direction.WRITE),
  DRAW_CHAR_ON_ALL  (Direction.WRITE),
  DRAW_CHAR         (Direction.WRITE),
  SET_CHAR_POS      (Direction.WRITE),
  SET_CHAR_VALUE    (Direction.WRITE),
  SET_ALL_SCREEN    (Direction.WRITE),
  SET_ALL_BUFFER    (Direction.WRITE),
  CLEAR_P_SCREEN    (Direction.WRITE),
  CLEAR_P_BUFFER    (Direction.WRITE),
  PUSH_P_BUFFER     (Direction.WRITE),
  SWITCH_PIXEL      (Direction.WRITE),
  CLEAR_PIXEL       (Direction.WRITE),
  SET_PIXEL         (Direction.WRITE),
  X_CORD            (Direction.WRITE),
  Y_CORD            (Direction.WRITE);

  public enum Direction {
    READ,
    WRITE
  }

  private final Direction direction;

  ActAddress(Direction direction) {
    this.direction = direction;
  }

  public Direction getDirection() {
    return direction;
  }
}
