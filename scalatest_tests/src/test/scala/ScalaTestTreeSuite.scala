import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class ScalaTestTreeSuite extends AnyFunSuite with Matchers {
  given intToString: (Int => String) = (value: Int) => value.toString

  test("Tree.empty returns Stump") {
    Tree.empty[Int] shouldBe Tree.Stump
  }

  test("Tree.apply(value) creates a leaf") {
    Tree(10) shouldBe Tree.Leaf(10)
  }

  test("Tree.apply(values) builds a BST with in-order traversal") {
    val tree = Tree(Seq(4, 2, 6, 1, 3, 5, 7))

    tree.toList shouldBe List(1, 2, 3, 4, 5, 6, 7)
  }

  test("Tree.toList and Tree.size work for stump, leaf and branch") {
    Tree.toList(Tree.empty[Int]) shouldBe Nil
    Tree.size(Tree.empty[Int]) shouldBe 0

    Tree.toList(Tree(42)) shouldBe List(42)
    Tree.size(Tree(42)) shouldBe 1

    val branch = Tree.Branch(Tree(1), 2, Tree(3))
    Tree.toList(branch) shouldBe List(1, 2, 3)
    Tree.size(branch) shouldBe 3
  }

  test("Tree.toString renders nodes and stumps") {
    val tree = Tree(Seq(2, 1, 3))

    Tree.toString(tree) shouldBe "\n2\n-1\n-3"
    tree.toString shouldBe "\n2\n-1\n-3"
  }

  test("Tree.add(tree, value) inserts distinct values and ignores duplicates") {
    val initial = Tree(Seq(2, 1, 3))

    Tree.add(initial, 0).toList shouldBe List(0, 1, 2, 3)
    Tree.add(initial, 2).toList shouldBe List(1, 2, 3)
  }

  test("Tree.add(tree, values) inserts a sequence") {
    val updated = Tree.add(Tree.empty[Int], Seq(3, 1, 2, 5, 4))

    updated.toList shouldBe List(1, 2, 3, 4, 5)
  }

  test("enum add(value) delegates to object add") {
    val tree = Tree(2).add(1).add(3)

    tree.toList shouldBe List(1, 2, 3)
  }

  test("enum add(values) delegates to object add") {
    val tree = Tree.empty[Int].add(Seq(3, 1, 2, 2))

    tree.toList shouldBe List(1, 2, 3)
  }

  test("enum size, toList and iterator expose in-order values") {
    val tree = Tree(Seq(5, 3, 7, 4))

    tree.size shouldBe 4
    tree.toList shouldBe List(3, 4, 5, 7)
    tree.iterator.toList shouldBe List(3, 4, 5, 7)
  }

  test("balanced keeps values and moves root toward median") {
    val unbalanced = Tree.empty[Int].add(Seq(1, 2, 3, 4, 5, 6, 7))

    val balanced = unbalanced.balanced
    balanced.toList shouldBe List(1, 2, 3, 4, 5, 6, 7)

    balanced match {
      case Tree.Branch(_, root, _) => root shouldBe 4
      case _                       => fail("Expected balanced tree to be a branch")
    }
  }
}
