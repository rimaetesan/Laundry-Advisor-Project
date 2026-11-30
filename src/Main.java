import static java.io.IO.readln;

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

    String answer2 = readln("What type of clothes you have? A- daily clothes, jeans, towels B- Dress shirts, pants, workout clothes C- Large pieces, wool, silk clothes");
    switch (answer2) {
        case "A" :
            println("Chose normal mode");
            break;
        case "B" :
            println("Chose perm press mode");
            break;
        case "C" :
            println("Chose delicates/ bulky mode");
            break;
        default:
            println("Invalid selection");
    }

    String answer3 = readln("What kind of fabric your load contains? A- jeans, wool, silk, lace B- workout clothes, knits C- 100% cotton towels, sheets");
    switch (answer3) {
        case "A" :
            println("Chose cold wash");
            break;
        case "B" :
            println("Chose warm wash");
            break;
        case "C" :
            println("Chose hot wash. !!Don't choose if your clothes are blend with synthetics, wool, silk!!");
            break;
        default:
            println("Invalid selection.");
    }

    String answer4 = readln("What color you are washing? A- whites, beige, very light shades B- dark colors(grey, black, dark shades) C- colorfull");
    switch (answer4) {
        case "A" :
            println("Mostly use warm temperature. Make sure no other colors are mixed can cause color change. Bleach can be used on whites for sweat stains or greying(Careful with colors).");
            break;
        case "B" :
            println("Wash inside-out to reduce friction and fading. Never use bleach containing detergent!!");
            break;
        case "C" :
            println("Brand new jeans, reds can stain. Generally use cold wash. Never use bleach containing detergent!!");
            break;
        default:
            println("Invalid selection.");
    }

    String answer5 = readln("What kind of stain you want to remove? A- Blood, sweat, dairy, mud B- Oil, grease, makeup C- coffee, tea, wine D- Dye, ink");
    switch (answer5) {
        case "D" :
            println("Wash with cold water. Put a little rubbing alcohol or hand sanitizer on the stain.");
            break;
        case "A" :
            println("Use soap and cold water. !!Heat will cause it to set!!");
            break;
        case "B" :
            println("Use warm or hot water. Put a little dish soap directly to the stain then wash.");
            break;
        case "C" :
            println("Soak the stain immediately. Use bleach for lighter colors if the stain won't come of.");
            break;
        default:
            println("Invalid selection.");
    }
}
