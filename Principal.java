package view;

import javax.swing.JOptionPane;
import controller.MDCController;

public class Principal
{
  public static void main(String[] args) 
  {
    MDCController c = new MDCController();
    int a = lerInt("> 0", "Primeiro inteiro positivo:", 1, Integer.MAX_VALUE);
    int b = lerInt("> 0", "Segundo inteiro positivo:", 1, Integer.MAX_VALUE);
    int r = c.mdc(a, b);
    JOptionPane.showMessageDialog(null, "MDC(" + a + ", " + b + ") = " + r);
    System.exit(0);
  }
  private static int lerInt(String regra, String msg, int min, int max) 
  {
    while (true) 
    {
      String s = JOptionPane.showInputDialog(msg);
      if (s == null) System.exit(0);
      try 
      {
        int v = Integer.parseInt(s);
        if (v >= min && v <= max) return v;
      } catch (Exception ignored) {}
      JOptionPane.showMessageDialog(null, "Entrada inválida. Regra: " + regra);
    }
  }
}
