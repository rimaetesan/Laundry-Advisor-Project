//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    println("Welcome to Laundry Assistant");

    String answer = readln("How dirty your clothes are? A-Very dirty, has stains B-slightly, some workout clothes C- Not so much, just day to day");
    switch (answer) {
        case "C" :
            println("Chose light mode");
            break;
        case "B" :
            println("Chose medium mode");
            break;
        case "A" :
            println("Chose heavy mode");
            break;
        default:
            println("Invalid selection");
    }
}
