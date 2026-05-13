import munit.FunSuite

class MUnitTreeSuite extends munit.FunSuite {
  given intToString: (Int => String) = (value: Int) => value.toString

  test("Tree.empty returns Stump") {
    assertEquals(Tree.empty[Int], Tree.Stump)
  }

  test("Tree.apply(value) creates a leaf") {
    assertEquals(Tree(10), Tree.Leaf(10))
  }

  test("Tree.apply(values) builds a BST with in-order traversal") {
    val tree = Tree(Seq(4, 2, 6, 1, 3, 5, 7))

    assertEquals(tree.toList, List(1, 2, 3, 4, 5, 6, 7))
  }

  test("Tree.toList and Tree.size work for stump, leaf and branch") {
    assertEquals(Tree.toList(Tree.empty[Int]), Nil)
    assertEquals(Tree.size(Tree.empty[Int]), 0)

    assertEquals(Tree.toList(Tree(42)), List(42))
    assertEquals(Tree.size(Tree(42)), 1)

    val branch = Tree.Branch(Tree(1), 2, Tree(3))
    assertEquals(Tree.toList(branch), List(1, 2, 3))
    assertEquals(Tree.size(branch), 3)
  }

  test("Tree.toString renders nodes and stumps") {
    val tree = Tree(Seq(2, 1, 3))

    assertEquals(Tree.toString(tree), "\n2\n-1\n-3")
    assertEquals(tree.toString, "\n2\n-1\n-3")
  }

  test("Tree.add(tree, value) inserts distinct values and ignores duplicates") {
    val initial = Tree(Seq(2, 1, 3))

    assertEquals(Tree.add(initial, 0).toList, List(0, 1, 2, 3))
    assertEquals(Tree.add(initial, 2).toList, List(1, 2, 3))
  }

  test("Tree.add(tree, values) inserts a sequence") {
    val updated = Tree.add(Tree.empty[Int], Seq(3, 1, 2, 5, 4))

    assertEquals(updated.toList, List(1, 2, 3, 4, 5))
  }

  test("enum add(value) delegates to object add") {
    val tree = Tree(2).add(1).add(3)

    assertEquals(tree.toList, List(1, 2, 3))
  }

  test("enum add(values) delegates to object add") {
    val tree = Tree.empty[Int].add(Seq(3, 1, 2, 2))

    assertEquals(tree.toList, List(1, 2, 3))
  }

  test("enum size, toList and iterator expose in-order values") {
    val tree = Tree(Seq(5, 3, 7, 4))

    assertEquals(tree.size, 4)
    assertEquals(tree.toList, List(3, 4, 5, 7))
    assertEquals(tree.iterator.toList, List(3, 4, 5, 7))
  }

  test("balanced keeps values and moves root toward median") {
    val unbalanced = Tree.empty[Int].add(Seq(1, 2, 3, 4, 5, 6, 7))

    val balanced = unbalanced.balanced
    assertEquals(balanced.toList, List(1, 2, 3, 4, 5, 6, 7))

    balanced match {
      case Tree.Branch(_, root, _) => assertEquals(root, 4)
      case _ => fail("Expected balanced tree to be a branch")
    }
  }
}
