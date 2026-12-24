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

from hivemetastoreservice_hivecatalog_create import create_hive_catalog

# Support environment variables with optional CLI argument overrides
hive_catalog_id = os.environ.get("HIVE_CATALOG_ID") or (sys.argv[1] if len(sys.argv) > 1 else None)
if hive_catalog_id:
    hive_catalog_id = hive_catalog_id.strip("'\"")
if not hive_catalog_id:
    hive_catalog_id = ""

project_id = os.environ.get("PROJECT_ID") or (sys.argv[2] if len(sys.argv) > 2 else None)
if project_id:
    project_id = project_id.strip("'\"")
if not project_id:
    project_id = ""

location_uri = os.environ.get("LOCATION_URI") or (sys.argv[3] if len(sys.argv) > 3 else None)
if location_uri:
    location_uri = location_uri.strip("'\"")
if not location_uri:
    location_uri = ""


if __name__ == "__main__":
    create_hive_catalog(hive_catalog_id, project_id, location_uri)

