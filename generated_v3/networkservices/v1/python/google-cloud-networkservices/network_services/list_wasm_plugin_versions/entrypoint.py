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

from networkservices_wasmpluginversions_list import list_wasm_plugin_versions

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

wasm_plugin_id = os.environ.get("WASM_PLUGIN_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if wasm_plugin_id:
    wasm_plugin_id = wasm_plugin_id.strip("'\"")
if not wasm_plugin_id:
    wasm_plugin_id = ""

location_id = os.environ.get("LOCATION_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""


if __name__ == "__main__":
    list_wasm_plugin_versions(project_id, wasm_plugin_id, location_id)

