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

from imageannotator_asyncbatchannotatefiles import async_batch_annotate_files

# Support environment variables with optional CLI argument overrides
gcs_input_uri = os.environ.get("GCS_INPUT_URI") or (sys.argv[1] if len(sys.argv) > 1 else None)
if gcs_input_uri:
    gcs_input_uri = gcs_input_uri.strip("'\"")
if not gcs_input_uri:
    gcs_input_uri = ""

gcs_output_uri = os.environ.get("GCS_OUTPUT_URI") or (sys.argv[2] if len(sys.argv) > 2 else None)
if gcs_output_uri:
    gcs_output_uri = gcs_output_uri.strip("'\"")
if not gcs_output_uri:
    gcs_output_uri = ""


if __name__ == "__main__":
    async_batch_annotate_files(gcs_input_uri, gcs_output_uri)

