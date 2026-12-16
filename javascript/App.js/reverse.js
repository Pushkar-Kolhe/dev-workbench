let num = 746538;
let num2 = 0;
while(num>0){
   let reverse =num%10;
    num2 = num2*10 + reverse;
    num = Math.floor(num/10);

}
console.log(num2);