package main;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

import funkycomponents.FunkyError;
import main.isa.ActAddressTable;
import main.isa.TextCharacterSet;

public class ComputerMain {

  // TODO: a icon that shows if the new file is not saved (Assembled) that way one know if the change is made or not

  // TODO: Make the infopanel look good

  // TODO: Time it took to execute

  // TODO? SHOULD I HAVE A HIGHLIGHTER
  // yes but when text is changed it should not exist
 

  //! TDODODODODODD!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! MUZXES AND STUFF IN MINECRAFT COM AS IT CAN LAG IF NOT. THIS IS BECUSE OF ACTR AND MEM

  // TODO Assemlber should be able to defines char and bool


  // - FileSaveDialog needs mayor rework and improvemnts as right now its useless
  // - ResetUtil needs to be implemeneted where all clases that reset something should call that one instaed
  // - Clock in ButtonPanel should be private
  // - FunkyMenu should need an overhall as buttons looks weird
  // - ControllerPanel needs to look better
  // - Cheack actual minecraft computer to see how it works so Runner can be fixed (stack)
  // - Fix so that lables cant be the same as definitions and add more restriction





// is there a rule or way for sorting imports???????????????????????


  // ===== Important Values =====
    public static String textInTextArea = "";

    public static String machineCode = "";

    public static ArrayList<Integer> highLigter = new ArrayList<>();  //! Not implemented

  public static void main(String[] args) {
    Path addressPath = Path.of(System.getProperty("funky.actAddresses", "config/ReadWriteAdresses.txt"));
    Path characterRomPath = Path.of(System.getProperty("funky.characterRom", "config/simulated_character_ROM.txt"));
    try {
      ActAddressTable addresses = ActAddressTable.load(addressPath);
      TextCharacterSet characters = TextCharacterSet.load(characterRomPath);
      new WindowFrame(addresses, characters);
    } catch (IOException e) {
      new FunkyError("Startup error." + e.getMessage());
    }
  }  
}

//javac -d bin -cp bin (Get-ChildItem -Path funkyComponents, main, config, util -Include *.java -Recurse | % FullName)
//java -cp bin main.ComputerMain