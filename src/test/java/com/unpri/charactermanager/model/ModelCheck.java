package com.unpri.charactermanager.model;

public class ModelCheck {
    private static int passed;

    public static void main(String[] args) {
        check("Karakter valid dapat dibuat", () -> {
            Character c = new Character("Arjuna", CharacterType.ARCHER, 20);
            return c.getName().equals("Arjuna") && c.getLevel() == 20;
        });

        check("Nama kosong ditolak", () -> {
            try { new Character("  ", CharacterType.WARRIOR, 10); return false; }
            catch (IllegalArgumentException ex) { return ex.getMessage().equals("Nama tidak boleh kosong"); }
        });

        check("Level di luar rentang ditolak", () -> {
            try { new Character("Bima", CharacterType.HEALER, 100); return false; }
            catch (IllegalArgumentException ex) { return ex.getMessage().equals("Level harus 1-99"); }
        });

        check("Nama duplikat terdeteksi", () -> {
    CharacterManager manager = new CharacterManager();
    manager.addCharacter(new Character("Arjuna", CharacterType.ARCHER, 20));
    return !manager.addCharacter(new Character("Arjuna", CharacterType.MAGE, 30))
        && manager.isNameTaken("arjuna")
        && manager.isNameTaken("ARJUNA");
});

        check("getAllCharacters mengembalikan salinan", () -> {
            CharacterManager manager = new CharacterManager();
            manager.addCharacter(new Character("Satria", CharacterType.WARRIOR, 10));
            manager.getAllCharacters().clear();
            return manager.getTotalCharacters() == 1;
        });

        check("Rata-rata level dihitung dengan benar", () -> {
            CharacterManager manager = new CharacterManager();
            manager.addCharacter(new Character("A", CharacterType.HEALER, 10));
            manager.addCharacter(new Character("B", CharacterType.WARRIOR, 20));
            return manager.getAverageLevel() == 15.0;
        });

        check("Mage tidak boleh melebihi level 60", () -> {
    try { new Character("Merlin", CharacterType.MAGE, 61); return false; }
    catch (IllegalArgumentException ex) { return ex.getMessage().startsWith("Level MAGE maksimal 60"); }
});

check("Level batas 1 dan 99 diterima", () -> {
    Character a = new Character("Min", CharacterType.WARRIOR, 1);
    Character b = new Character("Max", CharacterType.ARCHER, 99);
    return a.getLevel() == 1 && b.getLevel() == 99;
});

check("Mage level 60 diterima", () -> {
    return new Character("Merlin", CharacterType.MAGE, 60).getLevel() == 60;
});

check("Rata-rata satu karakter dan nama baru belum dipakai", () -> {
    CharacterManager manager = new CharacterManager();
    manager.addCharacter(new Character("Solo", CharacterType.HEALER, 7));
    return manager.getAverageLevel() == 7.0 && !manager.isNameTaken("Orang Lain");
});

check("findByName dan findByType bekerja", () -> {
    CharacterManager m = new CharacterManager();
    m.addCharacter(new Character("Rama", CharacterType.WARRIOR, 10));
    m.addCharacter(new Character("Sinta", CharacterType.ARCHER, 12));
    return m.findByName("Rama") != null
        && m.findByName("rama") == null
        && m.findByType(CharacterType.ARCHER).size() == 1;
});

check("removeCharacter menghapus dan menolak yang tidak ada", () -> {
    CharacterManager m = new CharacterManager();
    m.addCharacter(new Character("Rama", CharacterType.WARRIOR, 10));
    return m.removeCharacter("Rama")
        && m.getTotalCharacters() == 0
        && !m.removeCharacter("Rama");
});

check("Level 0 ditolak", () -> {
    try { new Character("Nol", CharacterType.WARRIOR, 0); return false; }
    catch (IllegalArgumentException ex) { return ex.getMessage().equals("Level harus 1-99"); }
});

check("Tipe karakter null ditolak", () -> {
    try { new Character("Tanpa Role", null, 10); return false; }
    catch (IllegalArgumentException ex) { return true; }
});

check("Karakter valid tersimpan di Manager", () -> {
    CharacterManager m = new CharacterManager();
    boolean ok = m.addCharacter(new Character("Arjuna", CharacterType.WARRIOR, 5));
    return ok && m.getTotalCharacters() == 1
        && m.getAllCharacters().get(0).getName().equals("Arjuna");
});

check("Daftar kosong: jumlah 0 dan rata-rata 0", () -> {
    CharacterManager m = new CharacterManager();
    return m.getTotalCharacters() == 0 && m.getAverageLevel() == 0.0
        && m.getAllCharacters().isEmpty();
});
        
        System.out.println("Semua " + passed + " pemeriksaan Model berhasil.");
    }

    private static void check(String name, java.util.function.BooleanSupplier check) {
        if (!check.getAsBoolean()) throw new AssertionError("Gagal: " + name);
        passed++;
        System.out.println("[OK] " + name);
    }
}
