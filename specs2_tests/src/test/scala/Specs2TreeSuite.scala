import org.specs2.mutable.Specification

class Specs2TreeSuite extends Specification {
  given intToString: (Int => String) = (value: Int) => value.toString

  "Tree.empty" should {
    "return Stump" in {
      Tree.empty[Int] must beEqualTo(Tree.Stump)
    }
  }

  "Tree.apply(value)" should {
    "create a leaf" in {
      Tree(10) must beEqualTo(Tree.Leaf(10))
    }
  }

  "Tree.apply(values)" should {
    "build a BST with in-order traversal" in {
      val tree = Tree(Seq(4, 2, 6, 1, 3, 5, 7))
      tree.toList must beEqualTo(List(1, 2, 3, 4, 5, 6, 7))
    }
  }

  "Tree.toList and Tree.size" should {
    "work for stump, leaf and branch" in {
      Tree.toList(Tree.empty[Int]) must beEqualTo(Nil)
      Tree.size(Tree.empty[Int]) must beEqualTo(0)

      Tree.toList(Tree(42)) must beEqualTo(List(42))
      Tree.size(Tree(42)) must beEqualTo(1)

      val branch = Tree.Branch(Tree(1), 2, Tree(3))
      Tree.toList(branch) must beEqualTo(List(1, 2, 3))
      Tree.size(branch) must beEqualTo(3)
    }
  }

  "Tree.toString" should {
    "render nodes and stumps" in {
      val tree = Tree(Seq(2, 1, 3))
      Tree.toString(tree) must beEqualTo("\n2\n-1\n-3")
      tree.toString must beEqualTo("\n2\n-1\n-3")
    }
  }

  "Tree.add(tree, value)" should {
    "insert distinct values and ignore duplicates" in {
      val initial = Tree(Seq(2, 1, 3))
      Tree.add(initial, 0).toList must beEqualTo(List(0, 1, 2, 3))
      Tree.add(initial, 2).toList must beEqualTo(List(1, 2, 3))
    }
  }

  "Tree.add(tree, values)" should {
    "insert a sequence" in {
      val updated = Tree.add(Tree.empty[Int], Seq(3, 1, 2, 5, 4))
      updated.toList must beEqualTo(List(1, 2, 3, 4, 5))
    }
  }

  "enum add(value)" should {
    "delegate to object add" in {
      val tree = Tree(2).add(1).add(3)
      tree.toList must beEqualTo(List(1, 2, 3))
    }
  }

  "enum add(values)" should {
    "delegate to object add" in {
      val tree = Tree.empty[Int].add(Seq(3, 1, 2, 2))
      tree.toList must beEqualTo(List(1, 2, 3))
    }
  }

  "enum size, toList and iterator" should {
    "expose in-order values" in {
      val tree = Tree(Seq(5, 3, 7, 4))
      tree.size must beEqualTo(4)
      tree.toList must beEqualTo(List(3, 4, 5, 7))
      tree.iterator.toList must beEqualTo(List(3, 4, 5, 7))
    }
  }

  "balanced" should {
    "keep values and move root toward median" in {
      val unbalanced = Tree.empty[Int].add(Seq(1, 2, 3, 4, 5, 6, 7))
      val balanced = unbalanced.balanced

      balanced.toList must beEqualTo(List(1, 2, 3, 4, 5, 6, 7))

      balanced match {
        case Tree.Branch(_, root, _) => root must beEqualTo(4)
        case _ => failure("Expected balanced tree to be a branch")
      }
    }
  }
}
