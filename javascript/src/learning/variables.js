// let variables
let myName = 'tarcy';
myName = 'tracy';

// const variables
const MY_NUM = 100;
// MY_NUM = 1; -> Error

// var variables
var myVar = true;

if (myVar)
    console.log(myName, MY_NUM);

// let, const block scope
{
    // console.log(myText); -> Error
    let myText = "idkman";
    console.log(myText);
}
// console.log(myText); -> Error

// var block scope
{
    console.log(helloWorld); // undefined
    var helloWorld = 'World Hello';
    console.log(helloWorld);
}
console.log(helloWorld);