package gen

import ast.AExp
import ast.Op.*
import AExp.*
import vm.Code
import vm.Ins.*

object Generator:
  def gen(exp: AExp): Code = exp match
    case Number(n) => List(Ldi(n))
    case BinaryExp(op, e1, e2) =>
      val c1  = gen(e1)
      val c2 = gen(e2)
      val ins = op match
        case Plus => Add
        case Minus => Sub
        case Multiply => Mul
        case Divide => Div
      c1 ::: Push :: c2 ::: List(ins)
    case IfZero(t, e1, e2) =>
      val ct = gen(t)
      val c1 = gen(e1)
      val c2 = gen(e2)
      ct ::: List(Test(c1, c2))
    case Var(x, idx) => List(Search(idx))
    case Let(x, e1, e2) =>
      val c1  = gen(e1)
      val c2 = gen(e2)
      Pushenv :: c1 ::: Extend :: c2 ::: List(Popenv)
    case _ => ???
