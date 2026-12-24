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

from storage_resumablewrite_start import start_resumable_write

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

bucket_id = os.environ.get("BUCKET_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if bucket_id:
    bucket_id = bucket_id.strip("'\"")
if not bucket_id:
    bucket_id = ""

object_id = os.environ.get("OBJECT_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if object_id:
    object_id = object_id.strip("'\"")
if not object_id:
    object_id = ""


if __name__ == "__main__":
    start_resumable_write(project_id, bucket_id, object_id)

