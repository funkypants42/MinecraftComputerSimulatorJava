package main;

import java.util.ArrayList;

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








  // ===== Important Values =====
    public static String textInTextArea = "";

    public static String machineCode = "";

    public static ArrayList<Integer> highLigter = new ArrayList<>();  //! Not implemented

  public static void main(String[] args) {
    // Calls for the windowframe
    new WindowFrame();   
  }  
}

//javac -d bin -cp bin (Get-ChildItem -Path funkyComponents, main, config, util -Include *.java -Recurse | % FullName)
//java -cp bin main.ComputerMain