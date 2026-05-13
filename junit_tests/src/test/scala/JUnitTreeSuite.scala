import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions._

given intToString: (Int => String) = (value: Int) => value.toString

class JUnitTreeSuite {
  @Test
  def testEmptyReturnsStump(): Unit = {
    assertEquals(Tree.Stump, Tree.empty[Int])
  }

  @Test
  def testApplyValueCreatesLeaf(): Unit = {
    assertEquals(Tree.Leaf(10), Tree(10))
  }

  @Test
  def testApplyValuesBuildsBST(): Unit = {
    val tree = Tree(Seq(4, 2, 6, 1, 3, 5, 7))
    assertEquals(List(1, 2, 3, 4, 5, 6, 7), tree.toList)
  }

  @Test
  def testToListAndSize(): Unit = {
    assertEquals(Nil, Tree.toList(Tree.empty[Int]))
    assertEquals(0, Tree.size(Tree.empty[Int]))

    assertEquals(List(42), Tree.toList(Tree(42)))
    assertEquals(1, Tree.size(Tree(42)))

    val branch = Tree.Branch(Tree(1), 2, Tree(3))
    assertEquals(List(1, 2, 3), Tree.toList(branch))
    assertEquals(3, Tree.size(branch))
  }

  @Test
  def testToString(): Unit = {
    val tree = Tree(Seq(2, 1, 3))
    assertEquals("\n2\n-1\n-3", Tree.toString(tree))
    assertEquals("\n2\n-1\n-3", tree.toString)
  }

  @Test
  def testAddValue(): Unit = {
    val initial = Tree(Seq(2, 1, 3))
    assertEquals(List(0, 1, 2, 3), Tree.add(initial, 0).toList)
    assertEquals(List(1, 2, 3), Tree.add(initial, 2).toList)
  }

  @Test
  def testAddValues(): Unit = {
    val updated = Tree.add(Tree.empty[Int], Seq(3, 1, 2, 5, 4))
    assertEquals(List(1, 2, 3, 4, 5), updated.toList)
  }

  @Test
  def testEnumAddValue(): Unit = {
    val tree = Tree(2).add(1).add(3)
    assertEquals(List(1, 2, 3), tree.toList)
  }

  @Test
  def testEnumAddValues(): Unit = {
    val tree = Tree.empty[Int].add(Seq(3, 1, 2, 2))
    assertEquals(List(1, 2, 3), tree.toList)
  }

  @Test
  def testEnumSizeToListIterator(): Unit = {
    val tree = Tree(Seq(5, 3, 7, 4))
    assertEquals(4, tree.size)
    assertEquals(List(3, 4, 5, 7), tree.toList)
    assertEquals(List(3, 4, 5, 7), tree.iterator.toList)
  }

  @Test
  def testBalanced(): Unit = {
    val unbalanced = Tree.empty[Int].add(Seq(1, 2, 3, 4, 5, 6, 7))
    val balanced = unbalanced.balanced

    assertEquals(List(1, 2, 3, 4, 5, 6, 7), balanced.toList)

    balanced match {
      case Tree.Branch(_, root, _) => assertEquals(4, root)
      case _ => fail("Expected balanced tree to be a branch")
    }
  }
}
