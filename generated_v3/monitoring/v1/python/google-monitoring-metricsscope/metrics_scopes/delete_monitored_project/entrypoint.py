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

from metricsscopes_monitoredproject_delete import delete_monitored_project

# Support environment variables with optional CLI argument overrides
scoping_project_id = os.environ.get("SCOPING_PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if scoping_project_id:
    scoping_project_id = scoping_project_id.strip("'\"")
if not scoping_project_id:
    scoping_project_id = ""

monitored_project_id = os.environ.get("MONITORED_PROJECT_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if monitored_project_id:
    monitored_project_id = monitored_project_id.strip("'\"")
if not monitored_project_id:
    monitored_project_id = ""


if __name__ == "__main__":
    delete_monitored_project(scoping_project_id, monitored_project_id)

