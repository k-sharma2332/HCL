const readline = require("readline");

class PrinterManager{
    constructor(){
        
            this.printQueue = []

            this.printHistory = []
        
    }
    addJob(fileName){
        this.printQueue.push(fileName);
            console.log(`Added to Queue: ${fileName}`);
    }
    
    printJob(){
        if(this.printQueue.length === 0){
            console.log("no document in queue");
         return;
        }

        const document = this.printQueue.shift();
        console.log(`Printing: ${document}`);

        this.printHistory.push(document);

    }
    reprintLastDocument(){
        if(this.printHistory.length === 0){
            console.log("No printed documents available");
            return;
        }
        const lastPrinted = this.printHistory[this.printHistory.length - 1];
        console.log(`Reprinting: ${lastPrinted}`);
    }

    showQueue(){
        console.log("\n==========PRINT QUEUE==========");
        if(this.printQueue.length === 0){
            console.log(" queue is Empty");
        }else{
            this.printQueue.forEach((doc, index) => {
               if (index === 0)console.log(`Front -> ${doc}`);
               else console.log(` ${doc}`);
            });
        }

        console.log("==============================\n");
    }
    showHistory(){
        console.log("\n==========PRINT HISTORY==========");

        if(this.printHistory.length === 0){

            console.log("No documents printed yet");
        }else{
            for(let i = this.printHistory.length - 1; i >= 0; i--){
                if(i === this.printHistory.length - 1) {
                    console.log(`Last Printed -> ${this.printHistory[i]}`);
                } else if (i === this.printHistory.length - 2) {
                    console.log(`  Top ->  ${this.printHistory[i]}`);
                } else {
                    console.log(`         ${this.printHistory[i]}`);
                }
            }      }    }}

console.log("\n==================================");

const printer = new PrinterManager();

const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout,
});

console.log("=================");

console.log("Printer queue Manager");
console.log("=================");

console.log("\nAvailable commands:");
console.log("add <filename> ");
console.log("print");
console.log("reprint");
console.log("queue");
console.log("history");
console.log("exit");

function start(){
    rl.question("\nEnter command: ", (input) => {
        input = input.trim();

if(input.toLowerCase() === "exit"){
            console.log("Closing Printer Manager");
            rl.close();
            return;
        }else if(input.toLowerCase().startsWith("add ")){
            const fileName = input.substring(4).trim();

            printer.addJob(fileName);
        }else if(input.toLowerCase() === "print"){
            printer.printJob();
        }else if(input.toLowerCase() === "reprint"){
            printer.reprintLastDocument();
        }else if(input.toLowerCase() === "queue"){
            printer.showQueue();
        }else if(input.toLowerCase() === "history"){
            printer.showHistory();
        }else{
            console.log("Invalid command. Please try again.");
        }

        start();
    });
}

start();