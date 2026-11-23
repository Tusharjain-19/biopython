from Bio.Align import PairwiseAligner

# Step 1: Create two DNA sequences
seq1 = "ATCGATCG"
seq2 = "ATCGTTCG"

# Step 2: Create aligner
aligner = PairwiseAligner()

# Step 3: Set scores
aligner.match_score = 2
aligner.mismatch_score = -1
aligner.open_gap_score = -2

# Step 4: Perform alignment
alignments = aligner.align(seq1, seq2)

# Step 5: Print alignment and score
print("Alignment:")
print(alignments[0])

print("Alignment Score:", alignments.score)