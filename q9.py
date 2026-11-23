from Bio import Phylo
from io import StringIO
import matplotlib.pyplot as plt

# Step 1: Alignment data (Newick format)
data = "((Human,Chimpanzee),(Mouse,Rat));"

# Step 2: Create phylogenetic tree
tree = Phylo.read(StringIO(data), "newick")

# Step 3: Display tree
Phylo.draw(tree)

plt.show()