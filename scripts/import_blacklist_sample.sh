#!/usr/bin/env bash
set -euo pipefail
OUT="${1:-./docs/blacklist_sample.csv}"
cat > "$OUT" <<EOF
# id_number;full_name;reason
CIN999999;John Doe;Test entry
X123456;Jane Smith;Sanction
EOF
echo "Wrote sample blacklist to $OUT"
