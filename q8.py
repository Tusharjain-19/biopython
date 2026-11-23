from Bio import Align
from Bio.Seq import Seq
from Bio.SeqRecord import SeqRecord
from Bio.Align import MultipleSeqAlignment
from Bio import AlignIO

# Step 1: Create three sequences
s1 = SeqRecord(Seq("ATGCTAGCTAG"), id="Seq1")
s2 = SeqRecord(Seq("ATGCTAGATAG"), id="Seq2")
s3 = SeqRecord(Seq("ATGCTAGCTTG"), id="Seq3")

# Step 2: Create alignment
alignment = MultipleSeqAlignment([s1, s2, s3])

# Step 3: Display alignment
print(alignment)

# Step 4: Save alignment
AlignIO.write(alignment, "aligned.fasta", "fasta")

print("Alignment saved successfully!")