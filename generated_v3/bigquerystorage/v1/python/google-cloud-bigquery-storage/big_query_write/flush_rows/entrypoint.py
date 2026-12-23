# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

import os
import sys

from bigquerywrite_rows_flush import flush_rows

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

dataset_id = os.environ.get("DATASET_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if dataset_id:
    dataset_id = dataset_id.strip("'\"")
if not dataset_id:
    dataset_id = ""

table_id = os.environ.get("TABLE_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if table_id:
    table_id = table_id.strip("'\"")
if not table_id:
    table_id = ""

stream_id = os.environ.get("STREAM_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if stream_id:
    stream_id = stream_id.strip("'\"")
if not stream_id:
    stream_id = ""

offset = os.environ.get("OFFSET") or (sys.argv[5] if len(sys.argv) > 5 else None)
if offset:
    offset = offset.strip("'\"")
if not offset:
    offset = ""


if __name__ == "__main__":
    flush_rows(project_id, dataset_id, table_id, stream_id, offset)

