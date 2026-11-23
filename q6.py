from Bio import Entrez, SeqIO

# Enter your email
Entrez.email = "your_email@example.com"

# Accession number of a nucleotide sequence
accession = "NM_000518"

# Fetch sequence from NCBI
handle = Entrez.efetch(
    db="nucleotide",
    id=accession,
    rettype="gb",
    retmode="text"
)

# Read the GenBank record
record = SeqIO.read(handle, "genbank")
handle.close()

# Print nucleotide sequence
print("Nucleotide Sequence:")
print(record.seq)

# Print related metadata
print("\nSequence Metadata:")
print("Accession Number:", record.id)
print("Description:", record.description)
print("Sequence Length:", len(record.seq))
print("Organism:", record.annotations.get("organism"))
print("Molecule Type:", record.annotations.get("molecule_type"))
print("Date:", record.annotations.get("date"))