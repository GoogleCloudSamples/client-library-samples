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

from artifactregistry_tag_update import update_tag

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

package_id = os.environ.get("PACKAGE_ID") or (sys.argv[4] if len(sys.argv) > 4 else None)
if package_id:
    package_id = package_id.strip("'\"")
if not package_id:
    package_id = ""

tag_id = os.environ.get("TAG_ID") or (sys.argv[5] if len(sys.argv) > 5 else None)
if tag_id:
    tag_id = tag_id.strip("'\"")
if not tag_id:
    tag_id = ""

version_id = os.environ.get("VERSION_ID") or (sys.argv[6] if len(sys.argv) > 6 else None)
if version_id:
    version_id = version_id.strip("'\"")
if not version_id:
    version_id = ""


if __name__ == "__main__":
    update_tag(project_id, location_id, repository_id, package_id, tag_id, version_id)

