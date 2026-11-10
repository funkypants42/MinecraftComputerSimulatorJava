package main;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;

import funkycomponents.FunkyError;
import main.isa.ActAddressTable;
import main.isa.TextCharacterSet;

public class ComputerMain {

  // TODO: Make the infopanel look good

  // TODO: Time it took to execute
 

  //! TDODODODODODD!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! MUZXES AND STUFF IN MINECRAFT COM AS IT CAN LAG IF NOT. THIS IS BECUSE OF ACTR AND MEM


  // - FileSaveDialog needs mayor rework and improvemnts as right now its useless
  // - FunkyMenu should need an overhall as buttons looks weird
  // - ControllerPanel needs to look better


  // TODO --- ASSEMBLER ---
    // TODO - Assembler should be able to defines char and bool
    // TODO - Assemblers error handling can be beter (can be done with help from higlighter)
    // TODO - Assembler could use an icon that shows if the new file is not saved (Assembled) that way one know if the change is made or not
    // TODO - Assembler should update its labels and definitions so that lables cant be the same as definitions and add more restrictions

  // TODO --- HIGHLIGHTER ---
    // TODO - Higlighter should be implemented and keep track "where the program is"
    // TODO - Higlighter will also help cleaner error handling in Assembler


  // TODO --- STACK ---
    // TODO - Stack will detect overflow but not fix it, find out how minecraft computer works when overflow
    // TODO - Stack will detect underflow but not fix it, find out how minecraft computer works when underflow
    // TODO - Stack does not look good in InfoPanel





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