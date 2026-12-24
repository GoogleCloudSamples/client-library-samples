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

from versions_versions_compare import compare_versions

# Support environment variables with optional CLI argument overrides
project_id = os.environ.get("PROJECT_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

location_id = os.environ.get("LOCATION_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if location_id:
    location_id = location_id.strip("'\"")
if not location_id:
    location_id = ""

agent_id = os.environ.get("AGENT_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if agent_id:
    agent_id = agent_id.strip("'\"")
if not agent_id:
    agent_id = ""

flow_id = os.environ.get("FLOW_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if flow_id:
    flow_id = flow_id.strip("'\"")
if not flow_id:
    flow_id = ""

base_version_id = os.environ.get("BASE_VERSION_ID") or (sys.argv[5] if len(sys.argv) > 5 else None)
if base_version_id:
    base_version_id = base_version_id.strip("'\"")
if not base_version_id:
    base_version_id = ""

target_version_id = os.environ.get("TARGET_VERSION_ID") or (sys.argv[6] if len(sys.argv) > 6 else None)
if target_version_id:
    target_version_id = target_version_id.strip("'\"")
if not target_version_id:
    target_version_id = ""


if __name__ == "__main__":
    compare_versions(project_id, location_id, agent_id, flow_id, base_version_id, target_version_id)

