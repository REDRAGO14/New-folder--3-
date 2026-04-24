// I hope this works or my teacher will be mad
import java.util.List;

void main() {
    System.out.println("--- 🚀 SUPER TASK BOT 3000 🚀 ---");
    System.out.println("Checking my secret robot brain...");

    // This part is fast like a race car
    var myStuff = List.of("Clean my messy room", "Eat a giant pizza", "Do Java homework");

    for (var thing : myStuff) {
        // If it has Java it is super important!!
        if (thing.contains("Java")) {
            System.out.println("⭐ MUST DO RIGHT NOW: " + thing);
        } else if (thing.contains("pizza")) {
            System.out.println("🍕 YUM: " + thing);
        } else {
            System.out.println("😴 Boring stuff: " + thing);
        }
    }

    System.out.println("Done! Can I go play video games now?");
}