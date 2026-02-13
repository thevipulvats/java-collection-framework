print([1, 2, 3, 4, 5, 6].filter(function(num) { return num % 2 == 0 }))
print('n')
print([3, 13, 22].map(function(num) { return num * 3 }))

var numbers = [22, 30, 43]
print(numbers.reduce(function(acc, curval) { return acc + curval })
      / numbers.length)


------------------------------------------Lazy Evaluation----------------------------------------

var a = false && expensiveFunction("1")
var b = true && expensiveFunction("2")
var c = false || expensiveFunction("3")
var d = true || expensiveFunction("4")

function expensiveFunction(id)
{
   print("expensiveFunction() called with " + id)
}

--------------------------------------------Closure--------------------------------------

    function add(a){
      function partialAdd(b){
      return a+b
      }
     return partialAdd
    }

    var add10 = add(10)
    var add15 = add(15)

    print(add10(5));
    print(add15(10));

--------------------------------currying---------------------------
function multiply(x, y)
{
   return x * y
}

function curried_multiply(x)
{
   return function(y)
   {
      return x * y
   }
}

print(multiply(6, 7))
print(curried_multiply(6)(7))
var mul_by_4 = curried_multiply(4)
print(mul_by_4(2))