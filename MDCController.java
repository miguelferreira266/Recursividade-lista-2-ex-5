package controller;

public class MDCController 
{
  public int mdc(int x, int y) 
  {
    if (x == y) return x;        // base
    if (x > y) return mdc(x - y, y); // passo
    return mdc(y, x);                 // garante x >= y
  }
}
