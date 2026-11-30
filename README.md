# CS-193-Final-Project
# Laundry Advisor Project

A java software that takes inputs from the user to recommend a laundry cycle.

## The Problem

Help students with making the right laundry selection. 
Many students do their own laundry for the first time here in college, myself included. 
I still feel like I have to call my mom each time I do my laundry to not to ruin my clothes. 

## How It Works

A simple java program that gets input from the user and returns the laundry selection as an output. 
Input will be like multiple choice. Asking the user about their load, color of the laundry, type of clothes.

![System diagram](https://drive.google.com/file/d/1lDmIUt96bf9Jt2X5Am4d8EfthcCJIcZd/view?usp=sharing)

## Tech Stack

- Language: Java
- Libraries: Built in Java Scanner Lirary

## Setup Instructions
Requirments:
- JDK 17 or later
- Git
- Terminal


1- Clone repository
  git clone https://github.com/rimaetesan/Laundry-Advisor-Project.git
  cd LaundryAssistant
  
2- Check Java instalation. 
  java -version
  javac -version
If not installed, download a JDK from [https://www.oracle.com/java/technologies/downloads/].

3- Compile the program
  Navigate to the directory that contains Main.java and run:
    javac Main.java
    java Main

Optional:
- Running it on IntelliJ IDEA :
- Open IntelliJ IDEA
- Select File -> Open
- Select the cloned LaundryAssistant Project
- Make sure the JDK is configured
- Open Main.java
- Click the green run button.

## Example run
Welcome to Laundry Assistant

How dirty your clothes are? A-Very dirty, has stains B-slightly, some workout clothes C- Not so much, just day to day
Answer: //User Input
// System Output

What type of clothes you have? A- daily clothes, jeans, towels B- Dress shirts, pants, workout clothes C- Large pieces, wool, silk clothes
Answer: //User Input
// System Output

What kind of fabric your load contains? A- jeans, wool, silk, lace B- workout clothes, knits C- 100% cotton towels, sheets
Answer: //User Input
// System Output

What color you are washing? A- whites, beige, very light shades B- dark colors(grey, black, dark shades) C- colorfull
Answer: //User Input
// System Output

What kind of stain you want to remove? A- Blood, sweat, dairy, mud B- Oil, grease, makeup C- coffee, tea, wine D- Dye, ink
Answer: //User Input
// System Output

Thank you for using Laundry Assistant

## Roadmap

- [x] Class Initialization
- [x] Implementing dirt level
- [x] Implementing clothe type
- [x] Implementing temperature
- [x] Implementing color
- [x] Stain removing tips

## Demo
Video Link: https://youtu.be/FxAD9WntMU0

## MVP Scope

- Console based user input.
- Input parameter:
  1. Load Size
  2. Color
  3. Fabric and clothing type
  4. Dirt level
- Input validation: Checking if the input is valid or not.
- Building logic and displaying the recommendations.

## Future Plans

- Logging clothing tags
- Tracking previous washes 
- Stain remover guide


## Author

Your name, a link to your GitHub.
