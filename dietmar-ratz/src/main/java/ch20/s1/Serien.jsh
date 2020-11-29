List<String> serien = new ArrayList<>();

void listeZuruecksetzen() {
  serien.clear();
  serien.add("Big Bang Theory");
  serien.add("Scrubs");
  serien.add("Seinfeld");
  serien.add("Raumschiff Enterprise");
}

void serienEmpfehlen() {
  int nr = 0;

  while (!serien.isEmpty()) {
    nr++;
    int i = (int) Math.floor(Math.random() * serien.size());
    String serie = serien.remove(i);
    System.out.println("[" + nr + "] " + serie);
  }
}

listeZuruecksetzen();
serienEmpfehlen();
/exit
