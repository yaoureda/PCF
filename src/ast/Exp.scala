package ast

enum Exp:
  case Number(value: Int)
  case App(func: Exp, arg: Exp)
  case BinaryExp(op: Op, exp1: Exp, exp2: Exp)
  case Fun(x: String, body: Exp)
  case IfZero(test: Exp, exp1: Exp, exp2: Exp)
  case Var(x: String)
  case Let(x: String, exp1: Exp, exp2: Exp)
  case Fix(f: String, body: Exp)

  def annotate(e: List[String]) : AExp = this match
    case Number(value) => AExp.Number(value)
    case App(func, arg) => AExp.App(func.annotate(e), arg.annotate(e))
    case BinaryExp(op, exp1, exp2) => AExp.BinaryExp(op, exp1.annotate(e), exp2.annotate(e))
    case Fun(x, body) => AExp.Fun(x, body.annotate(x::e))
    case IfZero(test, exp1, exp2) => AExp.IfZero(test.annotate(e), exp1.annotate(e), exp2.annotate(e))
    case Var(x) => AExp.Var(x, e.indexOf(x))
    case Let(x, exp1, exp2) => AExp.Let(x, exp1.annotate(e), exp2.annotate(x::e))
    case _ => ???


enum AExp:
  case Number(value: Int)
  case App(func: AExp, arg: AExp)
  case BinaryExp(op: Op, exp1: AExp, exp2: AExp)
  case Fun(x: String, body: AExp)
  case IfZero(test: AExp, exp1: AExp, exp2: AExp)
  case Var(x: String, idx: Int)
  case Let(x: String, exp1: AExp, exp2: AExp)
  case Fix(f: String, body: AExp)

enum Op:
  case Plus, Minus, Multiply, Divide
  
object Op:
  def parse(op: String): Op = op match
    case "+" => Plus
    case "-" => Minus
    case "*" => Multiply
    case "/" => Divide
    case _ => ???