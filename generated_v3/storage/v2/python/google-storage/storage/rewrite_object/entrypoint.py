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

from storage_rewriteobject import rewrite_object

# Support environment variables with optional CLI argument overrides
destination_name = os.environ.get("DESTINATION_NAME") or (sys.argv[1] if len(sys.argv) > 1 else None)
if destination_name:
    destination_name = destination_name.strip("'\"")
if not destination_name:
    destination_name = ""

destination_bucket = os.environ.get("DESTINATION_BUCKET") or (sys.argv[2] if len(sys.argv) > 2 else None)
if destination_bucket:
    destination_bucket = destination_bucket.strip("'\"")
if not destination_bucket:
    destination_bucket = ""

source_bucket = os.environ.get("SOURCE_BUCKET") or (sys.argv[3] if len(sys.argv) > 3 else None)
if source_bucket:
    source_bucket = source_bucket.strip("'\"")
if not source_bucket:
    source_bucket = ""

source_object = os.environ.get("SOURCE_OBJECT") or (sys.argv[4] if len(sys.argv) > 4 else None)
if source_object:
    source_object = source_object.strip("'\"")
if not source_object:
    source_object = ""


if __name__ == "__main__":
    rewrite_object(destination_name, destination_bucket, source_bucket, source_object)

