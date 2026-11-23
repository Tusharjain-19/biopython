from Bio.PDB import PDBList, PDBParser
import nglview as nv

# Step 1: Download protein
pdbl = PDBList()
file = pdbl.retrieve_pdb_file('1UBQ', file_format='pdb')

# Step 2: Read protein
parser = PDBParser(QUIET=True)
structure = parser.get_structure('Protein', file)

# Step 3: Display protein
print("Protein Structure:", structure)

# Step 4: Select Chain A
chain = structure[0]['A']
print("Selected Chain:", chain)

# Step 5: Visualize 3D structure
view = nv.show_biopython(structure)
view