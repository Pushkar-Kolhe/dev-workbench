//Check whether a number is prime or not. 

let N = 8;
let isPrime =true;
if(N<=1){       //7<1 false we go to else
    isPrime=false;
}
else
    {
    for(let i=2 ; i<N ; i++)
        {
    if(N%i===0){    // i=7%2,7%3,7%4,7%5,7%6
        isPrime = false;
        break;  // we use it becoz to stop immediately instead of running all iterations
       
       }
    }
}
console.log(isPrime)