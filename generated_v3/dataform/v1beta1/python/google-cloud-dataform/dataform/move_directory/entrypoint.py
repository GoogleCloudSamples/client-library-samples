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

from dataform_directory_move import move_directory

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

repository_id = os.environ.get("REPOSITORY_ID") or (sys.argv[3] if len(sys.argv) > 3 else None)
if repository_id:
    repository_id = repository_id.strip("'\"")
if not repository_id:
    repository_id = ""

workspace_id = os.environ.get("WORKSPACE_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if workspace_id:
    workspace_id = workspace_id.strip("'\"")
if not workspace_id:
    workspace_id = ""

path = os.environ.get("DIR_PATH") or (sys.argv[5] if len(sys.argv) > 5 else None)
if path:
    path = path.strip("'\"")
if not path:
    path = ""

new_path = os.environ.get("NEW_PATH") or (sys.argv[6] if len(sys.argv) > 6 else None)
if new_path:
    new_path = new_path.strip("'\"")
if not new_path:
    new_path = ""


if __name__ == "__main__":
    move_directory(project_id, location_id, repository_id, workspace_id, path, new_path)

