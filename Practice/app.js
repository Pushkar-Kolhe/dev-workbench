//Mon - 7am
//Tue - Thur - 4am
//Fri - 9am
//Sat - Sun - 8am

//using if else

let day = "Tuesday";
if (day === "monday") {
    console.log("7am");
} else if (day === "Tuesday" || day === "Wednesday" || day === "Thursday") {
    console.log("4am");
} else if (day === "Friday") {
    console.log("9am");
} else if (day === "Saturday" || day === "Sunday") {
    console.log("8am");
}
