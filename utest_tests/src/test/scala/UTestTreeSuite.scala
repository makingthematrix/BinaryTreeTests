import utest._

object UTestTreeSuite extends TestSuite {
  given intToString: (Int => String) = (value: Int) => value.toString

  val tests: Tests = Tests {
    test("Tree.empty - return Stump") {
      assert(Tree.empty[Int] == Tree.Stump)
    }

    test("Tree.apply(value) - create a leaf") {
      assert(Tree(10) == Tree.Leaf(10))
    }

    test("Tree.apply(values) - build a BST with in-order traversal") {
      val tree = Tree(Seq(4, 2, 6, 1, 3, 5, 7))
      assert(tree.toList == List(1, 2, 3, 4, 5, 6, 7))
    }

    test("Tree.toList and Tree.size - work for stump, leaf and branch") {
      assert(Tree.toList(Tree.empty[Int]) == Nil)
      assert(Tree.size(Tree.empty[Int]) == 0)

      assert(Tree.toList(Tree(42)) == List(42))
      assert(Tree.size(Tree(42)) == 1)

      val branch = Tree.Branch(Tree(1), 2, Tree(3))
      assert(Tree.toList(branch) == List(1, 2, 3))
      assert(Tree.size(branch) == 3)
    }

    test("Tree.toString - render nodes and stumps"){
      val tree = Tree(Seq(2, 1, 3))
      assert(Tree.toString(tree) == "\n2\n-1\n-3")
      assert(tree.toString(using intToString) == "\n2\n-1\n-3")
    }

    test("Tree.add(tree, value) - insert distinct values and ignore duplicates") {
      val initial = Tree(Seq(2, 1, 3))
      assert(Tree.add(initial, 0).toList == List(0, 1, 2, 3))
      assert(Tree.add(initial, 2).toList == List(1, 2, 3))
    }

    test("Tree.add(tree, values) - insert a sequence") {
      val updated = Tree.add(Tree.empty[Int], Seq(3, 1, 2, 5, 4))
      assert(updated.toList == List(1, 2, 3, 4, 5))
    }

    test("enum add(value) - delegate to object add") {
      val tree = Tree(2).add(1).add(3)
      assert(tree.toList == List(1, 2, 3))
    }

    test("enum add(values) - delegate to object add") {
      val tree = Tree.empty[Int].add(Seq(3, 1, 2, 2))
      assert(tree.toList == List(1, 2, 3))
    }

    test("enum size, toList and iterator - expose in-order values") {
      val tree = Tree(Seq(5, 3, 7, 4))
      assert(tree.size == 4)
      assert(tree.toList == List(3, 4, 5, 7))
      assert(tree.iterator.toList == List(3, 4, 5, 7))
    }

    test("balanced - keep values and move root toward median") {
      val unbalanced = Tree.empty[Int].add(Seq(1, 2, 3, 4, 5, 6, 7))
      val balanced = unbalanced.balanced

      assert(balanced.toList == List(1, 2, 3, 4, 5, 6, 7))

      balanced match {
        case Tree.Branch(_, root, _) => assert(root == 4)
        case _ => sys.error("Expected balanced tree to be a branch")
      }
    }
  }
}
