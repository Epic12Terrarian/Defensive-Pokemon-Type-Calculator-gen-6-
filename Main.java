import java.util.*;
//import javax.swing.JOptionPane;
class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Hello world!");
    Integer chosen1 = 0;
    Integer chosen2 = 0;
    //String[] types = {"NORMAL", "FIGHTING", "FLYING", "POISON", "GROUND", "ROCK", "BUG", "GHOST", "STEEL", "FIRE", "WATER", "GRASS", "ELECTRIC", "PSYCHIC", "ICE", "DRAGON", "DARK", "FAIRY"};
    double NORMALDMG = 1, FIGHTINGDMG = 1, FLYINGDMG = 1, POISONDMG = 1, GROUNDDMG = 1, ROCKDMG = 1, BUGDMG = 1, GHOSTDMG = 1, STEELDMG = 1, FIREDMG = 1, WATERDMG = 1, GRASSDMG = 1, ELECTRICDMG = 1, PSYCHICDMG = 1, ICEDMG = 1, DRAGONDMG = 1, DARKDMG = 1, FAIRYDMG = 1;
    String pick1 = "???";
    String pick2 = "???";
    /*pick1 = (String) JOptionPane.showInputDialog(
        null,
        "Pick the primary type",
        "Type Calculator",
        JOptionPane.QUESTION_MESSAGE,
        null,
        types,
        types[0]); */
    System.out.print("\033[H\033[2J");
    String UI = "New";
      System.out.println("Do you want the original ui?(y/n)");
      String hello = input.nextLine();
      if (hello.equals("y") || hello.equals("Y")) {
        UI = "Original";
      }
    
    while (chosen1 == 0) {
    System.out.print("\033[H\033[2J");
    System.out.println("NORMAL, FIGHTING, FLYING, POISON, GROUND, ROCK, BUG, GHOST, STEEL, FIRE, WATER, GRASS, ELECTRIC, PSYCHIC, ICE, DRAGON, DARK, FAIRY");
    System.out.println("Choose your first type:");
    pick1 = input.next();
    if (pick1.equals("NORMAL")) {
      chosen1 = 1;
      FIGHTINGDMG = FIGHTINGDMG * 2;
      GHOSTDMG = GHOSTDMG * 0;
    }
    if (pick1.equals("FIGHTING")) {
      chosen1 = 1;
      FLYINGDMG = FLYINGDMG * 2;
      PSYCHICDMG = PSYCHICDMG * 2;
      FAIRYDMG = FAIRYDMG * 2;
      ROCKDMG = ROCKDMG / 2;
      BUGDMG = BUGDMG / 2;
      DARKDMG = DARKDMG / 2;
    }
    if (pick1.equals("FLYING")) {
      chosen1 = 1;
      ROCKDMG *= 2;
      ELECTRICDMG *= 2;
      ICEDMG *= 2;
      FIGHTINGDMG /= 2;
      BUGDMG /= 2;
      GRASSDMG /= 2;
      GROUNDDMG *= 0;
    }
    if (pick1.equals("POISON")) {
      chosen1 = 1;
      GROUNDDMG *= 2;
      PSYCHICDMG *= 2;
      FIGHTINGDMG /= 2;
      POISONDMG /= 2;
      BUGDMG /= 2;
      GRASSDMG /= 2;
      FAIRYDMG /= 2;
    }
    if (pick1.equals("GROUND")) {
      chosen1 = 1;
      WATERDMG *= 2;
      GRASSDMG *= 2;
      ICEDMG *= 2;
      POISONDMG /= 2;
      ROCKDMG /= 2;
      ELECTRICDMG *= 0;
    }
    if (pick1.equals("ROCK")) {
      chosen1 = 1;
      FIGHTINGDMG *= 2;
      GROUNDDMG *= 2;
      STEELDMG *= 2;
      WATERDMG *= 2;
      GRASSDMG *= 2;
      NORMALDMG /= 2;
      FLYINGDMG /= 2;
      POISONDMG /= 2;
      FIREDMG /= 2;
    }
    if (pick1.equals("BUG")) {
      chosen1 = 1;
      FLYINGDMG *= 2;
      ROCKDMG *= 2;
      FIREDMG *= 2;
      FIGHTINGDMG /= 2;
      GROUNDDMG /= 2;
      GRASSDMG /= 2;
    }
    if (pick1.equals("GHOST")) {
      chosen1 = 1;
      GHOSTDMG *= 2;
      DARKDMG *= 2;
      POISONDMG /= 2;
      BUGDMG /= 2;
      NORMALDMG *= 0;
      FIGHTINGDMG *= 0;
    }
    if (pick1.equals("STEEL")) {
      chosen1 = 1;
      FIGHTINGDMG *= 2;
      GROUNDDMG *= 2;
      FIREDMG *= 2;
      NORMALDMG /= 2;
      FLYINGDMG /= 2;
      ROCKDMG /= 2;
      BUGDMG /= 2;
      STEELDMG /= 2;
      GRASSDMG /= 2;
      ICEDMG /= 2;
      PSYCHICDMG /= 2;
      DRAGONDMG /= 2;
      FAIRYDMG /= 2;
      POISONDMG *= 0;
    }
    if (pick1.equals("FIRE")) {
      chosen1 = 1;
      GROUNDDMG *= 2;
      ROCKDMG *= 2;
      WATERDMG *= 2;
      BUGDMG /= 2;
      STEELDMG /= 2;
      FIREDMG /= 2;
      GRASSDMG /= 2;
      ICEDMG /= 2;
      FAIRYDMG /= 2;
    }
    if (pick1.equals("WATER")) {
      chosen1 = 1;
      GRASSDMG *= 2;
      ELECTRICDMG *= 2;
      STEELDMG /= 2;
      FIREDMG /= 2;
      WATERDMG /= 2;
      ICEDMG /= 2;
    }
    if (pick1.equals("GRASS")) {
      chosen1 = 1;
      FLYINGDMG *= 2;
      POISONDMG *= 2;
      BUGDMG *= 2;
      FIREDMG *= 2;
      ICEDMG *= 2;
      GROUNDDMG /= 2;
      WATERDMG /= 2;
      GRASSDMG /= 2;
      ELECTRICDMG /= 2;
    }
    if (pick1.equals("ELECTRIC")) {
      chosen1 = 1;
      GROUNDDMG *= 2;
      FLYINGDMG /= 2;
      STEELDMG /= 2;
      ELECTRICDMG /= 2;
    }
    if (pick1.equals("PSYCHIC")) {
      chosen1 = 1;
      BUGDMG *= 2;
      GHOSTDMG *= 2;
      DARKDMG *= 2;
      FIGHTINGDMG /= 2;
      PSYCHICDMG /= 2;
    }
    if (pick1.equals("ICE")) {
      chosen1 = 1;
      FIGHTINGDMG *= 2;
      ROCKDMG *= 2;
      STEELDMG *= 2;
      FIREDMG *= 2;
      ICEDMG /= 2;
    }
    if (pick1.equals("DRAGON")) {
      chosen1 = 1;
      ICEDMG *= 2;
      DRAGONDMG *= 2;
      FAIRYDMG *= 2;
      FIREDMG /= 2;
      WATERDMG /= 2;
      GRASSDMG /= 2;
      ELECTRICDMG /= 2;
    }
    if (pick1.equals("DARK")) {
      chosen1 = 1;
      FIGHTINGDMG *= 2;
      BUGDMG *= 2;
      FAIRYDMG *= 2;
      GHOSTDMG /= 2;
      DARKDMG /= 2;
      PSYCHICDMG *= 0;
    }
    if (pick1.equals("FAIRY")) {
      chosen1 = 1;
      POISONDMG *= 2;
      STEELDMG *= 2;
      FIGHTINGDMG /= 2;
      BUGDMG /= 2;
      DARKDMG /= 2;
      DRAGONDMG *= 0;
    }
  }
    
    while (chosen2 == 0) {
    System.out.print("\033[H\033[2J");
    System.out.println("NORMAL, FIGHTING, FLYING, POISON, GROUND, ROCK, BUG, GHOST, STEEL, FIRE, WATER, GRASS, ELECTRIC, PSYCHIC, ICE, DRAGON, DARK, FAIRY");
    System.out.println("Choose your second type(or ??? for no second type):");
    pick2 = input.next();
    if (pick2.equals("NORMAL")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      FIGHTINGDMG = FIGHTINGDMG * 2;
      GHOSTDMG = GHOSTDMG * 0;
      }
    }
    if (pick2.equals("FIGHTING")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      FLYINGDMG = FLYINGDMG * 2;
      PSYCHICDMG = PSYCHICDMG * 2;
      FAIRYDMG = FAIRYDMG * 2;
      ROCKDMG = ROCKDMG / 2;
      BUGDMG = BUGDMG / 2;
      DARKDMG = DARKDMG / 2;
      }
    }
    if (pick2.equals("FLYING")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      ROCKDMG *= 2;
      ELECTRICDMG *= 2;
      ICEDMG *= 2;
      FIGHTINGDMG /= 2;
      BUGDMG /= 2;
      GRASSDMG /= 2;
      GROUNDDMG *= 0;
      }
    }
    if (pick2.equals("POISON")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      GROUNDDMG *= 2;
      PSYCHICDMG *= 2;
      FIGHTINGDMG /= 2;
      POISONDMG /= 2;
      BUGDMG /= 2;
      GRASSDMG /= 2;
      FAIRYDMG /= 2;
      }
    }
    if (pick2.equals("GROUND")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      WATERDMG *= 2;
      GRASSDMG *= 2;
      ICEDMG *= 2;
      POISONDMG /= 2;
      ROCKDMG /= 2;
      ELECTRICDMG *= 0;
      }
    }
    if (pick2.equals("ROCK")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      FIGHTINGDMG *= 2;
      GROUNDDMG *= 2;
      STEELDMG *= 2;
      WATERDMG *= 2;
      GRASSDMG *= 2;
      NORMALDMG /= 2;
      FLYINGDMG /= 2;
      POISONDMG /= 2;
      FIREDMG /= 2;
      }
    }
    if (pick2.equals("BUG")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      FLYINGDMG *= 2;
      ROCKDMG *= 2;
      FIREDMG *= 2;
      FIGHTINGDMG /= 2;
      GROUNDDMG /= 2;
      GRASSDMG /= 2;
      }
    }
    if (pick2.equals("GHOST")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      GHOSTDMG *= 2;
      DARKDMG *= 2;
      POISONDMG /= 2;
      BUGDMG /= 2;
      NORMALDMG *= 0;
      FIGHTINGDMG *= 0;
      }
    }
    if (pick2.equals("STEEL")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      FIGHTINGDMG *= 2;
      GROUNDDMG *= 2;
      FIREDMG *= 2;
      NORMALDMG /= 2;
      FLYINGDMG /= 2;
      ROCKDMG /= 2;
      BUGDMG /= 2;
      STEELDMG /= 2;
      GRASSDMG /= 2;
      ICEDMG /= 2;
      PSYCHICDMG /= 2;
      DRAGONDMG /= 2;
      FAIRYDMG /= 2;
      POISONDMG *= 0;
      }
    }
    if (pick2.equals("FIRE")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      GROUNDDMG *= 2;
      ROCKDMG *= 2;
      WATERDMG *= 2;
      BUGDMG /= 2;
      STEELDMG /= 2;
      FIREDMG /= 2;
      GRASSDMG /= 2;
      ICEDMG /= 2;
      FAIRYDMG /= 2;
      }
    }
    if (pick2.equals("WATER")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      GRASSDMG *= 2;
      ELECTRICDMG *= 2;
      STEELDMG /= 2;
      FIREDMG /= 2;
      WATERDMG /= 2;
      ICEDMG /= 2;
      }
    }
    if (pick2.equals("GRASS")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      FLYINGDMG *= 2;
      POISONDMG *= 2;
      BUGDMG *= 2;
      FIREDMG *= 2;
      ICEDMG *= 2;
      GROUNDDMG /= 2;
      WATERDMG /= 2;
      GRASSDMG /= 2;
      ELECTRICDMG /= 2;
      }
    }
    if (pick2.equals("ELECTRIC")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      GROUNDDMG *= 2;
      FLYINGDMG /= 2;
      STEELDMG /= 2;
      ELECTRICDMG /= 2;
      }
    }
    if (pick2.equals("PSYCHIC")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      BUGDMG *= 2;
      GHOSTDMG *= 2;
      DARKDMG *= 2;
      FIGHTINGDMG /= 2;
      PSYCHICDMG /= 2;
      }
    }
    if (pick2.equals("ICE")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      FIGHTINGDMG *= 2;
      ROCKDMG *= 2;
      STEELDMG *= 2;
      FIREDMG *= 2;
      ICEDMG /= 2;
      }
    }
    if (pick2.equals("DRAGON")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      ICEDMG *= 2;
      DRAGONDMG *= 2;
      FAIRYDMG *= 2;
      FIREDMG /= 2;
      WATERDMG /= 2;
      GRASSDMG /= 2;
      ELECTRICDMG /= 2;
      }
    }
    if (pick2.equals("DARK")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      FIGHTINGDMG *= 2;
      BUGDMG *= 2;
      FAIRYDMG *= 2;
      GHOSTDMG /= 2;
      DARKDMG /= 2;
      PSYCHICDMG *= 0;
      }
    }
    if (pick2.equals("FAIRY")) {
      if (pick1.equals(pick2)) {}
      else {
      chosen2 = 1;
      POISONDMG *= 2;
      STEELDMG *= 2;
      FIGHTINGDMG /= 2;
      BUGDMG /= 2;
      DARKDMG /= 2;
      DRAGONDMG *= 0;
      }
    }
    if (pick2.equals("???")) {
      chosen2 = 1;
    }
  }

    
    System.out.print("\033[H\033[2J");
    if (pick2.equals("???")) {
     System.out.println("Damage Multipliers for " + pick1);
    }
    else {
     System.out.println("Damage Multipliers for " + pick1 + ", " + pick2);
    }
    System.out.println("");
    if (UI.equals("Original")) {
    System.out.println("NORMAL: " + NORMALDMG);
    System.out.println("FIGHTING: " + FIGHTINGDMG);
    System.out.println("FLYING: " + FLYINGDMG);
    System.out.println("POISON: " + POISONDMG);
    System.out.println("GROUND: " + GROUNDDMG);
    System.out.println("ROCK: " + ROCKDMG);
    System.out.println("BUG: " + BUGDMG);
    System.out.println("GHOST: " + GHOSTDMG);
    System.out.println("STEEL: " + STEELDMG);
    System.out.println("FIRE: " + FIREDMG);
    System.out.println("WATER: " + WATERDMG);
    System.out.println("GRASS: " + GRASSDMG);
    System.out.println("ELECTRIC: " + ELECTRICDMG);
    System.out.println("PSYCHIC: " + PSYCHICDMG);
    System.out.println("ICE: " + ICEDMG);
    System.out.println("DRAGON: " + DRAGONDMG);
    System.out.println("DARK: " + DARKDMG);
    System.out.println("FAIRY: " + FAIRYDMG);
    }
    else {
      if (NORMALDMG == 4 || FIGHTINGDMG == 4 || FLYINGDMG == 4 || POISONDMG == 4 || GROUNDDMG == 4 || ROCKDMG == 4 || BUGDMG == 4 || GHOSTDMG == 4 || STEELDMG == 4 || FIREDMG == 4 || WATERDMG == 4 || GRASSDMG == 4 || ELECTRICDMG == 4 || PSYCHICDMG == 4 || ICEDMG == 4 || DRAGONDMG == 4 || DARKDMG == 4 || FAIRYDMG == 4)
      {
        System.out.println("4x:");
      Integer first4 = 0;
      if (NORMALDMG == 4) {
        System.out.print("NORMAL");
        first4 += 1;
      }
      if (FIGHTINGDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("FIGHTING");
      }
      if (FLYINGDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("FLYING");
      }
      if (POISONDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("POISON");
      }
      if (GROUNDDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("GROUND");
      }
      if (ROCKDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("ROCK");
      }
      if (BUGDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("BUG");
      }
      if (GHOSTDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("GHOST");
      }
      if (STEELDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("STEEL");
      }
      if (FIREDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("FIRE");
      }
      if (WATERDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("WATER");
      }
      if (GRASSDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("GRASS");
      }
      if (ELECTRICDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("ELECTRIC");
      }
      if (PSYCHICDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("PSYCHIC");
      }
      if (ICEDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("ICE");
      }
      if (DRAGONDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("DRAGON");
      }
      if (DARKDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("DARK");
      }
      if (FAIRYDMG == 4) {
        if (first4 != 0) {
          System.out.print(", ");
        }
        first4 += 1;
        System.out.print("FAIRY");
      }
      System.out.println("\n");
      }

      if (NORMALDMG == 2 || FIGHTINGDMG == 2 || FLYINGDMG == 2 || POISONDMG == 2 || GROUNDDMG == 2 || ROCKDMG == 2 || BUGDMG == 2 || GHOSTDMG == 2 || STEELDMG == 2 || FIREDMG == 2 || WATERDMG == 2 || GRASSDMG == 2 || ELECTRICDMG == 2 || PSYCHICDMG == 2 || ICEDMG == 2 || DRAGONDMG == 2 || DARKDMG == 2 || FAIRYDMG == 2)
      {
        System.out.println("2x:");
      Integer first2 = 0;
      if (NORMALDMG == 2) {
        System.out.print("NORMAL");
        first2 += 1;
      }
      if (FIGHTINGDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("FIGHTING");
      }
      if (FLYINGDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("FLYING");
      }
      if (POISONDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("POISON");
      }
      if (GROUNDDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("GROUND");
      }
      if (ROCKDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("ROCK");
      }
      if (BUGDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("BUG");
      }
      if (GHOSTDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("GHOST");
      }
      if (STEELDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("STEEL");
      }
      if (FIREDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("FIRE");
      }
      if (WATERDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("WATER");
      }
      if (GRASSDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("GRASS");
      }
      if (ELECTRICDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("ELECTRIC");
      }
      if (PSYCHICDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("PSYCHIC");
      }
      if (ICEDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("ICE");
      }
      if (DRAGONDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("DRAGON");
      }
      if (DARKDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("DARK");
      }
      if (FAIRYDMG == 2) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("FAIRY");
      }
      System.out.println("\n");
      }
    
    if (NORMALDMG == 1 || FIGHTINGDMG == 1 || FLYINGDMG == 1 || POISONDMG == 1 || GROUNDDMG == 1 || ROCKDMG == 1 || BUGDMG == 1 || GHOSTDMG == 1 || STEELDMG == 1 || FIREDMG == 1 || WATERDMG == 1 || GRASSDMG == 1 || ELECTRICDMG == 1 || PSYCHICDMG == 1 || ICEDMG == 1 || DRAGONDMG == 1 || DARKDMG == 1 || FAIRYDMG == 1) {
      System.out.println("1x:");
      type(1, NORMALDMG, FIGHTINGDMG, FLYINGDMG, POISONDMG, GROUNDDMG, ROCKDMG, BUGDMG, GHOSTDMG, STEELDMG, FIREDMG, WATERDMG, GRASSDMG, ELECTRICDMG, PSYCHICDMG, ICEDMG, DRAGONDMG, DARKDMG, FAIRYDMG);
    }
    
    if (NORMALDMG == .5 || FIGHTINGDMG == .5 || FLYINGDMG == .5 || POISONDMG == .5 || GROUNDDMG == .5 || ROCKDMG == .5 || BUGDMG == .5 || GHOSTDMG == .5 || STEELDMG == .5 || FIREDMG == .5 || WATERDMG == .5 || GRASSDMG == .5 || ELECTRICDMG == .5 || PSYCHICDMG == .5 || ICEDMG == .5 || DRAGONDMG == .5 || DARKDMG == .5 || FAIRYDMG == .5) {
      System.out.println("0.5x:");
      type(.5, NORMALDMG, FIGHTINGDMG, FLYINGDMG, POISONDMG, GROUNDDMG, ROCKDMG, BUGDMG, GHOSTDMG, STEELDMG, FIREDMG, WATERDMG, GRASSDMG, ELECTRICDMG, PSYCHICDMG, ICEDMG, DRAGONDMG, DARKDMG, FAIRYDMG);
    }
    if (NORMALDMG == .25 || FIGHTINGDMG == .25 || FLYINGDMG == .25 || POISONDMG == .25 || GROUNDDMG == .25 || ROCKDMG == .25 || BUGDMG == .25 || GHOSTDMG == .25 || STEELDMG == .25 || FIREDMG == .25 || WATERDMG == .25 || GRASSDMG == .25 || ELECTRICDMG == .25 || PSYCHICDMG == .25 || ICEDMG == .25 || DRAGONDMG == .25 || DARKDMG == .25 || FAIRYDMG == .25) {
      System.out.println("0.25x:");
      type(.25, NORMALDMG, FIGHTINGDMG, FLYINGDMG, POISONDMG, GROUNDDMG, ROCKDMG, BUGDMG, GHOSTDMG, STEELDMG, FIREDMG, WATERDMG, GRASSDMG, ELECTRICDMG, PSYCHICDMG, ICEDMG, DRAGONDMG, DARKDMG, FAIRYDMG);
    }
      if (NORMALDMG == 0 || FIGHTINGDMG == 0 || FLYINGDMG == 0 || POISONDMG == 0 || GROUNDDMG == 0 || ROCKDMG == 0 || BUGDMG == 0 || GHOSTDMG == 0 || STEELDMG == 0 || FIREDMG == 0 || WATERDMG == 0 || GRASSDMG == 0 || ELECTRICDMG == 0 || PSYCHICDMG == 0 || ICEDMG == 0 || DRAGONDMG == 0 || DARKDMG == 0 || FAIRYDMG == 0) {
      System.out.println("0x:");
      type(0, NORMALDMG, FIGHTINGDMG, FLYINGDMG, POISONDMG, GROUNDDMG, ROCKDMG, BUGDMG, GHOSTDMG, STEELDMG, FIREDMG, WATERDMG, GRASSDMG, ELECTRICDMG, PSYCHICDMG, ICEDMG, DRAGONDMG, DARKDMG, FAIRYDMG);
    }
    }
  }
  public static void type(double z, double NORMALDMG, double FIGHTINGDMG, double FLYINGDMG, double POISONDMG, double GROUNDDMG, double ROCKDMG, double BUGDMG, double GHOSTDMG, double STEELDMG, double FIREDMG, double WATERDMG, double GRASSDMG, double ELECTRICDMG, double PSYCHICDMG, double ICEDMG, double DRAGONDMG, double DARKDMG, double FAIRYDMG) {
    Integer first2 = 0;
      if (NORMALDMG == z) {
        System.out.print("NORMAL");
        first2 += 1;
      }
      if (FIGHTINGDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("FIGHTING");
      }
      if (FLYINGDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("FLYING");
      }
      if (POISONDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("POISON");
      }
      if (GROUNDDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("GROUND");
      }
      if (ROCKDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("ROCK");
      }
      if (BUGDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("BUG");
      }
      if (GHOSTDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("GHOST");
      }
      if (STEELDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("STEEL");
      }
      if (FIREDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("FIRE");
      }
      if (WATERDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("WATER");
      }
      if (GRASSDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("GRASS");
      }
      if (ELECTRICDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("ELECTRIC");
      }
      if (PSYCHICDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("PSYCHIC");
      }
      if (ICEDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("ICE");
      }
      if (DRAGONDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("DRAGON");
      }
      if (DARKDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("DARK");
      }
      if (FAIRYDMG == z) {
        if (first2 != 0) {
          System.out.print(", ");
        }
        first2 += 1;
        System.out.print("FAIRY");
      }
    System.out.println("\n");
  }
}